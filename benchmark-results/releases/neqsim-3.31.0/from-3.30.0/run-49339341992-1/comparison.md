# NeqSim 3.31.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.30.0 |
| Current | 3.31.0 |
| Source commit | `bd4130a7ffe322bb6a5794ed64bc857c755d1ef6` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/49339341992) |
| Status | complete |

## Benchmark Suite Changes

Suite revision: `B20-89e933a40a69`. Compare historical timings only for matching revisions.

| Change | Benchmark file |
| --- | --- |
| modified | `src/main/java/com/equinor/neqsim/benchmark/thermo/PhaseEnvelopeBenchmark.java` |

## NeqSim JAR Versions

| Variant | Requested | JAR version | Evidence |
| --- | --- | --- | --- |
| baseline | 3.30.0 | 3.30.0 | embedded Maven pom.properties |
| current | 3.31.0 | 3.31.0 | embedded Maven pom.properties |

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
| baseline | passed (exit 0) | none |
| current | passed (exit 0) | none |

## Benchmark Timing Comparison

NeqSim **3.30.0 -> 3.31.0**, using identical benchmark sources.
Benchmark suite revision: `B20-89e933a40a69`

**Overall: 6.78% faster** (geometric mean of 79 cases). 10 significantly faster, 0 significantly slower (non-overlapping 99.9% confidence intervals).

79 benchmark/parameter cases: 46 lower, 33 higher, 0 unchanged mean timings.

### By area

Positive gain means faster (geometric-mean time reduction).

| Area | Cases | Gain | Significantly faster / slower |
| --- | ---: | ---: | ---: |
| flash | 7 | +5.20% | 1 / 0 |
| fluidmechanics | 2 | -1.17% | 0 / 0 |
| longrun | 7 | +0.90% | 1 / 0 |
| numerics | 4 | +38.59% | 2 / 0 |
| process | 53 | +3.34% | 4 / 0 |
| thermo | 6 | +20.54% | 2 / 0 |

### Cases

