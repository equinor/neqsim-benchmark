# neqsim-benchmark
Release-to-release performance comparisons for NeqSim, with build status and
run evidence retained in the repository.

## Results

[Benchmark timing history](benchmark-results/summary.md) compares NeqSim
releases and links to the detailed per-run reports. Incomplete comparisons have
no overall gain. Compare matching suite revisions; hosted-runner timings are
indicative, not a release-quality performance gate. See the
[archive guide](benchmark-results/README.md) for retained run evidence.

## Contributing

New benchmarks are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md) for what
makes a good benchmark, where it goes, how to test it and the PR checklist.

## Benchmark functions

### Flash

**`tpFlashLeanGas`**
- TP-flashes the lean-gas fixture over six temperatures and five pressures.
- Returns a checksum of phase fraction and phase count across the 30 states.

**`tpFlashWellFluidSrk`**
- TP-flashes the well-fluid fixture with SRK over the same 30-state grid.
- Returns a checksum of phase fraction and phase count.

**`tpFlashWellFluidPr`**
- TP-flashes the well-fluid fixture with PR over the same 30-state grid.
- Returns a checksum of phase fraction and phase count.

**`tpFlashWellFluidWithProperties`**
- TP-flashes the SRK well fluid over the temperature-pressure grid and initializes physical properties.
- Returns accumulated density and heat-capacity values across the 30 states.

**`phAndPsFlashWellFluid`**
- At four pressures, initializes the well fluid with TP flashes, then runs PH and PS flashes.
- Returns the resulting temperatures as a checksum.

**`TPflash.testFlash`**
- Runs 1,000 TP flashes on a multiphase SRK gas-water fluid, initializing physical properties each time.
- Returns the final thermodynamic system.

**`TPflash_UMR.testFlash_UMR`**
- Runs 500 TP flashes on a multiphase UMR-PRU fluid with the HV/UNIFAC_UMRPRU mixing rule.
- Initializes physical properties after each flash and returns the final system.

### Process

**`Compressor_Benchmark.compressorprocess`**
- Builds and runs a steady-state SRK compressor process for a gas stream at 48 bara and 1 MSm3/day.
- Compresses to 110 bara; the timed work includes fluid, stream, compressor, and process setup.

**`DistillationSolverBenchmark.deethanizer`**
- Builds and solves a five-tray deethanizer with a reboiler for each configured solver.
- JMH parameterizes direct substitution, inside-out, matrix inside-out, Newton,
  Naphtali-Sandholm, MESH residual and AUTO; the result combines outlet gas flow
  and liquid outlet temperature.

**`DistillationSolverBenchmark.representativeColumn`**
- Adds the core `SolverSpeedBenchmark` ten-tray deethanizer, depropanizer,
  debutanizer and lean demethanizer cases without another timing runner.
- Preserves compositions, feed stages/rates, pressure/temperature specifications,
  iteration limits and explicit case tolerances, including two inner-loop steps
  for inside-out and matrix inside-out.
- The restored five-tray case now also uses those two inner-loop steps (the
  older external helper used the library default); compare identical suite revisions.
- Both methods time fresh construction, feed flash and column solve, as the
  original external benchmark did (the old core timer measured only `column.run()`).
  These are not directly comparable to old core TSV timings. An unsuccessful
  solve throws with convergence diagnostics rather than returning a timing checksum.
- Core `DistillationSolverBenchmarkTest` remains in NeqSim, retaining convergence,
  balances, result-equivalence, solve-status and solver-behavior checks. The external
  test runs every JMH solver/case pair against the selected dependency.

**`IndependentTrainsBenchmark`**
- `compressorsSerial` and `compressorsParallel` repeatedly run batches of eight independent
  compressors, the latter using NeqSim's thread pool and waiting for every task.
- `framework` reruns warmed independent trains without profiling; `profiledFramework` enables
  NeqSim's per-unit profiler. Both compare sequential and optimized execution with 1, 4 and 8 trains.
- The profiled benchmark includes profile collection and aggregation in its JMH timing. Its
  auxiliary event totals give wall, total unit and equipment-class nanoseconds and calls;
  divide each total by `runs` for per-run values. Cached unchanged units may contribute no calls.
  Parallel unit time can exceed wall time, so wall minus unit time is not a reliable parallel
  framework-overhead measurement.
- These workloads migrate `RawTimingBenchmarkTest` and `ProfilingBenchmarkTest` from NeqSim.
  Run a short check against a locally installed candidate with
  `mvn clean package -Dneqsim.version=<candidate-version>` and
  `java -jar target/benchmarks.jar 'IndependentTrainsBenchmark.*' -wi 0 -i 1 -r 1s -f 1`.

