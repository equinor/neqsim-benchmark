# NeqSim 3.32.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.31.0 |
| Current | 3.32.0 |
| Source commit | `49ec19c85da4d6eba935499a25c30a405b212f2c` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/50454632472) |
| Status | complete |

## Benchmark Suite Changes

Suite revision: `B20-89e933a40a69`. Compare historical timings only for matching revisions.

| Change | Benchmark file |
| --- | --- |
| modified | `src/main/java/com/equinor/neqsim/benchmark/thermo/PhaseEnvelopeBenchmark.java` |

## NeqSim JAR Versions

| Variant | Requested | JAR version | Evidence |
| --- | --- | --- | --- |
| baseline | 3.31.0 | 3.31.0 | embedded Maven pom.properties |
| current | 3.32.0 | 3.32.0 | embedded Maven pom.properties |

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

NeqSim **3.31.0 -> 3.32.0**, using identical benchmark sources.
Benchmark suite revision: `B20-89e933a40a69`

**Overall: 2.00% faster** (geometric mean of 79 cases). 2 significantly faster, 1 significantly slower (non-overlapping 99.9% confidence intervals).

79 benchmark/parameter cases: 36 lower, 43 higher, 0 unchanged mean timings.

### By area

Positive gain means faster (geometric-mean time reduction).

| Area | Cases | Gain | Significantly faster / slower |
| --- | ---: | ---: | ---: |
| flash | 7 | -1.02% | 0 / 0 |
| fluidmechanics | 2 | +2.13% | 0 / 0 |
| longrun | 7 | +4.40% | 0 / 0 |
| numerics | 4 | -0.20% | 0 / 0 |
| process | 53 | +2.54% | 2 / 0 |
| thermo | 6 | -0.83% | 0 / 1 |

### Cases

