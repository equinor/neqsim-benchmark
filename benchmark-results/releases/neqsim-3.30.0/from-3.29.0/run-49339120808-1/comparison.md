# NeqSim 3.30.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.29.0 |
| Current | 3.30.0 |
| Source commit | `bd4130a7ffe322bb6a5794ed64bc857c755d1ef6` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/49339120808) |
| Status | incomplete |

## Benchmark Suite Changes

Suite revision: `B20-89e933a40a69`. Compare historical timings only for matching revisions.

| Change | Benchmark file |
| --- | --- |
| modified | `src/main/java/com/equinor/neqsim/benchmark/thermo/PhaseEnvelopeBenchmark.java` |

## NeqSim JAR Versions

| Variant | Requested | JAR version | Evidence |
| --- | --- | --- | --- |
| baseline | 3.29.0 | 3.29.0 | embedded Maven pom.properties |
| current | 3.30.0 | 3.30.0 | embedded Maven pom.properties |

## Maven Build Results

| Variant | Status | Exit Code |
| --- | --- | ---: |
| baseline | passed | 0 |
| current | passed | 0 |

## Correctness Checks

JUnit checks of benchmark results (convergence, mass balances, expected values). They run
separately from the timings, so a failure is reported without discarding the comparison.

| Variant | Status | Failed tests |
| --- | --- | --- |
| baseline | failed (exit 1) | com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[23] [error] debutanizer/INSIDE_OUT: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: INSIDE_OUT Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason: Inside-out re<br>com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[24] [error] debutanizer/MATRIX_INSIDE_OUT: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: MATRIX_INSIDE_OUT Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason:<br>com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[25] [error] debutanizer/NEWTON: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: NEWTON Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason: Newton required guard |
| current | passed (exit 0) | none |

## Benchmark Timing Comparison

NeqSim **3.29.0 -> 3.30.0**, using identical benchmark sources.
Benchmark suite revision: `B20-89e933a40a69`

**Overall: 48.61% faster** (geometric mean of 76 cases). 33 significantly faster, 2 significantly slower (non-overlapping 99.9% confidence intervals). Indicative only: the comparison is incomplete.

76 benchmark/parameter cases: 45 lower, 31 higher, 0 unchanged mean timings.

### By area

Positive gain means faster (geometric-mean time reduction).

| Area | Cases | Gain | Significantly faster / slower |
| --- | ---: | ---: | ---: |
| flash | 7 | -10.19% | 0 / 1 |
| fluidmechanics | 2 | -0.56% | 0 / 0 |
| longrun | 7 | -5.14% | 1 / 1 |
| numerics | 4 | -0.55% | 0 / 0 |
| process | 50 | +64.44% | 32 / 0 |
| thermo | 6 | -0.67% | 0 / 0 |

### Cases

