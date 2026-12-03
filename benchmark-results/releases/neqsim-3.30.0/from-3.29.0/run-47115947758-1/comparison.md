# NeqSim 3.30.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.29.0 |
| Current | 3.30.0 |
| Source commit | `49f11bec6c4c3b370698eb32ad9a7e8447ecf083` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/47115947758) |
| Status | incomplete |

## Benchmark Suite Changes

Suite revision: `B18-0baa4c51acd2`. Compare historical timings only for matching revisions.

| Change | Benchmark file |
| --- | --- |
| added | `src/main/java/com/equinor/neqsim/benchmark/process/DistillationSolverBenchmark.java` |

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
| baseline | failed (exit 1) | com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[22] [error] debutanizer/DIRECT_SUBSTITUTION: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: DIRECT_SUBSTITUTION Last solver used: DIRECT_SUBSTITUTION Solve status: FALLBACK_PRODUCTS Solve |
| current | passed (exit 0) | none |

## Benchmark Timing Comparison

NeqSim **3.29.0 -> 3.30.0**, using identical benchmark sources.
Benchmark suite revision: `B18-0baa4c51acd2`

**Overall: 55.02% faster** (geometric mean of 78 cases). 35 significantly faster, 2 significantly slower (non-overlapping 99.9% confidence intervals). Indicative only: the comparison is incomplete.

78 benchmark/parameter cases: 52 lower, 26 higher, 0 unchanged mean timings.

### By area

Positive gain means faster (geometric-mean time reduction).

| Area | Cases | Gain | Significantly faster / slower |
| --- | ---: | ---: | ---: |
| flash | 7 | -11.54% | 0 / 1 |
| fluidmechanics | 2 | -0.52% | 0 / 0 |
| longrun | 7 | -2.50% | 1 / 1 |
| numerics | 4 | -0.93% | 0 / 0 |
| process | 52 | +70.45% | 34 / 0 |
| thermo | 6 | -1.29% | 0 / 0 |

### Cases

