# NeqSim 3.30.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.29.0 |
| Current | 3.30.0 |
| Source commit | `bef76c7c0145af0062082ac7ed7fc67f62123e05` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/47131376542) |
| Status | incomplete |

## Benchmark Suite Changes

Suite revision: `B19-d0bcfd4971c2`. Compare historical timings only for matching revisions.

| Change | Benchmark file |
| --- | --- |
| added | `src/main/java/com/equinor/neqsim/benchmark/process/LargeProcessSteadyStateBenchmark.java` |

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
Benchmark suite revision: `B19-d0bcfd4971c2`

**Overall: 56.21% faster** (geometric mean of 78 cases). 37 significantly faster, 3 significantly slower (non-overlapping 99.9% confidence intervals). Indicative only: the comparison is incomplete.

78 benchmark/parameter cases: 59 lower, 19 higher, 0 unchanged mean timings.

### By area

Positive gain means faster (geometric-mean time reduction).

| Area | Cases | Gain | Significantly faster / slower |
| --- | ---: | ---: | ---: |
| flash | 7 | -3.98% | 0 / 1 |
| fluidmechanics | 2 | +5.27% | 1 / 0 |
| longrun | 7 | -1.78% | 1 / 1 |
| numerics | 4 | +2.04% | 0 / 0 |
| process | 52 | +70.96% | 34 / 0 |
| thermo | 6 | +5.22% | 1 / 1 |

### Cases