All timing changes, sorted by benchmark. Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| flash.FlashBenchmark.phAndPsFlashWellFluid | 12.7481 | 12.6297 | -0.93% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashLeanGas | 0.773238 | 0.777562 | +0.56% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidPr | 5.22355 | 5.20731 | -0.31% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidSrk | 5.2783 | 5.53242 | +4.81% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidWithProperties | 8.8365 | 9.07 | +2.64% | Overlapping CIs |
| flash.TPflash.testFlash | 289.189 | 304.898 | +5.43% | Overlapping CIs |
| flash.TPflash_UMR.testFlash_UMR | 350.378 | 613.651 | +75.14% | Separate CIs |
| fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState | 344.982 | 353.116 | +2.36% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState | 747.221 | 738.162 | -1.21% | Overlapping CIs |
| longrun.DynamicProcessBenchmark.separationControlTransient | 33839.8 | 78154.7 | +130.96% | Separate CIs |
| longrun.MlTrainingDataBenchmark.processSurrogateDataset | 121789 | 123750 | +1.61% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=PR) | 10958.8 | 11138.1 | +1.64% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=SRK) | 10964.8 | 10887.7 | -0.70% | Overlapping CIs |
| longrun.PropertyTableBenchmark.olgaThreePhaseTable | 12205.5 | 12411.7 | +1.69% | Overlapping CIs |
| longrun.PropertyTableBenchmark.tpPropertyGrid | 17122.2 | 17004.8 | -0.69% | Overlapping CIs |
| longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp | 43532.3 | 25855.8 | -40.61% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=100) | 6.62919 | 6.77498 | +2.20% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=20) | 0.090459 | 0.089376 | -1.20% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine | 0.577351 | 0.575809 | -0.27% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential | 1.40817 | 1.42937 | +1.51% | Overlapping CIs |
| process.Compressor_Benchmark.compressorprocess | 15.3318 | 16.5227 | +7.77% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=AUTO) | 320.291 | 241.728 | -24.53% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=DIRECT_SUBSTITUTION) | 802.396 | 182.977 | -77.20% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=INSIDE_OUT) | 407.434 | 308.311 | -24.33% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MATRIX_INSIDE_OUT) | 404.76 | 304.958 | -24.66% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MESH_RESIDUAL) | 404.893 | 305.711 | -24.50% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NAPHTALI_SANDHOLM) | 670.52 | 434.63 | -35.18% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NEWTON) | 359.822 | 253.558 | -29.53% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 101460 | 25.651 | -99.97% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=DIRECT_SUBSTITUTION) | 5226.25 | 200.308 | -96.17% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 48270.1 | 124.253 | -99.74% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 638.088 | 26.1355 | -95.90% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=AUTO) | 857.105 | 663.511 | -22.59% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=DIRECT_SUBSTITUTION) | 2529.53 | 592.997 | -76.56% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=INSIDE_OUT) | 971.676 | 721.078 | -25.79% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MATRIX_INSIDE_OUT) | 961.345 | 709.114 | -26.24% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MESH_RESIDUAL) | 968.39 | 719.039 | -25.75% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NAPHTALI_SANDHOLM) | 4045.85 | 861.317 | -78.71% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NEWTON) | 876.509 | 645.701 | -26.33% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 1490 | 19.9794 | -98.66% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 1261.24 | 67.4608 | -94.65% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=INSIDE_OUT) | 1548.43 | 224.857 | -85.48% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MATRIX_INSIDE_OUT) | 1522.52 | 231.808 | -84.77% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MESH_RESIDUAL) | 70.0255 | 36.1659 | -48.35% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NAPHTALI_SANDHOLM) | 236.415 | 20.7964 | -91.20% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 1909.08 | 110.014 | -94.24% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=AUTO) | 158.269 | 114.423 | -27.70% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=DIRECT_SUBSTITUTION) | 155.859 | 65.8551 | -57.75% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=INSIDE_OUT) | 197.418 | 137.885 | -30.16% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MATRIX_INSIDE_OUT) | 189.525 | 138.166 | -27.10% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MESH_RESIDUAL) | 199.606 | 141.963 | -28.88% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NAPHTALI_SANDHOLM) | 299.612 | 194.982 | -34.92% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NEWTON) | 170.222 | 116.829 | -31.37% | Separate CIs |
| process.IndependentTrainsBenchmark.compressorsParallel | 6.64535 | 6.86679 | +3.33% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsSerial | 15.2832 | 15.7172 | +2.84% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=1) | 3.27934 | 3.43419 | +4.72% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=4) | 13.5967 | 14.1619 | +4.16% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=8) | 27.109 | 28.3447 | +4.56% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=1) | 0.0589198 | 0.0602286 | +2.22% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=4) | 0.174628 | 0.182411 | +4.46% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=8) | 0.294745 | 0.307851 | +4.45% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=1) | 3.37627 | 3.49167 | +3.42% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=4) | 13.4322 | 13.7845 | +2.62% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=8) | 28.1202 | 28.2661 | +0.52% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=1) | 0.0590875 | 0.0601735 | +1.84% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=4) | 0.176809 | 0.179365 | +1.45% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=8) | 0.29216 | 0.309812 | +6.04% | Overlapping CIs |
| process.LargeProcessModelBenchmark.coldStartBuildRunReport | 34932.2 | 5409.22 | -84.52% | Separate CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 4018.09 | 677.757 | -83.13% | Separate CIs |
| process.TEGprocess.testTEGprocess | 1463.16 | 1417.78 | -3.10% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Full Gradient Theory) | 2.71495 | 2.75207 | +1.37% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000289707 | 0.00029939 | +3.34% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Simple Gradient Theory) | 13.0282 | 12.9664 | -0.47% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate | 40.4729 | 39.2563 | -3.01% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid | 6.37743 | 6.52981 | +2.39% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid | 75.289 | 75.6957 | +0.54% | Overlapping CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

**Incomplete comparison: some benchmarks did not produce results.**
3 benchmark/parameter cases could not be matched across versions.

Incomplete run; no overall gain is reported. Check the transcript.