**`LargeProcessModelBenchmark.coldStartBuildRunReport`**
- Builds the full oil-and-gas platform model, runs five outer iterations, and generates its JSON report.
- Returns report length plus export-gas flow as a checksum.

**`LargeProcessModelBenchmark.rerunAfterRateChange`**
- Perturbs the HP well rate by alternating between 30.0 and 30.3 MSm3/day, then reruns the converged model.
- Runs three outer iterations and returns export-gas flow.

**`TEGprocess.testTEGprocess`**
- Builds and runs a gas-dehydration and TEG-regeneration process with absorber, flash, regeneration column, stripper, and recycles.
- Returns the completed `ProcessSystem`.

### Numerics

**`levenbergMarquardtAntoine`**
- Fits three Antoine-equation parameters to 40 deterministic propane-like vapour-pressure data points.
- Returns the sum of the fitted parameters.

**`levenbergMarquardtDoubleExponential`**
- Fits a five-parameter double-exponential decay model to 60 deterministic data points.
- Returns the sum of the fitted parameters.

**`dataReconciliation`**
- Reconciles a splitter-chain mass balance with perturbed measurements; JMH tests 20- and 100-node cases.
- Returns the weighted least-squares objective value.

### Thermodynamics

**`gasOilSurfaceTension`**
- Calculates gas-oil interfacial tension for a gas-condensate fluid at 0 C and 50 bara.
- JMH compares Full Gradient Theory, Simple Gradient Theory, and Parachor models.

**`ptPhaseEnvelopeGasCondensate`**
- Traces the full PT phase envelope for a gas-condensate fluid with pseudo-components.
- Returns a checksum from the cricondenbar and cricondentherm results.

**`ptPhaseEnvelopeWellFluid`**
- Traces the full PT phase envelope for the 20-component well-fluid fixture.
- Returns a checksum from the cricondenbar and cricondentherm results.

**`saturationPointsWellFluid`**
- Calculates dew-point temperatures at three pressures and bubble-point pressures at three temperatures.
- Returns a checksum of the six saturation results.

### Pipe flow

**`singlePhaseGasPipelineSteadyState`**
- Solves steady-state gas flow in a 740 km export pipeline model with ten legs and 20 nodes per leg.
- Returns the outlet pressure.

**`twoPhaseNonEquilibriumPipeSteadyState`**
- Solves a short stratified methane-water pipe with non-equilibrium interphase heat and mass transfer.
- Returns the outlet pressure.

### Long-running workloads

Benchmarks in the `longrun` package take from about 30 seconds to five minutes
per operation. The timing runner measures them separately with one fork, one
warmup operation and three measured operations; their confidence intervals are
therefore wide. Each class exposes a static method taking the workload size,
which `LongRunSmokeTest` calls with a small size.

**`TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp`** (about 1 min)
- Solves a 5 km hilly gas-condensate flowline (40 sections) with the `TwoFluidPipe` two-fluid model at steady state.
- Ramps the inlet rate up by 60 % and back down while integrating 1,200 one-second transient steps; returns outlet pressure, liquid inventory and pressure profile.

**`ProcessSimulationBenchmark.gasProcessingTrainSweep`** (about 30 s per EOS)
- Builds and converges a three-stage separation, recompression and export compression train with two liquid recycles for 48 operating cases.
- JMH parameterizes the 20-component well fluid with SRK and PR.

**`PropertyTableBenchmark.olgaThreePhaseTable`** (about 30 s)
- Generates and writes a 130 x 130 three-phase OLGA keyword-format property table for a gas-condensate-water fluid.
- Returns the table size in characters.

**`PropertyTableBenchmark.tpPropertyGrid`** (about 30 s)
- TP-flashes the PR well fluid on a 150 x 150 temperature-pressure grid and evaluates physical and transport properties at every point.
- Returns a checksum of the tabulated properties.

**`DynamicProcessBenchmark.separationControlTransient`** (about 1 min)
- Integrates an HP and LP separation process with PID level and pressure control through inlet valve opening steps: 3,600 two-second steps.
- Returns a checksum of separator levels, pressures and valve openings.

**`MlTrainingDataBenchmark.processSurrogateDataset`** (about 5 min)
- Re-solves the PR gas processing train for 700 randomly sampled (fixed seed) operating points, as when generating surrogate model training data.
- Records inputs and responses with NeqSim's `TrainingDataCollector` and exports them as CSV.