All timing changes, sorted by benchmark. Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| flash.FlashBenchmark.phAndPsFlashWellFluid | 11.952 | 12.1433 | +1.60% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashLeanGas | 0.728416 | 0.711261 | -2.36% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidPr | 4.98465 | 4.78805 | -3.94% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidSrk | 5.17029 | 4.8937 | -5.35% | Overlapping CIs |
| flash.FlashBenchmark.tpFlashWellFluidWithProperties | 8.45367 | 8.18243 | -3.21% | Overlapping CIs |
| flash.TPflash.testFlash | 272.603 | 260.999 | -4.26% | Overlapping CIs |
| flash.TPflash_UMR.testFlash_UMR | 327.443 | 514.877 | +57.24% | Separate CIs |
| fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState | 316.307 | 294.148 | -7.01% | Separate CIs |
| fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState | 677.69 | 653.915 | -3.51% | Overlapping CIs |
| longrun.DynamicProcessBenchmark.separationControlTransient | 30845.7 | 69639.8 | +125.77% | Separate CIs |
| longrun.MlTrainingDataBenchmark.processSurrogateDataset | 115827 | 114124 | -1.47% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=PR) | 10273.1 | 9918.35 | -3.45% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=SRK) | 9833.15 | 9773.47 | -0.61% | Overlapping CIs |
| longrun.PropertyTableBenchmark.olgaThreePhaseTable | 10957.9 | 11392.5 | +3.97% | Overlapping CIs |
| longrun.PropertyTableBenchmark.tpPropertyGrid | 17241.9 | 16106.4 | -6.59% | Overlapping CIs |
| longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp | 42749.1 | 23337.6 | -45.41% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=100) | 4.67686 | 4.63627 | -0.87% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=20) | 0.0633632 | 0.0641362 | +1.22% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine | 0.350049 | 0.336786 | -3.79% | Overlapping CIs |
| numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential | 0.896853 | 0.855393 | -4.62% | Overlapping CIs |
| process.Compressor_Benchmark.compressorprocess | 13.4989 | 12.4154 | -8.03% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=AUTO) | 263.125 | 199.438 | -24.20% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=DIRECT_SUBSTITUTION) | 662.09 | 146.311 | -77.90% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=INSIDE_OUT) | 341.225 | 250.279 | -26.65% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MATRIX_INSIDE_OUT) | 346.546 | 242.623 | -29.99% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=MESH_RESIDUAL) | 330.193 | 251.596 | -23.80% | Separate CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NAPHTALI_SANDHOLM) | 506.689 | 345.537 | -31.80% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=NEWTON) | 316.102 | 208.723 | -33.97% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 93767.3 | 26.0261 | -99.97% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=INSIDE_OUT) | 50678.7 | 262.604 | -99.48% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MATRIX_INSIDE_OUT) | 49566.4 | 261.358 | -99.47% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 45904.6 | 107.797 | -99.77% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 485.59 | 21.3182 | -95.61% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NEWTON) | 50493.3 | 256.72 | -99.49% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=AUTO) | 725.846 | 596.025 | -17.89% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=DIRECT_SUBSTITUTION) | 2077.22 | 494.236 | -76.21% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=INSIDE_OUT) | 798.961 | 620.282 | -22.36% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MATRIX_INSIDE_OUT) | 777.853 | 625.438 | -19.59% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=MESH_RESIDUAL) | 819.927 | 649.475 | -20.79% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NAPHTALI_SANDHOLM) | 3201.51 | 714.133 | -77.69% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=deethanizer_10, solver=NEWTON) | 705.201 | 574.928 | -18.47% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 1347.57 | 19.9481 | -98.52% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 1143.76 | 54.8601 | -95.20% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=INSIDE_OUT) | 1335.75 | 187.866 | -85.94% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MATRIX_INSIDE_OUT) | 1363.11 | 188.955 | -86.14% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=MESH_RESIDUAL) | 59.2524 | 29.2327 | -50.66% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NAPHTALI_SANDHOLM) | 171.448 | 21.2714 | -87.59% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 1646.71 | 93.5402 | -94.32% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=AUTO) | 128.535 | 94.2082 | -26.71% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=DIRECT_SUBSTITUTION) | 133.263 | 55.1477 | -58.62% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=INSIDE_OUT) | 167.615 | 119.932 | -28.45% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MATRIX_INSIDE_OUT) | 170.321 | 117.683 | -30.91% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=MESH_RESIDUAL) | 163.95 | 119.493 | -27.12% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NAPHTALI_SANDHOLM) | 256.035 | 166.728 | -34.88% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NEWTON) | 139.132 | 99.773 | -28.29% | Separate CIs |
| process.IndependentTrainsBenchmark.compressorsParallel | 5.82027 | 5.88247 | +1.07% | Overlapping CIs |
| process.IndependentTrainsBenchmark.compressorsSerial | 13.7673 | 13.3489 | -3.04% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=1) | 2.87043 | 2.83576 | -1.21% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=4) | 11.8495 | 11.6901 | -1.34% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=8) | 24.0456 | 26.5583 | +10.45% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=1) | 0.0415407 | 0.0429137 | +3.31% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=4) | 0.112005 | 0.114508 | +2.23% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=8) | 0.184496 | 0.188598 | +2.22% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=1) | 2.99348 | 2.96412 | -0.98% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=4) | 12.2313 | 12.2525 | +0.17% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=false, trainCount=8) | 24.5039 | 24.8817 | +1.54% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=1) | 0.0436625 | 0.0425493 | -2.55% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=4) | 0.114694 | 0.115633 | +0.82% | Overlapping CIs |
| process.IndependentTrainsBenchmark.profiledFramework (optimized=true, trainCount=8) | 0.185376 | 0.186932 | +0.84% | Overlapping CIs |
| process.LargeProcessModelBenchmark.coldStartBuildRunReport | 32770.8 | 4801.59 | -85.35% | Separate CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 3747.8 | 584.263 | -84.41% | Separate CIs |
| process.TEGprocess.testTEGprocess | 1248.78 | 1230.71 | -1.45% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Full Gradient Theory) | 2.18527 | 2.28144 | +4.40% | Overlapping CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000353177 | 0.00019676 | -44.29% | Separate CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Simple Gradient Theory) | 11.6825 | 12.0865 | +3.46% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate | 37.3442 | 39.4711 | +5.70% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid | 6.1374 | 6.68516 | +8.93% | Separate CIs |
| thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid | 14.8099 | 15.4957 | +4.63% | Overlapping CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

**Incomplete comparison: some benchmarks did not produce results.**
1 benchmark/parameter cases could not be matched across versions.

Incomplete run; no overall gain is reported. Check the transcript.