All timing changes, sorted by benchmark. Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| flash.FlashBenchmark.phAndPsFlashWellFluid | 14.3728 | 14.9277 | +3.86% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashLeanGas | 1.09571 | 1.13046 | +3.17% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidPr | 7.9252 | 8.10248 | +2.24% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidSrk | 8.21632 | 8.46246 | +3.00% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidWithProperties | 13.5342 | 14.3345 | +5.91% | Overlapping CIs |
| flash.TPflash.testFlash | 488.834 | 464.444 | -4.99% | Overlapping CIs |
| flash.TPflash_UMR.testFlash_UMR | 875.745 | 828.308 | -5.42% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState | 500.405 | 484.101 | -3.26% | Overlapping CIs |
| fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState | 1140.67 | 1129.49 | -0.98% | Overlapping CIs |
| longrun.DynamicProcessBenchmark.separationControlTransient | 98084.1 | 98698.8 | +0.63% | Overlapping CIs |
| longrun.MlTrainingDataBenchmark.processSurrogateDataset | 181957 | 158235 | -13.04% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=PR) | 16263.9 | 14822.1 | -8.87% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=SRK) | 15577.9 | 14483 | -7.03% | Overlapping CIs |
| longrun.PropertyTableBenchmark.olgaThreePhaseTable | 19527.5 | 19359.1 | -0.86% | Overlapping CIs |
| longrun.PropertyTableBenchmark.tpPropertyGrid | 26765.3 | 26721.5 | -0.16% | Overlapping CIs |
| longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp | 36184.7 | 35984.6 | -0.55% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=100) | 2.93646 | 2.89701 | -1.34% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=20) | 0.047471 | 0.0489057 | +3.02% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine | 0.578023 | 0.573721 | -0.74% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential | 1.50661 | 1.50571 | -0.06% | Overlapping CIs |
| process.Compressor_Benchmark.compressorprocess | 34.8174 | 8.71869 | -74.96% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=AUTO) | 351.797 | 327.018 | -7.04% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=DIRECT_SUBSTITUTION) | 283.4 | 263.409 | -7.05% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=INSIDE_OUT) | 439.118 | 446.563 | +1.70% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MATRIX_INSIDE_OUT) | 442.511 | 442.706 | +0.04% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MESH_RESIDUAL) | 443.245 | 448.072 | +1.09% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NAPHTALI_SANDHOLM) | 619.778 | 615.701 | -0.66% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NEWTON) | 384.072 | 366.036 | -4.70% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 44.8412 | 39.1408 | -12.71% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=DIRECT_SUBSTITUTION) | 239.534 | 251.457 | +4.98% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=INSIDE_OUT) | 388.695 | 391.036 | +0.60% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MATRIX_INSIDE_OUT) | 384.941 | 392.066 | +1.85% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 181.969 | 187.119 | +2.83% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 46.1196 | 40.542 | -12.09% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NEWTON) | 362.653 | 368.722 | +1.67% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=AUTO) | 989.872 | 961.506 | -2.87% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=DIRECT_SUBSTITUTION) | 859.066 | 876.189 | +1.99% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=INSIDE_OUT) | 1096.9 | 1121.31 | +2.22% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MATRIX_INSIDE_OUT) | 1098.99 | 1105.37 | +0.58% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MESH_RESIDUAL) | 1105.76 | 1103.93 | -0.17% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NAPHTALI_SANDHOLM) | 1285.56 | 1330.55 | +3.50% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NEWTON) | 1009.69 | 1008.87 | -0.08% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 35.2837 | 35.8634 | +1.64% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 85.1229 | 87.0398 | +2.25% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=INSIDE_OUT) | 268.026 | 278.188 | +3.79% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MATRIX_INSIDE_OUT) | 275.4 | 272.953 | -0.89% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MESH_RESIDUAL) | 50.9841 | 53.2261 | +4.40% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NAPHTALI_SANDHOLM) | 32.7307 | 29.8897 | -8.68% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 131.348 | 131.51 | +0.12% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=AUTO) | 162.59 | 155.472 | -4.38% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=DIRECT_SUBSTITUTION) | 100.837 | 99.7414 | -1.09% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=INSIDE_OUT) | 210.261 | 217.779 | +3.58% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MATRIX_INSIDE_OUT) | 209.408 | 216.651 | +3.46% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MESH_RESIDUAL) | 208.599 | 204.768 | -1.84% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NAPHTALI_SANDHOLM) | 283.673 | 307.634 | +8.45% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NEWTON) | 170.009 | 167.874 | -1.26% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsParallel | 10.0079 | 10.1626 | +1.55% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsSerial | 23.7643 | 23.6032 | -0.68% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=1) | 5.59497 | 5.49858 | -1.72% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=4) | 22.4919 | 22.2605 | -1.03% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=8) | 45.199 | 46.9583 | +3.89% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=1) | 0.0592485 | 0.0594345 | +0.31% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=4) | 0.174149 | 0.173018 | -0.65% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=8) | 0.270054 | 0.297965 | +10.34% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=1) | 5.51826 | 5.62895 | +2.01% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=4) | 21.2063 | 21.9004 | +3.27% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=8) | 42.0928 | 42.6754 | +1.38% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=1) | 0.0618025 | 0.0591884 | -4.23% | Separate CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=4) | 0.171939 | 0.17339 | +0.84% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=8) | 0.281815 | 0.29109 | +3.29% | Overlapping CIs |
| process.LargeProcessModelBenchmark.coldStartBuildRunReport | 6688.37 | 6891.3 | +3.03% | Overlapping CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 783.138 | 804.642 | +2.75% | Overlapping CIs |
| process.TEGprocess.testTEGprocess | 1983.77 | 1930.16 | -2.70% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Full Gradient Theory) | 3.63866 | 3.6765 | +1.04% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000315266 | 0.000300254 | -4.76% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Simple Gradient Theory) | 19.8437 | 20.137 | +1.48% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate | 68.1662 | 69.6069 | +2.11% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid | 7.01373 | 7.15278 | +1.98% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid | 26.0541 | 26.9271 | +3.35% | Separate CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.
