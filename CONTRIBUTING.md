# Contributing benchmarks

Thank you for helping to keep NeqSim fast. This repository measures NeqSim
release-to-release performance with [JMH](https://github.com/openjdk/jmh).
Anyone can add a benchmark: a workload from your own studies, a regression you
have noticed, or a code path that no benchmark covers yet.

## What makes a good benchmark

- **Representative.** It exercises something users actually do: a flash sweep,
  a phase envelope, a process flowsheet, a pipe or column solve, a data export.
- **Deterministic.** Fixed fluids, fixed inputs and fixed random seeds. The same
  code must do the same work in every NeqSim release.
- **Self-contained.** No network, company data or files outside the repository.
  Put fluids in `src/main/resources/fluids/` or build them in code
  (see `BenchmarkFluids`).
- **Checked.** It returns a value (a checksum, an outlet pressure, a flow) so
  the JIT cannot remove the work, and a test confirms the value is sane.
- **Sized for its group.** A normal benchmark takes milliseconds to a few
  seconds per operation. Workloads of roughly 30 seconds to five minutes belong
  in the `longrun` package.
- **Compatible.** It compiles and runs against every NeqSim release in the
  comparison, not only the newest one. Do not use reflection fallbacks to hide
  missing APIs; if a benchmark needs a newer release, say so in the PR.

## Where benchmarks live

Sources are under `src/main/java/com/equinor/neqsim/benchmark/`, one package
per area:

| Package | Content |
| --- | --- |
| `flash` | TP/PH/PS flashes and other flash workloads |
| `thermo` | Phase envelopes, saturation points, interfacial tension |
| `process` | Process flowsheets, compressors, columns, large models |
| `numerics` | Linear algebra, regression, data reconciliation |
| `fluidmechanics` | Pipe flow and transient flow |
| `longrun` | Workloads of about 30 s to 5 min per operation |

Shared fixtures are in `util/BenchmarkFluids.java` and
`src/main/resources/fluids/`. Tests are in `src/test/java/com/equinor/neqsim/benchmark/`.

## Step by step

1. **Open an issue first** (optional but welcome) describing the workload and
   why it matters, especially for large or long-running additions.
2. **Fork** the repository and create a branch, for example
   `add-benchmark-wax-envelope`.
3. **Write the benchmark** in the matching package. Follow the style of an
   existing class such as `flash/FlashBenchmark.java`:
   - annotate the class with `@State`, `@BenchmarkMode`, `@OutputTimeUnit`,
     `@Warmup`, `@Measurement` and `@Fork(1)`;
   - build fluids and processes in `@Setup`, so the timed method measures only
     the work you want to track (unless construction is part of the point, as in
     `Compressor_Benchmark`, and then say so in the description);
   - return a finite checksum from every `@Benchmark` method.
4. **Add a test** in `src/test/java/...`. For a normal benchmark add a case to
   `BenchmarkSmokeTest` (or a new test class) that runs each method once and
   asserts the result is finite and physically plausible. For `longrun`
   benchmarks expose a static method taking the workload size and call it with a
   small size from `LongRunSmokeTest`.
5. **Document it in `README.md`** under *Benchmark functions*, using the same
   format as the other entries: the fully qualified method name in bold, then
   bullets for what it does and what it returns.
6. **Verify locally** (Java 17 or later; CI uses 21):

   ```sh
   mvn clean verify -DargLine=-Xmx1g \
     -Dsurefire.forkedProcessTimeoutInSeconds=1200
   ```

   Then check that JMH discovers and runs your benchmark once:

   ```sh
   java -jar target/benchmarks.jar 'YourBenchmark.*' -wi 0 -i 1 -r 1s -f 1
   ```

7. **Open a pull request** against `main`. The *Verify Benchmark
   Compatibility* workflow runs automatically when benchmark sources, tests or
   fluid fixtures change.

## Pull request checklist

- [ ] The benchmark is deterministic and needs no external data.
- [ ] Every `@Benchmark` method returns a value that is checked by a test.
- [ ] `mvn clean verify` passes locally.
- [ ] The benchmark is listed in `README.md`.
- [ ] The PR description states what the benchmark covers, the approximate time
      per operation, and the oldest NeqSim release it was run against.

## Comparing releases

You do not need to run a release comparison to contribute. Timings are produced
by the *Compare Benchmark Timings* workflow and stored in
[`benchmark-results/`](benchmark-results/summary.md). Hosted-runner timings are
indicative, not a release-quality performance gate. If you want to compare two
releases locally (several hours for the full suite):

```sh
bash .github/scripts/run-benchmark-timings.sh 3.27.0 3.28.0
```

Compare only matching suite revisions: a benchmark added or changed in a PR is
not comparable with results recorded before the change.

## Reporting a slowdown

If you find a NeqSim slowdown that no benchmark shows, a minimal reproducer is
as valuable as a benchmark. Open an issue with the code, the NeqSim versions
compared and the timings you observed; a maintainer or you can then turn it into
a benchmark. Fix suggestions for NeqSim itself go to
[equinor/neqsim](https://github.com/equinor/neqsim).