All timing changes, sorted by benchmark. Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| flash.FlashBenchmark.phAndPsFlashWellFluid | 11.53 | 11.5154 | -0.13% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashLeanGas | 0.677614 | 0.695501 | +2.64% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidPr | 4.60746 | 4.83573 | +4.95% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidSrk | 4.74144 | 4.96152 | +4.64% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidWithProperties | 7.82654 | 7.97357 | +1.88% | Overlapping CIs |
| flash.TPflash.testFlash | 254.37 | 261.351 | +2.74% | Overlapping CIs |
| flash.TPflash_UMR.testFlash_UMR | 290.722 | 529.964 | +82.29% | Separate CIs |
| fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState | 296.951 | 299.227 | +0.77% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState | 692.112 | 693.988 | +0.27% | Overlapping CIs |
| longrun.DynamicProcessBenchmark.separationControlTransient | 29346.4 | 67718.1 | +130.75% | Separate CIs |
| longrun.MlTrainingDataBenchmark.processSurrogateDataset | 108270 | 110734 | +2.28% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=PR) | 10482.1 | 9892.54 | -5.62% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=SRK) | 9902.52 | 9783.47 | -1.20% | Overlapping CIs |
| longrun.PropertyTableBenchmark.olgaThreePhaseTable | 11469.7 | 11089.8 | -3.31% | Overlapping CIs |
| longrun.PropertyTableBenchmark.tpPropertyGrid | 16013.5 | 15770.9 | -1.52% | Overlapping CIs |
| longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp | 41493.1 | 23535.9 | -43.28% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=100) | 4.8313 | 4.73792 | -1.93% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=20) | 0.0670104 | 0.0655259 | -2.22% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine | 0.353687 | 0.363292 | +2.72% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential | 0.904664 | 0.953094 | +5.35% | Overlapping CIs |
| process.Compressor_Benchmark.compressorprocess | 12.7386 | 13.0019 | +2.07% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=AUTO) | 278.392 | 209.559 | -24.73% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=DIRECT_SUBSTITUTION) | 677.836 | 155.101 | -77.12% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=INSIDE_OUT) | 356.193 | 268.094 | -24.73% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MATRIX_INSIDE_OUT) | 358.057 | 264.574 | -26.11% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MESH_RESIDUAL) | 359.44 | 274.99 | -23.49% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NAPHTALI_SANDHOLM) | 531.877 | 385.658 | -27.49% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NEWTON) | 306.388 | 222.738 | -27.30% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 91011.1 | 22.4939 | -99.98% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=INSIDE_OUT) | 47421.6 | 281.983 | -99.41% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MATRIX_INSIDE_OUT) | 49208 | 287.878 | -99.41% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 44061 | 111.816 | -99.75% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 454.548 | 21.8467 | -95.19% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NEWTON) | 49305.6 | 267.429 | -99.46% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=AUTO) | 738.034 | 580.908 | -21.29% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=DIRECT_SUBSTITUTION) | 2180.32 | 526.913 | -75.83% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=INSIDE_OUT) | 840.71 | 673.35 | -19.91% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MATRIX_INSIDE_OUT) | 866.389 | 666.335 | -23.09% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MESH_RESIDUAL) | 853.936 | 671.69 | -21.34% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NAPHTALI_SANDHOLM) | 3151.26 | 744.6 | -76.37% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NEWTON) | 778.254 | 599.615 | -22.95% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 1369.06 | 16.898 | -98.77% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 1152.27 | 57.3689 | -95.02% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=INSIDE_OUT) | 1378.55 | 195.542 | -85.82% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MATRIX_INSIDE_OUT) | 1368.92 | 196.295 | -85.66% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MESH_RESIDUAL) | 61.8215 | 30.9414 | -49.95% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NAPHTALI_SANDHOLM) | 181.6 | 18.9156 | -89.58% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 1680.02 | 95.4543 | -94.32% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=AUTO) | 136.096 | 98.1504 | -27.88% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=DIRECT_SUBSTITUTION) | 139.391 | 58.2669 | -58.20% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=INSIDE_OUT) | 177.571 | 128.715 | -27.51% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MATRIX_INSIDE_OUT) | 167.584 | 124.894 | -25.47% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MESH_RESIDUAL) | 170.087 | 127.696 | -24.92% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NAPHTALI_SANDHOLM) | 249.341 | 167.879 | -32.67% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NEWTON) | 138.953 | 102.444 | -26.27% | Separate CIs |
| process.IndependentTrainsBenchmark.compressorsParallel | 7.57445 | 7.29899 | -3.64% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsSerial | 14.7528 | 14.369 | -2.60% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=1) | 3.11928 | 3.21275 | +3.00% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=4) | 12.5895 | 12.7519 | +1.29% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=8) | 24.7751 | 25.569 | +3.20% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=1) | 0.0446191 | 0.0476646 | +6.83% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=4) | 0.283953 | 0.230937 | -18.67% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=8) | 0.338774 | 0.391495 | +15.56% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=1) | 3.08101 | 3.25818 | +5.75% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=4) | 11.9814 | 12.9865 | +8.39% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=8) | 23.9036 | 26.1227 | +9.28% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=1) | 0.0418474 | 0.0465662 | +11.28% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=4) | 0.261682 | 0.238408 | -8.89% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=8) | 0.356925 | 0.418568 | +17.27% | Overlapping CIs |
| process.LargeProcessModelBenchmark.coldStartBuildRunReport | 31132 | 4641.98 | -85.09% | Separate CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 3638.84 | 597.599 | -83.58% | Separate CIs |
| process.TEGprocess.testTEGprocess | 1209.08 | 1144.71 | -5.32% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Full Gradient Theory) | 2.18716 | 2.17434 | -0.59% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000334267 | 0.000336403 | +0.64% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Simple Gradient Theory) | 11.2048 | 10.9444 | -2.32% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate | 37.7514 | 36.9905 | -2.02% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid | 5.74027 | 6.19728 | +7.96% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid | 13.9987 | 14.6197 | +4.44% | Overlapping CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

**Incomplete comparison: some benchmarks did not produce results.**
1 benchmark/parameter cases could not be matched across versions.

Incomplete run; no overall gain is reported. Check the transcript.