All timing changes, sorted by benchmark. Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| flash.FlashBenchmark.phAndPsFlashWellFluid | 16.6783 | 12.125 | -27.30% | Separate CIs |
| flash.FlashBenchmark.tpFlashLeanGas | 1.05051 | 1.04275 | -0.74% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidPr | 6.90953 | 6.85069 | -0.85% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidSrk | 7.27519 | 7.10816 | -2.30% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidWithProperties | 11.9483 | 12.0519 | +0.87% | Overlapping CIs |
| flash.TPflash.testFlash | 395.806 | 400.022 | +1.07% | Overlapping CIs |
| flash.TPflash_UMR.testFlash_UMR | 835.45 | 806.778 | -3.43% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState | 463.543 | 462.348 | -0.26% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState | 1028.98 | 1055.82 | +2.61% | Overlapping CIs |
| longrun.DynamicProcessBenchmark.separationControlTransient | 100961 | 89368.7 | -11.48% | Separate CIs |
| longrun.MlTrainingDataBenchmark.processSurrogateDataset | 158820 | 159006 | +0.12% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=PR) | 14472.1 | 14938.8 | +3.22% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=SRK) | 13809.4 | 14003.7 | +1.41% | Overlapping CIs |
| longrun.PropertyTableBenchmark.olgaThreePhaseTable | 16281.6 | 16186 | -0.59% | Overlapping CIs |
| longrun.PropertyTableBenchmark.tpPropertyGrid | 22712.9 | 23009.2 | +1.30% | Overlapping CIs |
| longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp | 34917 | 35086.8 | +0.49% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=100) | 8.06655 | 2.62021 | -67.52% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=20) | 0.104577 | 0.0459912 | -56.02% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine | 0.739803 | 0.74 | +0.03% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential | 1.7998 | 1.79076 | -0.50% | Overlapping CIs |
| process.Compressor_Benchmark.compressorprocess | 22.0381 | 22.4205 | +1.74% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=AUTO) | 306.907 | 307.02 | +0.04% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=DIRECT_SUBSTITUTION) | 234.104 | 234.281 | +0.08% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=INSIDE_OUT) | 381.572 | 386.926 | +1.40% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MATRIX_INSIDE_OUT) | 381.557 | 394.943 | +3.51% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MESH_RESIDUAL) | 388.215 | 390.535 | +0.60% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NAPHTALI_SANDHOLM) | 598.983 | 537.405 | -10.28% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NEWTON) | 329.053 | 327.879 | -0.36% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 37.6814 | 37.5444 | -0.36% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=DIRECT_SUBSTITUTION) | 258.988 | 224.535 | -13.30% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=INSIDE_OUT) | 415.034 | 362.474 | -12.66% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MATRIX_INSIDE_OUT) | 420.251 | 365.067 | -13.13% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 172.934 | 164.967 | -4.61% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 37.8917 | 40.2699 | +6.28% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NEWTON) | 391.556 | 344.549 | -12.01% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=AUTO) | 856.987 | 867.055 | +1.17% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=DIRECT_SUBSTITUTION) | 762.611 | 751.017 | -1.52% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=INSIDE_OUT) | 958.493 | 940.347 | -1.89% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MATRIX_INSIDE_OUT) | 936.262 | 925.426 | -1.16% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MESH_RESIDUAL) | 934.425 | 934.791 | +0.04% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NAPHTALI_SANDHOLM) | 1078.95 | 1120.37 | +3.84% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NEWTON) | 837.47 | 837.274 | -0.02% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 30.6084 | 24.4177 | -20.23% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 85.7017 | 80.0221 | -6.63% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=INSIDE_OUT) | 291.781 | 254.023 | -12.94% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MATRIX_INSIDE_OUT) | 288.548 | 258.945 | -10.26% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MESH_RESIDUAL) | 48.6014 | 49.5587 | +1.97% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NAPHTALI_SANDHOLM) | 32.1124 | 24.0623 | -25.07% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 138.701 | 121.188 | -12.63% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=AUTO) | 148.111 | 147.033 | -0.73% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=DIRECT_SUBSTITUTION) | 89.8971 | 88.4007 | -1.66% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=INSIDE_OUT) | 184.474 | 183.477 | -0.54% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MATRIX_INSIDE_OUT) | 185.164 | 183.774 | -0.75% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MESH_RESIDUAL) | 185.516 | 187.414 | +1.02% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NAPHTALI_SANDHOLM) | 255.58 | 246.447 | -3.57% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NEWTON) | 148.904 | 149.663 | +0.51% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsParallel | 8.90715 | 8.79264 | -1.29% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsSerial | 20.1549 | 20.1213 | -0.17% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=1) | 4.63913 | 4.54474 | -2.03% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=4) | 18.2555 | 19.3664 | +6.09% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=8) | 35.603 | 36.2598 | +1.84% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=1) | 0.0661737 | 0.0667105 | +0.81% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=4) | 0.175604 | 0.174047 | -0.89% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=8) | 0.298242 | 0.299612 | +0.46% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=1) | 4.5611 | 4.56645 | +0.12% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=4) | 18.2871 | 17.909 | -2.07% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=8) | 35.1758 | 37.1426 | +5.59% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=1) | 0.0668565 | 0.0655501 | -1.95% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=4) | 0.176245 | 0.178619 | +1.35% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=8) | 0.300714 | 0.304109 | +1.13% | Overlapping CIs |
| process.LargeProcessModelBenchmark.coldStartBuildRunReport | 6848.13 | 6031.1 | -11.93% | Separate CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 858.654 | 722.584 | -15.85% | Separate CIs |
| process.TEGprocess.testTEGprocess | 1833.45 | 1811.09 | -1.22% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Full Gradient Theory) | 3.46322 | 3.48335 | +0.58% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000401835 | 0.000525868 | +30.87% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Simple Gradient Theory) | 16.8106 | 16.7272 | -0.50% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate | 55.6805 | 60.8459 | +9.28% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid | 8.68864 | 6.19389 | -28.71% | Separate CIs |
| thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid | 95.1905 | 23.4911 | -75.32% | Separate CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.
