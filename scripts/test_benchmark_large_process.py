"""CI-safe tests for the paired large-process benchmark driver."""

import copy
import json
import sys
import tempfile
import unittest
from pathlib import Path
from unittest.mock import patch

import benchmark_large_process as benchmark


def report():
    return {
        "units": 4,
        "javaVersion": "test",
        "samples": [
            {
                "solved": True,
                "validationPassed": True,
                "modelIterations": 0,
                "recycleIterations": 0,
                "feedMassKgHr": 10.0,
                "productMassKgHr": 10.0,
                "netDutyW": 1.0,
                "checksum": 2.0,
                "massRelativeError": 0.0,
                "maximumComponentRelativeError": 0.0,
                "energyRelativeError": 0.0,
                "elapsedNs": 1000000,
                "mainThreadAllocatedBytes": -1,
                "unitProfile": {},
                "products": [
                    {
                        "name": "gas",
                        "phases": 1,
                        "massKgHr": 10.0,
                        "temperatureK": 300.0,
                        "pressureBara": 50.0,
                        "componentMolesPerSecond": [0.2, 0.8],
                        "phaseStates": [{"type": "gas", "beta": 1.0, "x": [0.2, 0.8]}],
                    }
                ],
            }
        ],
    }


class PairedBenchmarkTest(unittest.TestCase):
    def test_compare_detects_full_phase_and_convergence_changes(self):
        baseline = report()
        candidate = copy.deepcopy(baseline)
        candidate["samples"][0]["products"][0]["phaseStates"][0]["x"][0] += 0.01
        candidate["samples"][0]["modelIterations"] += 1
        differences = benchmark.compare(baseline, candidate)
        self.assertTrue(any("full product state" in item for item in differences))
        self.assertTrue(any("modelIterations" in item for item in differences))
        candidate["samples"].clear()
        self.assertIn("sample count changed", benchmark.compare(baseline, candidate))

    def test_alternates_fresh_forks_and_persists_summary(self):
        calls = []

        def run(command, **kwargs):
            calls.append(command)
            Path(command[-1]).write_text(json.dumps(report()))

        with tempfile.TemporaryDirectory() as directory:
            argv = [
                "benchmark_large_process.py",
                "--baseline-classpath",
                "base",
                "--candidate-classpath",
                "candidate",
                "--output",
                directory,
                "--pairs",
                "2",
                "--warmups",
                "0",
                "--repeats",
                "1",
            ]
            with patch.object(sys, "argv", argv), patch.object(
                benchmark.subprocess, "run", side_effect=run
            ):
                benchmark.main()
            summary = json.loads((Path(directory) / "summary.json").read_text())
        self.assertEqual([cmd[cmd.index("-cp") + 1] for cmd in calls],
                         ["base", "candidate", "candidate", "base"])
        self.assertTrue(all(cmd[cmd.index("-cp") + 2].endswith(
            ".LargeProcessSteadyStateBenchmark") for cmd in calls))
        self.assertEqual(summary["pairs"][1]["order"], ["candidate", "baseline"])
        self.assertTrue(summary["engineeringMatch"])
        self.assertTrue(summary["exactEngineeringMatch"])

    def test_driver_fails_after_writing_a_mismatch_summary(self):
        def run(command, **kwargs):
            output = report()
            if command[command.index("-cp") + 1] == "candidate":
                output["samples"][0]["products"][0]["phaseStates"][0]["beta"] = 0.9
            Path(command[-1]).write_text(json.dumps(output))

        with tempfile.TemporaryDirectory() as directory:
            argv = [
                "benchmark_large_process.py", "--baseline-classpath", "base",
                "--candidate-classpath", "candidate", "--output", directory,
                "--pairs", "1", "--warmups", "0", "--repeats", "1",
            ]
            with patch.object(sys, "argv", argv), patch.object(
                benchmark.subprocess, "run", side_effect=run
            ), self.assertRaisesRegex(SystemExit, "Engineering comparison failed"):
                benchmark.main()
            summary = json.loads((Path(directory) / "summary.json").read_text())
        self.assertFalse(summary["engineeringMatch"])
        self.assertTrue(summary["pairs"][0]["differences"])


if __name__ == "__main__":
    unittest.main()
