"""CI-safe tests of release selection with isolated files and mocked Git/GitHub."""

import json
import os
import subprocess
import tempfile
import textwrap
import unittest
from pathlib import Path
from unittest.mock import patch

WORKFLOW = Path(__file__).resolve().parents[1] / "workflows/release-neqsim-update.yml"
STEP = WORKFLOW.read_text().split(
    "      - name: Check NeqSim version change and verify release target\n", 1
)[1]
SCRIPT = textwrap.dedent(
    STEP.split("        run: |\n", 1)[1].split("\n      - name:", 1)[0]
)
SOURCE = "a" * 40
TARGET = "b" * 40


def pom(version):
    return (
        '<project xmlns="http://maven.apache.org/POM/4.0.0">'
        "<dependencies><dependency><groupId>com.equinor.neqsim</groupId>"
        "<artifactId>neqsim</artifactId><version>${neqsim.version}</version>"
        "</dependency></dependencies><properties>"
        f"<neqsim.version>{version}</neqsim.version></properties></project>"
    ).encode()


class ReleaseWorkflowTest(unittest.TestCase):
    def setUp(self):
        self.temporary = tempfile.TemporaryDirectory()
        self.addCleanup(self.temporary.cleanup)
        previous = Path.cwd()
        os.chdir(self.temporary.name)
        self.addCleanup(os.chdir, previous)
        self.parent_version = "3.12.1"
        self.git_failure = None
        self.run_metadata = {
            "id": 123,
            "run_attempt": 2,
            "head_sha": SOURCE,
            "path": ".github/workflows/benchmark-timings.yml",
            "status": "completed",
            "conclusion": "success",
            "event": "workflow_dispatch",
            "head_branch": "main",
            "head_repository": {"full_name": "equinor/neqsim-benchmark"},
        }
        self.record = {
            "status": "complete",
            "source_commit": SOURCE,
            "run_id": "123",
            "run_attempt": "2",
            "current_version": "3.12.1",
        }
        self.evidence = Path(
            "benchmark-results/releases/neqsim-3.12.1/from-3.10.0/run-123-2"
        )
        self.evidence.mkdir(parents=True)
        for name in (
            "comparison.md",
            "transcript.md",
            "baseline-benchmarks.json",
            "current-benchmarks.json",
        ):
            (self.evidence / name).write_text("evidence")
        (self.evidence / "pom.xml").write_bytes(pom("3.12.1"))
        self.environment = {
            "BENCHMARK_SOURCE_COMMIT": SOURCE,
            "BENCHMARK_RUN_ID": "123",
            "BENCHMARK_RUN_ATTEMPT": "2",
            "MANUAL_REQUEST": "true",
            "RETRY_BENCHMARK_RUN_ID": "123",
            "DEFAULT_BRANCH": "main",
            "GH_REPO": "equinor/neqsim-benchmark",
            "GITHUB_OUTPUT": str(Path("output").resolve()),
            "GITHUB_STEP_SUMMARY": str(Path("summary").resolve()),
        }

    def check_output(self, args, **kwargs):
        if args[:2] == ["gh", "api"]:
            return json.dumps(self.run_metadata)
        if args[:2] == ["git", "ls-tree"]:
            object_id = "d" * 40 if args[3].endswith("^") else "c" * 40
            return f"100644 blob {object_id}\tpom.xml\0".encode()
        if args[:3] == ["git", "cat-file", "blob"]:
            return pom(self.parent_version if args[3] == "d" * 40 else "3.12.1")
        if args[:2] == ["git", "log"]:
            return TARGET + "\n"
        self.fail(f"Unexpected subprocess: {args}")

    def run_git(self, args, **kwargs):
        if self.git_failure and args[1] == self.git_failure:
            raise subprocess.CalledProcessError(1, args)
        self.assertIn(args[1], ("diff", "merge-base", "check-ref-format"))
        self.assertTrue(kwargs["check"])
        return subprocess.CompletedProcess(args, 0)

    def execute(self):
        (self.evidence / "comparison.json").write_text(json.dumps(self.record))
        with patch.dict(os.environ, self.environment), patch(
            "subprocess.check_output", side_effect=self.check_output
        ), patch("subprocess.run", side_effect=self.run_git):
            exec(  # noqa: S102 - Execute the local workflow step under test.
                compile(SCRIPT, str(WORKFLOW), "exec"), {}
            )
        return Path("output").read_text()

    def test_explicit_retry_accepts_complete_unchanged_version(self):
        output = self.execute()
        self.assertIn("changed=false\n", output)
        self.assertIn(
            f"ready=true\nversion=3.12.1\ntag=neqsim-3.12.1\ncommit={TARGET}", output
        )

    def test_automatic_benchmark_only_change_releases(self):
        self.environment.update(MANUAL_REQUEST="false", RETRY_BENCHMARK_RUN_ID="")
        self.assertIn("ready=true", self.execute())

    def test_merged_update_releases_premerge_scheduled_comparison(self):
        self.environment.update(
            MANUAL_REQUEST="false",
            MERGED_UPDATE="true",
            RETRY_BENCHMARK_RUN_ID="",
            BENCHMARK_RUN_ID="",
            BENCHMARK_RUN_ATTEMPT="",
        )
        self.parent_version = "3.10.0"
        self.run_metadata.update(
            path=".github/workflows/check-neqsim-updates.yml", event="schedule"
        )
        self.assertIn(f"commit={TARGET}", self.execute())

    def test_merged_update_without_successful_matching_evidence_skips(self):
        self.environment.update(
            MANUAL_REQUEST="false", MERGED_UPDATE="true", RETRY_BENCHMARK_RUN_ID=""
        )
        for updates in (
            {"conclusion": "failure"},
            {"run_attempt": 3},
            {"head_sha": TARGET},
            {"event": "pull_request"},
            {"head_repository": {"full_name": "someone/neqsim-benchmark"}},
        ):
            with self.subTest(updates=updates), patch.dict(self.run_metadata, updates):
                with self.assertRaises(SystemExit):
                    self.execute()
                self.assertIn("ready=false", Path("output").read_text())
                Path("output").unlink()

    def test_merged_update_rejects_changed_sources(self):
        self.environment.update(
            MANUAL_REQUEST="false", MERGED_UPDATE="true", RETRY_BENCHMARK_RUN_ID=""
        )
        self.git_failure = "diff"
        with self.assertRaises(subprocess.CalledProcessError):
            self.execute()

    def test_automatic_version_change_still_releases(self):
        self.parent_version = "3.10.0"
        self.environment.update(MANUAL_REQUEST="false", RETRY_BENCHMARK_RUN_ID="")
        self.assertIn("ready=true", self.execute())

    def test_manual_without_retry_only_dispatches_changed_version(self):
        self.parent_version = "3.10.0"
        self.environment["RETRY_BENCHMARK_RUN_ID"] = ""
        with self.assertRaises(SystemExit) as exit_info:
            self.execute()
        self.assertEqual(0, exit_info.exception.code)
        self.assertEqual("changed=true\n", Path("output").read_text())

    def test_rejects_invalid_or_nonmanual_retry(self):
        for updates in (
            {"RETRY_BENCHMARK_RUN_ID": "not-an-id"},
            {"MANUAL_REQUEST": "false"},
        ):
            with self.subTest(updates=updates), patch.dict(
                self.environment, updates
            ), self.assertRaises(ValueError):
                self.execute()

    def test_rejects_wrong_workflow_branch_repository_or_failed_run(self):
        for key, value in (
            ("id", 124),
            ("path", ".github/workflows/other.yml"),
            ("status", "in_progress"),
            ("conclusion", "failure"),
            ("event", "pull_request"),
            ("head_branch", "feature"),
            ("head_repository", {"full_name": "someone/neqsim-benchmark"}),
        ):
            with self.subTest(key=key), patch.dict(
                self.run_metadata, {key: value}
            ), self.assertRaises(ValueError):
                self.execute()

    def test_rejects_missing_evidence(self):
        (self.evidence / "current-benchmarks.json").unlink()
        with self.assertRaisesRegex(ValueError, "Missing benchmark evidence"):
            self.execute()

    def test_rejects_missing_retry_run_record(self):
        self.run_metadata["run_attempt"] = 3
        with self.assertRaisesRegex(ValueError, "No committed benchmark evidence"):
            self.execute()

    def test_rejects_incomplete_comparison_even_when_job_succeeded(self):
        self.record["status"] = "incomplete"
        with self.assertRaisesRegex(ValueError, "comparison is incomplete"):
            self.execute()

    def test_rejects_mismatched_source_run_attempt_or_version(self):
        for key, value in (
            ("source_commit", TARGET),
            ("run_id", "124"),
            ("run_attempt", "1"),
            ("current_version", "3.13.0"),
        ):
            with self.subTest(key=key), patch.dict(
                self.record, {key: value}
            ), self.assertRaises(ValueError):
                self.execute()

    def test_rejects_changed_measured_pom(self):
        (self.evidence / "pom.xml").write_bytes(pom("3.13.0"))
        with self.assertRaisesRegex(ValueError, "differs from the benchmarked POM"):
            self.execute()

    def test_rejects_nonancestor_and_changed_sources(self):
        for command in ("merge-base", "diff"):
            self.git_failure = command
            with self.subTest(command=command), self.assertRaises(
                subprocess.CalledProcessError
            ):
                self.execute()


if __name__ == "__main__":
    unittest.main()
