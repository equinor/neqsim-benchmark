# NeqSim 3.31.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.30.0 |
| Current | 3.31.0 |
| Source commit | `4875b78670b7be8d6a5f0d9c221e21057f92a980` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/50255787455) |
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

**Overall: 5.47% faster** (geometric mean of 79 cases). 8 significantly faster, 1 significantly slower (non-overlapping 99.9% confidence intervals).

79 benchmark/parameter cases: 41 lower, 38 higher, 0 unchanged mean timings.

### By area

Positive gain means faster (geometric-mean time reduction).

| Area | Cases | Gain | Significantly faster / slower |
| --- | ---: | ---: | ---: |
| flash | 7 | +5.36% | 1 / 0 |
| fluidmechanics | 2 | -0.92% | 0 / 0 |
| longrun | 7 | +1.05% | 0 / 0 |
| numerics | 4 | +39.42% | 2 / 0 |
| process | 53 | +2.13% | 3 / 0 |
| thermo | 6 | +13.22% | 2 / 1 |

### Cases

All timing changes, sorted by benchmark. Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| flash.FlashBenchmark.phAndPsFlashWellFluid | 17.0472 | 12.4801 | -26.79% | Separate CIs |
| flash.FlashBenchmark.tpFlashLeanGas | 1.07787 | 1.06862 | -0.86% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidPr | 7.1545 | 7.1182 | -0.51% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidSrk | 7.38333 | 7.39122 | +0.11% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidWithProperties | 12.3554 | 12.166 | -1.53% | Overlapping CIs |
| flash.TPflash.testFlash | 407.302 | 410.036 | +0.67% | Overlapping CIs |
| flash.TPflash_UMR.testFlash_UMR | 846.158 | 802.781 | -5.13% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState | 476.682 | 472.726 | -0.83% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState | 1055.96 | 1084.46 | +2.70% | Overlapping CIs |
| longrun.DynamicProcessBenchmark.separationControlTransient | 100944 | 93206.3 | -7.67% | Overlapping CIs |
| longrun.MlTrainingDataBenchmark.processSurrogateDataset | 160263 | 161923 | +1.04% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=PR) | 14833.2 | 14852.5 | +0.13% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=SRK) | 14164 | 14244.2 | +0.57% | Overlapping CIs |
| longrun.PropertyTableBenchmark.olgaThreePhaseTable | 16714.8 | 16621.7 | -0.56% | Overlapping CIs |
| longrun.PropertyTableBenchmark.tpPropertyGrid | 23346.5 | 23179.8 | -0.71% | Overlapping CIs |
| longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp | 35827.9 | 35871.1 | +0.12% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=100) | 8.52111 | 2.67466 | -68.61% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=20) | 0.10664 | 0.0467756 | -56.14% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine | 0.763207 | 0.750949 | -1.61% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential | 1.84172 | 1.83134 | -0.56% | Overlapping CIs |
| process.Compressor_Benchmark.compressorprocess | 22.8386 | 22.5039 | -1.47% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=AUTO) | 315.766 | 315.038 | -0.23% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=DIRECT_SUBSTITUTION) | 242.469 | 245.271 | +1.16% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=INSIDE_OUT) | 397.375 | 403.682 | +1.59% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MATRIX_INSIDE_OUT) | 397.597 | 397.054 | -0.14% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MESH_RESIDUAL) | 398.146 | 398.472 | +0.08% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NAPHTALI_SANDHOLM) | 591.24 | 590.612 | -0.11% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NEWTON) | 333.001 | 336.038 | +0.91% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 41.1407 | 42.7708 | +3.96% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=DIRECT_SUBSTITUTION) | 264.705 | 228.436 | -13.70% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=INSIDE_OUT) | 426.292 | 371.128 | -12.94% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MATRIX_INSIDE_OUT) | 429.142 | 371.585 | -13.41% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 181.531 | 160.512 | -11.58% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 38.5037 | 36.8672 | -4.25% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NEWTON) | 399.469 | 348.687 | -12.71% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=AUTO) | 877.069 | 884.356 | +0.83% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=DIRECT_SUBSTITUTION) | 761.883 | 762.362 | +0.06% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=INSIDE_OUT) | 972.706 | 990.395 | +1.82% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MATRIX_INSIDE_OUT) | 967.641 | 969.75 | +0.22% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MESH_RESIDUAL) | 967.433 | 949.258 | -1.88% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NAPHTALI_SANDHOLM) | 1058.21 | 1094.06 | +3.39% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NEWTON) | 863.75 | 854.049 | -1.12% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 27.9917 | 31.187 | +11.42% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 87.7527 | 81.0112 | -7.68% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=INSIDE_OUT) | 293.795 | 261.621 | -10.95% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MATRIX_INSIDE_OUT) | 293.72 | 259.331 | -11.71% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MESH_RESIDUAL) | 52.1163 | 49.0216 | -5.94% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NAPHTALI_SANDHOLM) | 29.4468 | 29.7458 | +1.02% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 141.803 | 124.469 | -12.22% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=AUTO) | 149.458 | 146.537 | -1.95% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=DIRECT_SUBSTITUTION) | 89.8254 | 89.4087 | -0.46% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=INSIDE_OUT) | 190.194 | 191.081 | +0.47% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MATRIX_INSIDE_OUT) | 188.189 | 190.787 | +1.38% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MESH_RESIDUAL) | 190.877 | 188.996 | -0.99% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NAPHTALI_SANDHOLM) | 266.757 | 268.669 | +0.72% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NEWTON) | 154.673 | 155.445 | +0.50% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsParallel | 9.0356 | 9.09264 | +0.63% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsSerial | 20.3754 | 20.4141 | +0.19% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=1) | 4.46641 | 4.56824 | +2.28% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=4) | 17.9984 | 18.5026 | +2.80% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=8) | 36.4135 | 36.5918 | +0.49% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=1) | 0.0651219 | 0.0663134 | +1.83% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=4) | 0.175171 | 0.177645 | +1.41% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=8) | 0.305947 | 0.303844 | -0.69% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=1) | 4.50866 | 4.6381 | +2.87% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=4) | 18.3698 | 18.872 | +2.73% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=8) | 35.5916 | 37.0836 | +4.19% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=1) | 0.0673725 | 0.0667242 | -0.96% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=4) | 0.175859 | 0.176498 | +0.36% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=8) | 0.299265 | 0.299731 | +0.16% | Overlapping CIs |
| process.LargeProcessModelBenchmark.coldStartBuildRunReport | 6919.09 | 6130.38 | -11.40% | Separate CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 868.035 | 745.904 | -14.07% | Separate CIs |
| process.TEGprocess.testTEGprocess | 1848.49 | 1831.22 | -0.93% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Full Gradient Theory) | 3.54608 | 3.54596 | -0.00% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000290463 | 0.000571522 | +96.76% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Simple Gradient Theory) | 17.0004 | 17.2602 | +1.53% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate | 53.388 | 62.5037 | +17.07% | Separate CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid | 8.7581 | 6.38518 | -27.09% | Separate CIs |
| thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid | 97.1391 | 24.3236 | -74.96% | Separate CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.