## Update neqsim-jar
NeqSim is available from Maven Central; update its dependency in [pom.xml](pom.xml).
The [Check NeqSim Updates workflow](.github/workflows/check-neqsim-updates.yml)
checks Maven Central daily for the next stable release. It benchmarks the
current and next release with identical sources and opens a reviewable PR with
the dependency update, the saved results and the speed summary in the PR body;
it does not merge automatically. Intermediate releases are never skipped:
merging the PR changes `pom.xml`, which starts the check for the following
release right away, so the repository steps through releases one comparison at
a time. While a PR for a release is open, the daily check does not re-measure
it; run the workflow manually to do so.

## Reading a speed report

Each comparison (`comparison.md`, the PR body and the Actions step summary)
starts with a verdict such as **Overall: 3.37% faster**: the geometric mean of
the current/baseline time ratios over all matched cases. It then gives:

- **By area**: the same gain for each benchmark package (`flash`, `process`,
  `thermo`, `numerics`, `fluidmechanics`, `longrun`).
- **Significantly faster / slower**: cases whose JMH 99.9% confidence
  intervals do not overlap. Other differences are within run-to-run noise.
- **Correctness checks**: the JUnit tests that verify benchmark results
  (convergence, mass balances, expected values) for each version. They run
  separately from the timings, so a NeqSim correctness regression is reported
  alongside the timings instead of discarding them. A test that fails on the
  release but passes on the baseline is listed as a correctness regression.

[summary.md](benchmark-results/summary.md) collects the verdicts of all
release comparisons.

## Automatic releases
The [Release NeqSim Update workflow](.github/workflows/release-neqsim-update.yml)
publishes a tagged release after a successful comparison confirms a dependency
version update. A manual request starts a comparison when the dependency version
has changed. Otherwise, it finds the newest complete successful comparison for
the current NeqSim version and verifies its committed evidence. A benchmark run
ID can be supplied to select a specific comparison instead. Existing releases
are left unchanged. No JAR is uploaded.

## Local verification

Run the current-JAR compatibility checks with:

```sh
mvn clean verify -DargLine=-Xmx1g \
  -Dsurefire.forkedProcessTimeoutInSeconds=1200
```

Compare two NeqSim releases locally (several hours for the full suite; results
and the Markdown summary go to `benchmark-run/`):

```sh
bash .github/scripts/run-benchmark-timings.sh 3.27.0 3.28.0
```

## Pull request compatibility check

The [Verify Benchmark Compatibility workflow](.github/workflows/verify-benchmarks.yml)
runs when benchmark sources, tests, or fluid fixtures change. POM-only NeqSim
version updates do not trigger it. This verifies compatibility; it does not
archive timing results. Because the workflow is path-filtered, an unconditional
required-check rule can block PRs that do not change benchmark files.

`mvn verify` runs the project's smoke tests. Java 17 or later is required; the
default NeqSim dependency is declared in [pom.xml](pom.xml).

### Distillation migration verification

The distillation suite requires the solver and solve-status APIs present in
NeqSim 3.24.0, 3.26.0 and the default 3.28.0 (and the current core candidate).
Older releases such as 3.1.0 lack required enum constants and methods and are
unsupported by this suite revision: compilation or solver selection fails
explicitly. There is no reflective fallback, solver substitution, or skipped
compatibility test. Use the same suite revision and supported artifact for a
comparison; an unsupported build is not timing evidence.

To check a locally installed core candidate without changing the shared POM:

```sh
mvn -B -ntp clean verify -Dneqsim.version=<candidate-version> \
  -Dtest=com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest \
  -DargLine=-Xmx1g -Dsurefire.forkedProcessTimeoutInSeconds=600
java -jar target/benchmarks.jar -l '.*DistillationSolverBenchmark.*'
java -Xmx1g -jar target/benchmarks.jar '.*DistillationSolverBenchmark.*' \
  -p solver=DIRECT_SUBSTITUTION -bm ss -wi 0 -i 1 -f 1 -foe true -t 1
```

The single-shot run is bounded discovery/execution evidence, not a performance
claim. Omit the solver override for all seven solvers. Normal JMH warmup and
measurement settings remain on the class.

The timing comparison builds each NeqSim version with `-DskipTests`: it only
needs the compiled `benchmarks.jar`, and the JUnit smoke tests check NeqSim
results that are already tested in the NeqSim repository. A result regression
in NeqSim therefore does not block a timing comparison or a release; a
compile failure against the new NeqSim API still does.