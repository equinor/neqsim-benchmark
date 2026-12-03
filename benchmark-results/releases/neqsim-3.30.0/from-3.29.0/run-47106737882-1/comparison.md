# NeqSim 3.30.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.29.0 |
| Current | 3.30.0 |
| Source commit | `da9e61fd95ad96130c98d4752c5f9214958f1522` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/47106737882) |
| Status | complete |

## Benchmark Suite Changes

Suite revision: `B17-c8f8458933f5`. Compare historical timings only for matching revisions.

| Change | Benchmark file |
| --- | --- |
| added | `src/main/java/com/equinor/neqsim/benchmark/process/IndependentTrainsBenchmark.java` |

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
| baseline | passed (exit 0) | none |
| current | passed (exit 0) | none |

## Benchmark Timing Comparison

NeqSim **3.29.0 -> 3.30.0**, using identical benchmark sources.
Benchmark suite revision: `B17-c8f8458933f5`

**Overall: 5.47% faster** (geometric mean of 44 cases). 3 significantly faster, 2 significantly slower (non-overlapping 99.9% confidence intervals).

44 benchmark/parameter cases: 15 lower, 29 higher, 0 unchanged mean timings.

### By area

Positive gain means faster (geometric-mean time reduction).

| Area | Cases | Gain | Significantly faster / slower |
| --- | ---: | ---: | ---: |
| flash | 7 | -8.79% | 0 / 1 |
| fluidmechanics | 2 | -1.26% | 0 / 0 |
| longrun | 7 | -2.53% | 1 / 1 |
| numerics | 4 | -0.21% | 0 / 0 |
| process | 18 | +18.43% | 2 / 0 |
| thermo | 6 | -6.76% | 0 / 0 |

### Cases

All timing changes, sorted by benchmark. Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| flash.FlashBenchmark.phAndPsFlashWellFluid | 16.0902 | 15.9751 | -0.72% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashLeanGas | 0.891168 | 0.891685 | +0.06% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidPr | 6.39809 | 6.44341 | +0.71% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidSrk | 6.60912 | 6.63105 | +0.33% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidWithProperties | 10.7149 | 10.828 | +1.06% | Overlapping CIs |
| flash.TPflash.testFlash | 352.802 | 362.155 | +2.65% | Overlapping CIs |
| flash.TPflash_UMR.testFlash_UMR | 418.068 | 724.232 | +73.23% | Separate CIs |
| fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState | 400.576 | 404.323 | +0.94% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState | 867.18 | 880.934 | +1.59% | Overlapping CIs |
| longrun.DynamicProcessBenchmark.separationControlTransient | 39989.4 | 85150 | +112.93% | Separate CIs |
| longrun.MlTrainingDataBenchmark.processSurrogateDataset | 145462 | 143955 | -1.04% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=PR) | 12871.5 | 12896.3 | +0.19% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=SRK) | 12571.2 | 12616.8 | +0.36% | Overlapping CIs |
| longrun.PropertyTableBenchmark.olgaThreePhaseTable | 14711.8 | 14949.5 | +1.62% | Overlapping CIs |
| longrun.PropertyTableBenchmark.tpPropertyGrid | 21245.9 | 21204.6 | -0.19% | Overlapping CIs |
| longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp | 52716.3 | 29221.2 | -44.57% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=100) | 6.1339 | 6.16908 | +0.57% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=20) | 0.0798243 | 0.0792014 | -0.78% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine | 0.463634 | 0.466276 | +0.57% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential | 1.1878 | 1.19363 | +0.49% | Overlapping CIs |
| process.Compressor_Benchmark.compressorprocess | 19.4575 | 21.7774 | +11.92% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsParallel | 8.01305 | 8.00955 | -0.04% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsSerial | 18.4136 | 18.6127 | +1.08% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=1) | 3.98183 | 4.17785 | +4.92% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=4) | 16.4247 | 16.6967 | +1.66% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=8) | 32.7401 | 33.604 | +2.64% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=1) | 0.0473854 | 0.0476169 | +0.49% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=4) | 0.133877 | 0.136244 | +1.77% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=8) | 0.218926 | 0.216281 | -1.21% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=1) | 4.10448 | 4.04628 | -1.42% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=4) | 16.3575 | 16.1576 | -1.22% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=8) | 32.0801 | 32.4286 | +1.09% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=1) | 0.0483492 | 0.0489492 | +1.24% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=4) | 0.134464 | 0.13619 | +1.28% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=8) | 0.21722 | 0.218059 | +0.39% | Overlapping CIs |
| process.LargeProcessModelBenchmark.coldStartBuildRunReport | 44043.3 | 6125.89 | -86.09% | Separate CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 5034.64 | 767.601 | -84.75% | Separate CIs |
| process.TEGprocess.testTEGprocess | 1603.71 | 1526.17 | -4.83% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Full Gradient Theory) | 2.83295 | 2.82607 | -0.24% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000236125 | 0.000349398 | +47.97% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Simple Gradient Theory) | 14.7459 | 14.8104 | +0.44% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate | 47.6193 | 47.8168 | +0.41% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid | 8.14095 | 8.1243 | -0.20% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid | 20.1769 | 20.104 | -0.36% | Overlapping CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.
