# NeqSim 3.30.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.29.0 |
| Current | 3.30.0 |
| Source commit | `49f11bec6c4c3b370698eb32ad9a7e8447ecf083` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/47115947758) |
| Status | incomplete |


## benchmark-revision.json

```text
{
  "number": 18,
  "label": "B18-0baa4c51acd2",
  "fingerprint": "0baa4c51acd27c45be9fda5f271185c973b4c936e2325768402dd72dcadfaf39",
  "source_commit": "49f11bec6c4c3b370698eb32ad9a7e8447ecf083",
  "updated_at": "2026-12-03",
  "uncommitted_changes": false,
  "scopes": [
    "src/main/java",
    "src/main/resources",
    ".github/scripts/run-benchmark-timings.sh"
  ],
  "files": {
    ".github/scripts/run-benchmark-timings.sh": "0089740a2d51811a4a5949fed8d074d0f1036485eaf0b3ed9907dbc7a742d943",
    "src/main/java/com/equinor/neqsim/benchmark/flash/FlashBenchmark.java": "16e923506b507f652653ce4709a31c2ffd57aca63da4facbb1acb5a408df33c5",
    "src/main/java/com/equinor/neqsim/benchmark/flash/TPflash.java": "5dfd00a3bd4cb4b497da1d3b47f2303f351c3bc570b61b528765919b920031ab",
    "src/main/java/com/equinor/neqsim/benchmark/flash/TPflash_UMR.java": "925cc33c89f7dad0ec3ba4bf2567d283f80790fc465c963b45f4a8202536773e",
    "src/main/java/com/equinor/neqsim/benchmark/fluidmechanics/PipeFlowSolverBenchmark.java": "76fdf4910236068de1c14af59b07a4fa1c33995047d29f1d320549dc36f08cab",
    "src/main/java/com/equinor/neqsim/benchmark/longrun/DynamicProcessBenchmark.java": "3bab84ac0f7f8385726e7ec929741875419736d6381da78025732e80d41d3558",
    "src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java": "d93bb96f7c68276f640350dfb9b0d2be4cd1c4f7d4f41d95fb4f0eb43243c2ad",
    "src/main/java/com/equinor/neqsim/benchmark/longrun/MlTrainingDataBenchmark.java": "ae97558f81d8ed44723329cab636df8e370b769d612aee08542a73f1ee4fb804",
    "src/main/java/com/equinor/neqsim/benchmark/longrun/ProcessSimulationBenchmark.java": "1538f5dab093c51dd7693e8ae621aee8544c18d8d6c55f2e131dc5bc282e5b89",
    "src/main/java/com/equinor/neqsim/benchmark/longrun/PropertyTableBenchmark.java": "9f4a2a4ffa38be670d5034cd8ee337db4529cd2945a78d41cdeb97d4418df7b1",
    "src/main/java/com/equinor/neqsim/benchmark/longrun/TwoFluidTransientBenchmark.java": "36607f1e7c2d1438dbf73e26c0e6787561e513ab963740f78e27059834121af6",
    "src/main/java/com/equinor/neqsim/benchmark/longrun/package-info.java": "349faa2672b4d7ffde90e0e884ddd3bac9d30bc5a1653e28234c77df8275c947",
    "src/main/java/com/equinor/neqsim/benchmark/numerics/LinearAlgebraKernelBenchmark.java": "c65dc1394ea88648f719e2eb2259a0c496fa188221d96ccb0fb7f039b2a06dc7",
    "src/main/java/com/equinor/neqsim/benchmark/process/Compressor_Benchmark.java": "4c5fd06e5e1e1888b1fc7fe9accef39262ccf310f028c7741a1d43d54dcfdd50",
    "src/main/java/com/equinor/neqsim/benchmark/process/DistillationSolverBenchmark.java": "d91297f5a1b41b0b24252eb039833286627ecf8af9588e5701be3290ae71e055",
    "src/main/java/com/equinor/neqsim/benchmark/process/IndependentTrainsBenchmark.java": "b1dbd35a8e874f7945aa911bdff501fd469c90deed3a65b31336953aee3c21e1",
    "src/main/java/com/equinor/neqsim/benchmark/process/LargeProcessModelBenchmark.java": "43aed65eaf92203243dfb1a06204f28466c06b7c6e1b93f532806f806f94ccd0",
    "src/main/java/com/equinor/neqsim/benchmark/process/OilGasPlatformModel.java": "0a0f4df4c9dd8a00bb43a6ead7a9d8edec2ee337e1e05c21672ed09a0eda7b78",
    "src/main/java/com/equinor/neqsim/benchmark/process/TEGprocess.java": "2e3be31a0adf16c5f7ae5c6854babfd8df641e2e9d241ef8467ff16e1de35602",
    "src/main/java/com/equinor/neqsim/benchmark/thermo/InterfacialTensionBenchmark.java": "8774baa0bf170ed6646a4f67b67cb9d9259b8b765202417a6f16bd0892b3d669",
    "src/main/java/com/equinor/neqsim/benchmark/thermo/PhaseEnvelopeBenchmark.java": "7abf7ec3acdca4a3c1599fa3ee33670b708855c207103f16dc8d3e6bb83ca78c",
    "src/main/java/com/equinor/neqsim/benchmark/util/BenchmarkFluids.java": "87ea44ebc643643e5acffedeadb95d6bba553daaed4a026d076f38646c77fdb0",
    "src/main/resources/fluids/platform_feed.e300": "32f4eb0253f888fa2c96a36fe76d26e085dda3308d5a80b11ce9899993aceb7b"
  },
  "changes": {
    "added": [
      "src/main/java/com/equinor/neqsim/benchmark/process/DistillationSolverBenchmark.java"
    ],
    "modified": [],
    "deleted": []
  }
}

```


## benchmark-environment.txt

```text
openjdk version "21.0.13.1" 2026-11-17 LTS
OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS, mixed mode, sharing)
Apache Maven 3.9.15 (98b2cdbfdb5f1ac8781f537ea9acccaed7922349)
Maven home: /usr/share/apache-maven-3.9.15
Java version: 21.0.13.1, vendor: Eclipse Adoptium, runtime: /usr/lib/jvm/temurin-21-jdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "7.0.0-1020-azure", arch: "amd64", family: "unix"
Linux runnervm5g69j 7.0.0-1020-azure #21-Ubuntu SMP PREEMPT Tue Oct 27 22:34:38 UTC 2026 x86_64 GNU/Linux
Architecture:                            x86_64
CPU op-mode(s):                          32-bit, 64-bit
Address sizes:                           48 bits physical, 48 bits virtual
Byte Order:                              Little Endian
CPU(s):                                  4
On-line CPU(s) list:                     0-3
Vendor ID:                               AuthenticAMD
Model name:                              AMD EPYC 9V45 96-Core Processor
CPU family:                              26
Model:                                   2
Thread(s) per core:                      2
Core(s) per socket:                      2
Socket(s):                               1
Stepping:                                1
BogoMIPS:                                5192.19
Flags:                                   fpu vme de pse tsc msr pae mce cx8 apic sep mtrr pge mca cmov pat pse36 clflush mmx fxsr sse sse2 ht syscall nx mmxext fxsr_opt pdpe1gb rdtscp lm constant_tsc rep_good nopl xtopology tsc_reliable nonstop_tsc cpuid extd_apicid aperfmperf tsc_known_freq pni pclmulqdq ssse3 fma cx16 pcid sse4_1 sse4_2 x2apic movbe popcnt aes xsave avx f16c rdrand hypervisor lahf_lm cmp_legacy svm cr8_legacy abm sse4a misalignsse 3dnowprefetch osvw topoext vmmcall fsgsbase bmi1 avx2 smep bmi2 erms invpcid avx512f avx512dq rdseed adx smap avx512ifma clflushopt clwb avx512cd sha_ni avx512bw avx512vl xsaveopt xsavec xgetbv1 xsaves user_shstk avx_vnni avx512_bf16 clzero xsaveerptr rdpru arat npt nrip_save tsc_scale vmcb_clean flushbyasid decodeassists pausefilter pfthreshold v_vmsave_vmload avx512vbmi umip avx512_vbmi2 gfni vaes vpclmulqdq avx512_vnni avx512_bitalg avx512_vpopcntdq rdpid fsrm avx512_vp2intersect
Virtualization:                          AMD-V
Hypervisor vendor:                       Microsoft
Virtualization type:                     full
L1d cache:                               96 KiB (2 instances)
L1i cache:                               64 KiB (2 instances)
L2 cache:                                2 MiB (2 instances)
L3 cache:                                32 MiB (1 instance)
NUMA node(s):                            1
NUMA node0 CPU(s):                       0-3
Vulnerability Gather data sampling:      Not affected
Vulnerability Ghostwrite:                Not affected
Vulnerability Indirect target selection: Not affected
Vulnerability Itlb multihit:             Not affected
Vulnerability L1tf:                      Not affected
Vulnerability Mds:                       Not affected
Vulnerability Meltdown:                  Not affected
Vulnerability Mmio stale data:           Not affected
Vulnerability Old microcode:             Not affected
Vulnerability Reg file data sampling:    Not affected
Vulnerability Retbleed:                  Not affected
Vulnerability Spec rstack overflow:      Vulnerable: Safe RET, no microcode
Vulnerability Spec store bypass:         Vulnerable
Vulnerability Spectre v1:                Mitigation; usercopy/swapgs barriers and __user pointer sanitization
Vulnerability Spectre v2:                Mitigation; Retpolines; STIBP disabled; RSB filling; PBRSB-eIBRS Not affected; BHI Not affected
Vulnerability Srbds:                     Not affected
Vulnerability Tsa:                       Not affected
Vulnerability Tsx async abort:           Not affected
Vulnerability Vmscape:                   Not affected

```


## benchmark-build-summary.md

```text
## Maven Build Results

| Variant | NeqSim | Maven build |
| --- | --- | --- |
| baseline | 3.29.0 | passed |
| current | 3.30.0 | passed |

```


## baseline-artifact.json

```text
{
  "requested_version": "3.29.0",
  "version": "3.29.0",
  "jar": "/home/runner/.m2/repository/com/equinor/neqsim/neqsim/3.29.0/neqsim-3.29.0.jar",
  "source": "embedded Maven pom.properties"
}

```


## current-artifact.json

```text
{
  "requested_version": "3.30.0",
  "version": "3.30.0",
  "jar": "/home/runner/.m2/repository/com/equinor/neqsim/neqsim/3.30.0/neqsim-3.30.0.jar",
  "source": "embedded Maven pom.properties"
}

```


## baseline-build-exit-code.txt

```text
0

```


## baseline-build.log

```text
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------< com.equinor.neqsim:neqsim-benchmark >-----------------
[INFO] Building JMH benchmark sample: Java 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- dependency:3.8.1:build-classpath (default-cli) @ neqsim-benchmark ---
[INFO] Wrote classpath file '/home/runner/work/_temp/baseline-classpath.txt'.
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  9.471 s
[INFO] Finished at: 2026-12-03T13:28:08Z
[INFO] ------------------------------------------------------------------------
NeqSim JAR version: 3.29.0 (neqsim-3.29.0.jar); requested: 3.29.0
$ mvn clean package -DskipTests -Dneqsim.version=3.29.0
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------< com.equinor.neqsim:neqsim-benchmark >-----------------
[INFO] Building JMH benchmark sample: Java 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- clean:2.5:clean (default-clean) @ neqsim-benchmark ---
[INFO] 
[INFO] --- resources:3.4.0:resources (default-resources) @ neqsim-benchmark ---
[INFO] Copying 1 resource from src/main/resources to target/classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ neqsim-benchmark ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 21 source files with javac [debug release 17] to target/classes
[INFO] /home/runner/work/_temp/benchmark-project/src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java: Some input files use or override a deprecated API.
[INFO] /home/runner/work/_temp/benchmark-project/src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java: Recompile with -Xlint:deprecation for details.
[INFO] 
[INFO] --- resources:3.4.0:testResources (default-testResources) @ neqsim-benchmark ---
[INFO] skip non existing resourceDirectory /home/runner/work/_temp/benchmark-project/src/test/resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ neqsim-benchmark ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 8 source files with javac [debug release 17] to target/test-classes
[INFO] 
[INFO] --- surefire:3.5.2:test (default-test) @ neqsim-benchmark ---
[INFO] Tests are skipped.
[INFO] 
[INFO] --- jar:2.4:jar (default-jar) @ neqsim-benchmark ---
[INFO] Building jar: /home/runner/work/_temp/benchmark-project/target/neqsim-benchmark-1.0-SNAPSHOT.jar
[INFO] 
[INFO] --- shade:3.2.1:shade (default) @ neqsim-benchmark ---
[INFO] Including com.equinor.neqsim:neqsim:jar:3.29.0 in the shaded jar.
[INFO] Including org.openjdk.jmh:jmh-core:jar:1.37 in the shaded jar.
[INFO] Including net.sf.jopt-simple:jopt-simple:jar:5.0.4 in the shaded jar.
[INFO] Including org.apache.commons:commons-math3:jar:3.6.1 in the shaded jar.
[WARNING] neqsim-3.29.0.jar, commons-math3-3.6.1.jar define 1301 overlapping classes: 
[WARNING]   - org.apache.commons.math3.optim.linear.LinearOptimizer
[WARNING]   - org.apache.commons.math3.ode.nonstiff.ClassicalRungeKuttaFieldStepInterpolator
[WARNING]   - org.apache.commons.math3.linear.LUDecomposition$Solver
[WARNING]   - org.apache.commons.math3.analysis.function.Gaussian$Parametric
[WARNING]   - org.apache.commons.math3.stat.descriptive.WeightedEvaluation
[WARNING]   - org.apache.commons.math3.analysis.FunctionUtils$3
[WARNING]   - org.apache.commons.math3.stat.descriptive.AbstractStorelessUnivariateStatistic
[WARNING]   - org.apache.commons.math3.ml.clustering.FuzzyKMeansClusterer
[WARNING]   - org.apache.commons.math3.analysis.FunctionUtils$3$1
[WARNING]   - org.apache.commons.math3.ode.nonstiff.MidpointStepInterpolator
[WARNING]   - 1291 more...
[WARNING] maven-shade-plugin has detected that some class files are
[WARNING] present in two or more JARs. When this happens, only one
[WARNING] single version of the class is copied to the uber jar.
[WARNING] Usually this is not harmful and you can skip these warnings,
[WARNING] otherwise try to manually exclude artifacts based on
[WARNING] mvn dependency:tree -Ddetail=true and the above output.
[WARNING] See http://maven.apache.org/plugins/maven-shade-plugin/
[INFO] Replacing /home/runner/work/_temp/benchmark-project/target/benchmarks.jar with /home/runner/work/_temp/benchmark-project/target/neqsim-benchmark-1.0-SNAPSHOT-shaded.jar
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  14.703 s
[INFO] Finished at: 2026-12-03T13:28:24Z
[INFO] ------------------------------------------------------------------------

```


## baseline-benchmarks.txt

```text
Benchmarks: 
com.equinor.neqsim.benchmark.flash.TPflash.testFlash
com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR
com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess
com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess
com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid
com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas
com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr
com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk
com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties
com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState
com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState
com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient
com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset
com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep
com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable
com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid
com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp
com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation
com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine
com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential
com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel
com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial
com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport
com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange
com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension
com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate
com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid
com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid

```


## baseline-benchmarks.log

```text
# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid

# Run progress: 0.00% complete, ETA 00:24:00
# Fork: 1 of 2
# Warmup Iteration   1: 13.303 ms/op
# Warmup Iteration   2: 11.498 ms/op
Iteration   1: 11.659 ms/op
Iteration   2: 11.610 ms/op
Iteration   3: 11.293 ms/op

# Run progress: 0.69% complete, ETA 00:27:20
# Fork: 2 of 2
# Warmup Iteration   1: 14.151 ms/op
# Warmup Iteration   2: 11.766 ms/op
Iteration   1: 11.500 ms/op
Iteration   2: 11.258 ms/op
Iteration   3: 11.860 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  11.530 ±(99.9%) 0.643 ms/op [Average]
  (min, avg, max) = (11.258, 11.530, 11.860), stdev = 0.229
  CI (99.9%): [10.887, 12.173] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas

# Run progress: 1.39% complete, ETA 00:27:07
# Fork: 1 of 2
# Warmup Iteration   1: 0.874 ms/op
# Warmup Iteration   2: 0.707 ms/op
Iteration   1: 0.679 ms/op
Iteration   2: 0.688 ms/op
Iteration   3: 0.678 ms/op

# Run progress: 2.08% complete, ETA 00:26:58
# Fork: 2 of 2
# Warmup Iteration   1: 0.865 ms/op
# Warmup Iteration   2: 0.699 ms/op
Iteration   1: 0.678 ms/op
Iteration   2: 0.676 ms/op
Iteration   3: 0.666 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  0.678 ±(99.9%) 0.019 ms/op [Average]
  (min, avg, max) = (0.666, 0.678, 0.688), stdev = 0.007
  CI (99.9%): [0.658, 0.697] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr

# Run progress: 2.78% complete, ETA 00:26:45
# Fork: 1 of 2
# Warmup Iteration   1: 6.948 ms/op
# Warmup Iteration   2: 4.740 ms/op
Iteration   1: 4.584 ms/op
Iteration   2: 4.573 ms/op
Iteration   3: 4.516 ms/op

# Run progress: 3.47% complete, ETA 00:26:32
# Fork: 2 of 2
# Warmup Iteration   1: 5.913 ms/op
# Warmup Iteration   2: 4.604 ms/op
Iteration   1: 4.692 ms/op
Iteration   2: 4.622 ms/op
Iteration   3: 4.659 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  4.607 ±(99.9%) 0.177 ms/op [Average]
  (min, avg, max) = (4.516, 4.607, 4.692), stdev = 0.063
  CI (99.9%): [4.430, 4.785] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk

# Run progress: 4.17% complete, ETA 00:26:19
# Fork: 1 of 2
# Warmup Iteration   1: 6.339 ms/op
# Warmup Iteration   2: 4.857 ms/op
Iteration   1: 4.817 ms/op
Iteration   2: 4.779 ms/op
Iteration   3: 4.723 ms/op

# Run progress: 4.86% complete, ETA 00:26:09
# Fork: 2 of 2
# Warmup Iteration   1: 7.265 ms/op
# Warmup Iteration   2: 4.885 ms/op
Iteration   1: 4.725 ms/op
Iteration   2: 4.740 ms/op
Iteration   3: 4.665 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  4.741 ±(99.9%) 0.146 ms/op [Average]
  (min, avg, max) = (4.665, 4.741, 4.817), stdev = 0.052
  CI (99.9%): [4.596, 4.887] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties

# Run progress: 5.56% complete, ETA 00:25:56
# Fork: 1 of 2
# Warmup Iteration   1: 13.902 ms/op
# Warmup Iteration   2: 7.860 ms/op
Iteration   1: 7.963 ms/op
Iteration   2: 7.773 ms/op
Iteration   3: 7.765 ms/op

# Run progress: 6.25% complete, ETA 00:25:44
# Fork: 2 of 2
# Warmup Iteration   1: 11.033 ms/op
# Warmup Iteration   2: 8.089 ms/op
Iteration   1: 7.986 ms/op
Iteration   2: 7.746 ms/op
Iteration   3: 7.726 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  7.827 ±(99.9%) 0.325 ms/op [Average]
  (min, avg, max) = (7.726, 7.827, 7.986), stdev = 0.116
  CI (99.9%): [7.502, 8.151] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.TPflash.testFlash

# Run progress: 6.94% complete, ETA 00:25:33
# Fork: 1 of 2
# Warmup Iteration   1: 704.473 ms/op
# Warmup Iteration   2: 272.619 ms/op
Iteration   1: 257.866 ms/op
Iteration   2: 245.982 ms/op
Iteration   3: 246.287 ms/op

# Run progress: 7.64% complete, ETA 00:25:16
# Fork: 2 of 2
# Warmup Iteration   1: 757.922 ms/op
# Warmup Iteration   2: 283.354 ms/op
Iteration   1: 266.469 ms/op
Iteration   2: 251.060 ms/op
Iteration   3: 258.556 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  254.370 ±(99.9%) 22.531 ms/op [Average]
  (min, avg, max) = (245.982, 254.370, 266.469), stdev = 8.035
  CI (99.9%): [231.839, 276.901] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR

# Run progress: 8.33% complete, ETA 00:25:01
# Fork: 1 of 2
# Warmup Iteration   1: 738.065 ms/op
# Warmup Iteration   2: 322.902 ms/op
Iteration   1: 294.620 ms/op
Iteration   2: 295.837 ms/op
Iteration   3: 279.593 ms/op

# Run progress: 9.03% complete, ETA 00:24:47
# Fork: 2 of 2
# Warmup Iteration   1: 761.290 ms/op
# Warmup Iteration   2: 332.369 ms/op
Iteration   1: 306.820 ms/op
Iteration   2: 279.246 ms/op
Iteration   3: 288.215 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  290.722 ±(99.9%) 29.739 ms/op [Average]
  (min, avg, max) = (279.246, 290.722, 306.820), stdev = 10.605
  CI (99.9%): [260.982, 320.461] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState

# Run progress: 9.72% complete, ETA 00:24:34
# Fork: 1 of 2
# Warmup Iteration   1: 536.650 ms/op
# Warmup Iteration   2: 301.553 ms/op
Iteration   1: 291.672 ms/op
Iteration   2: 296.594 ms/op
Iteration   3: 296.830 ms/op

# Run progress: 10.42% complete, ETA 00:24:17
# Fork: 2 of 2
# Warmup Iteration   1: 561.372 ms/op
# Warmup Iteration   2: 311.296 ms/op
Iteration   1: 301.636 ms/op
Iteration   2: 299.758 ms/op
Iteration   3: 295.216 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  296.951 ±(99.9%) 9.782 ms/op [Average]
  (min, avg, max) = (291.672, 296.951, 301.636), stdev = 3.488
  CI (99.9%): [287.169, 306.733] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState

# Run progress: 11.11% complete, ETA 00:24:03
# Fork: 1 of 2
# Warmup Iteration   1: 1295.614 ms/op
# Warmup Iteration   2: 699.563 ms/op
Iteration   1: 652.697 ms/op
Iteration   2: 695.077 ms/op
Iteration   3: 706.817 ms/op

# Run progress: 11.81% complete, ETA 00:23:55
# Fork: 2 of 2
# Warmup Iteration   1: 1275.903 ms/op
# Warmup Iteration   2: 724.963 ms/op
Iteration   1: 683.028 ms/op
Iteration   2: 726.427 ms/op
Iteration   3: 688.627 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  692.112 ±(99.9%) 69.267 ms/op [Average]
  (min, avg, max) = (652.697, 692.112, 726.427), stdev = 24.701
  CI (99.9%): [622.846, 761.379] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation
# Parameters: (nodes = 20)

# Run progress: 12.50% complete, ETA 00:23:44
# Fork: 1 of 2
# Warmup Iteration   1: 0.093 ms/op
# Warmup Iteration   2: 0.068 ms/op
Iteration   1: 0.068 ms/op
Iteration   2: 0.068 ms/op
Iteration   3: 0.068 ms/op

# Run progress: 13.19% complete, ETA 00:23:26
# Fork: 2 of 2
# Warmup Iteration   1: 0.097 ms/op
# Warmup Iteration   2: 0.066 ms/op
Iteration   1: 0.067 ms/op
Iteration   2: 0.065 ms/op
Iteration   3: 0.066 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.067 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.065, 0.067, 0.068), stdev = 0.001
  CI (99.9%): [0.063, 0.071] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation
# Parameters: (nodes = 100)

# Run progress: 13.89% complete, ETA 00:23:08
# Fork: 1 of 2
# Warmup Iteration   1: 6.424 ms/op
# Warmup Iteration   2: 4.701 ms/op
Iteration   1: 5.099 ms/op
Iteration   2: 4.738 ms/op
Iteration   3: 4.778 ms/op

# Run progress: 14.58% complete, ETA 00:22:51
# Fork: 2 of 2
# Warmup Iteration   1: 6.274 ms/op
# Warmup Iteration   2: 4.701 ms/op
Iteration   1: 4.605 ms/op
Iteration   2: 4.942 ms/op
Iteration   3: 4.826 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  4.831 ±(99.9%) 0.480 ms/op [Average]
  (min, avg, max) = (4.605, 4.831, 5.099), stdev = 0.171
  CI (99.9%): [4.351, 5.311] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine

# Run progress: 15.28% complete, ETA 00:22:35
# Fork: 1 of 2
# Warmup Iteration   1: 0.542 ms/op
# Warmup Iteration   2: 0.373 ms/op
Iteration   1: 0.369 ms/op
Iteration   2: 0.360 ms/op
Iteration   3: 0.354 ms/op

# Run progress: 15.97% complete, ETA 00:22:19
# Fork: 2 of 2
# Warmup Iteration   1: 0.490 ms/op
# Warmup Iteration   2: 0.359 ms/op
Iteration   1: 0.344 ms/op
Iteration   2: 0.342 ms/op
Iteration   3: 0.354 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.354 ±(99.9%) 0.028 ms/op [Average]
  (min, avg, max) = (0.342, 0.354, 0.369), stdev = 0.010
  CI (99.9%): [0.325, 0.382] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential

# Run progress: 16.67% complete, ETA 00:22:04
# Fork: 1 of 2
# Warmup Iteration   1: 1.215 ms/op
# Warmup Iteration   2: 0.887 ms/op
Iteration   1: 0.920 ms/op
Iteration   2: 0.918 ms/op
Iteration   3: 0.894 ms/op

# Run progress: 17.36% complete, ETA 00:21:49
# Fork: 2 of 2
# Warmup Iteration   1: 1.333 ms/op
# Warmup Iteration   2: 0.928 ms/op
Iteration   1: 0.880 ms/op
Iteration   2: 0.922 ms/op
Iteration   3: 0.894 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  0.905 ±(99.9%) 0.049 ms/op [Average]
  (min, avg, max) = (0.880, 0.905, 0.922), stdev = 0.018
  CI (99.9%): [0.855, 0.954] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess

# Run progress: 18.06% complete, ETA 00:21:35
# Fork: 1 of 2
# Warmup Iteration   1: 65.287 ms/op
# Warmup Iteration   2: 17.539 ms/op
Iteration   1: 11.547 ms/op
Iteration   2: 12.667 ms/op
Iteration   3: 12.017 ms/op

# Run progress: 18.75% complete, ETA 00:21:21
# Fork: 2 of 2
# Warmup Iteration   1: 62.965 ms/op
# Warmup Iteration   2: 16.868 ms/op
Iteration   1: 16.706 ms/op
Iteration   2: 11.981 ms/op
Iteration   3: 11.513 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  12.739 ±(99.9%) 5.575 ms/op [Average]
  (min, avg, max) = (11.513, 12.739, 16.706), stdev = 1.988
  CI (99.9%): [7.163, 18.314] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = DIRECT_SUBSTITUTION)

# Run progress: 19.44% complete, ETA 00:21:07
# Fork: 1 of 2
# Warmup Iteration   1: 2288.966 ms/op
# Warmup Iteration   2: 837.709 ms/op
Iteration   1: 689.631 ms/op
Iteration   2: 666.918 ms/op
Iteration   3: 682.882 ms/op

# Run progress: 20.14% complete, ETA 00:20:57
# Fork: 2 of 2
# Warmup Iteration   1: 2356.127 ms/op
# Warmup Iteration   2: 784.218 ms/op
Iteration   1: 672.410 ms/op
Iteration   2: 666.769 ms/op
Iteration   3: 688.409 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  677.836 ±(99.9%) 29.343 ms/op [Average]
  (min, avg, max) = (666.769, 677.836, 689.631), stdev = 10.464
  CI (99.9%): [648.493, 707.180] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = INSIDE_OUT)

# Run progress: 20.83% complete, ETA 00:20:49
# Fork: 1 of 2
# Warmup Iteration   1: 1276.370 ms/op
# Warmup Iteration   2: 428.929 ms/op
Iteration   1: 360.474 ms/op
Iteration   2: 355.433 ms/op
Iteration   3: 341.999 ms/op

# Run progress: 21.53% complete, ETA 00:20:39
# Fork: 2 of 2
# Warmup Iteration   1: 1209.832 ms/op
# Warmup Iteration   2: 430.036 ms/op
Iteration   1: 359.735 ms/op
Iteration   2: 362.221 ms/op
Iteration   3: 357.298 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  356.193 ±(99.9%) 20.625 ms/op [Average]
  (min, avg, max) = (341.999, 356.193, 362.221), stdev = 7.355
  CI (99.9%): [335.568, 376.818] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = MATRIX_INSIDE_OUT)

# Run progress: 22.22% complete, ETA 00:20:30
# Fork: 1 of 2
# Warmup Iteration   1: 1214.414 ms/op
# Warmup Iteration   2: 413.611 ms/op
Iteration   1: 365.515 ms/op
Iteration   2: 342.291 ms/op
Iteration   3: 360.878 ms/op

# Run progress: 22.92% complete, ETA 00:20:19
# Fork: 2 of 2
# Warmup Iteration   1: 1305.068 ms/op
# Warmup Iteration   2: 416.402 ms/op
Iteration   1: 381.092 ms/op
Iteration   2: 360.365 ms/op
Iteration   3: 338.204 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  358.057 ±(99.9%) 44.200 ms/op [Average]
  (min, avg, max) = (338.204, 358.057, 381.092), stdev = 15.762
  CI (99.9%): [313.857, 402.258] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = NEWTON)

# Run progress: 23.61% complete, ETA 00:20:10
# Fork: 1 of 2
# Warmup Iteration   1: 1113.985 ms/op
# Warmup Iteration   2: 353.729 ms/op
Iteration   1: 310.267 ms/op
Iteration   2: 308.800 ms/op
Iteration   3: 301.582 ms/op

# Run progress: 24.31% complete, ETA 00:19:59
# Fork: 2 of 2
# Warmup Iteration   1: 1119.913 ms/op
# Warmup Iteration   2: 345.387 ms/op
Iteration   1: 305.568 ms/op
Iteration   2: 295.491 ms/op
Iteration   3: 316.620 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  306.388 ±(99.9%) 20.533 ms/op [Average]
  (min, avg, max) = (295.491, 306.388, 316.620), stdev = 7.322
  CI (99.9%): [285.855, 326.921] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = NAPHTALI_SANDHOLM)

# Run progress: 25.00% complete, ETA 00:19:48
# Fork: 1 of 2
# Warmup Iteration   1: 2406.338 ms/op
# Warmup Iteration   2: 707.329 ms/op
Iteration   1: 541.883 ms/op
Iteration   2: 524.141 ms/op
Iteration   3: 533.683 ms/op

# Run progress: 25.69% complete, ETA 00:19:37
# Fork: 2 of 2
# Warmup Iteration   1: 2341.728 ms/op
# Warmup Iteration   2: 735.629 ms/op
Iteration   1: 565.473 ms/op
Iteration   2: 513.232 ms/op
Iteration   3: 512.850 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  531.877 ±(99.9%) 56.106 ms/op [Average]
  (min, avg, max) = (512.850, 531.877, 565.473), stdev = 20.008
  CI (99.9%): [475.771, 587.983] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = MESH_RESIDUAL)

# Run progress: 26.39% complete, ETA 00:19:27
# Fork: 1 of 2
# Warmup Iteration   1: 1365.185 ms/op
# Warmup Iteration   2: 437.127 ms/op
Iteration   1: 353.259 ms/op
Iteration   2: 350.507 ms/op
Iteration   3: 367.582 ms/op

# Run progress: 27.08% complete, ETA 00:19:18
# Fork: 2 of 2
# Warmup Iteration   1: 1277.906 ms/op
# Warmup Iteration   2: 430.382 ms/op
Iteration   1: 377.014 ms/op
Iteration   2: 355.113 ms/op
Iteration   3: 353.166 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  359.440 ±(99.9%) 29.443 ms/op [Average]
  (min, avg, max) = (350.507, 359.440, 377.014), stdev = 10.500
  CI (99.9%): [329.997, 388.883] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = AUTO)

# Run progress: 27.78% complete, ETA 00:19:08
# Fork: 1 of 2
# Warmup Iteration   1: 1185.346 ms/op
# Warmup Iteration   2: 335.596 ms/op
Iteration   1: 292.068 ms/op
Iteration   2: 278.223 ms/op
Iteration   3: 272.437 ms/op

# Run progress: 28.47% complete, ETA 00:18:57
# Fork: 2 of 2
# Warmup Iteration   1: 1192.834 ms/op
# Warmup Iteration   2: 336.573 ms/op
Iteration   1: 297.338 ms/op
Iteration   2: 264.132 ms/op
Iteration   3: 266.156 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  278.392 ±(99.9%) 38.337 ms/op [Average]
  (min, avg, max) = (264.132, 278.392, 297.338), stdev = 13.671
  CI (99.9%): [240.056, 316.729] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = DIRECT_SUBSTITUTION)

# Run progress: 29.17% complete, ETA 00:18:46
# Fork: 1 of 2
# Warmup Iteration   1: 4294.652 ms/op
# Warmup Iteration   2: 2631.721 ms/op
Iteration   1: 2169.519 ms/op
Iteration   2: 2104.659 ms/op
Iteration   3: 2196.310 ms/op

# Run progress: 29.86% complete, ETA 00:18:41
# Fork: 2 of 2
# Warmup Iteration   1: 4103.706 ms/op
# Warmup Iteration   2: 2566.543 ms/op
Iteration   1: 2304.771 ms/op
Iteration   2: 2175.872 ms/op
Iteration   3: 2130.813 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  2180.324 ±(99.9%) 194.505 ms/op [Average]
  (min, avg, max) = (2104.659, 2180.324, 2304.771), stdev = 69.362
  CI (99.9%): [1985.819, 2374.829] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = INSIDE_OUT)

# Run progress: 30.56% complete, ETA 00:18:36
# Fork: 1 of 2
# Warmup Iteration   1: 2594.433 ms/op
# Warmup Iteration   2: 959.138 ms/op
Iteration   1: 858.003 ms/op
Iteration   2: 879.461 ms/op
Iteration   3: 830.780 ms/op

# Run progress: 31.25% complete, ETA 00:18:30
# Fork: 2 of 2
# Warmup Iteration   1: 2801.530 ms/op
# Warmup Iteration   2: 1025.154 ms/op
Iteration   1: 870.783 ms/op
Iteration   2: 812.589 ms/op
Iteration   3: 792.645 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  840.710 ±(99.9%) 96.365 ms/op [Average]
  (min, avg, max) = (792.645, 840.710, 879.461), stdev = 34.365
  CI (99.9%): [744.344, 937.075] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = MATRIX_INSIDE_OUT)

# Run progress: 31.94% complete, ETA 00:18:22
# Fork: 1 of 2
# Warmup Iteration   1: 2663.374 ms/op
# Warmup Iteration   2: 1067.885 ms/op
Iteration   1: 882.809 ms/op
Iteration   2: 829.279 ms/op
Iteration   3: 847.914 ms/op

# Run progress: 32.64% complete, ETA 00:18:13
# Fork: 2 of 2
# Warmup Iteration   1: 2715.740 ms/op
# Warmup Iteration   2: 1116.437 ms/op
Iteration   1: 934.874 ms/op
Iteration   2: 848.393 ms/op
Iteration   3: 855.065 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  866.389 ±(99.9%) 105.896 ms/op [Average]
  (min, avg, max) = (829.279, 866.389, 934.874), stdev = 37.763
  CI (99.9%): [760.494, 972.285] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = NEWTON)

# Run progress: 33.33% complete, ETA 00:18:06
# Fork: 1 of 2
# Warmup Iteration   1: 2370.461 ms/op
# Warmup Iteration   2: 930.319 ms/op
Iteration   1: 853.721 ms/op
Iteration   2: 754.076 ms/op
Iteration   3: 746.598 ms/op

# Run progress: 34.03% complete, ETA 00:17:57
# Fork: 2 of 2
# Warmup Iteration   1: 2386.953 ms/op
# Warmup Iteration   2: 912.572 ms/op
Iteration   1: 807.103 ms/op
Iteration   2: 742.986 ms/op
Iteration   3: 765.038 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  778.254 ±(99.9%) 122.442 ms/op [Average]
  (min, avg, max) = (742.986, 778.254, 853.721), stdev = 43.664
  CI (99.9%): [655.812, 900.695] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = NAPHTALI_SANDHOLM)

# Run progress: 34.72% complete, ETA 00:17:48
# Fork: 1 of 2
# Warmup Iteration   1: 5447.027 ms/op
# Warmup Iteration   2: 3481.007 ms/op
Iteration   1: 3158.885 ms/op
Iteration   2: 3111.213 ms/op
Iteration   3: 3153.216 ms/op

# Run progress: 35.42% complete, ETA 00:17:50
# Fork: 2 of 2
# Warmup Iteration   1: 5247.718 ms/op
# Warmup Iteration   2: 3339.764 ms/op
Iteration   1: 3251.361 ms/op
Iteration   2: 3080.363 ms/op
Iteration   3: 3152.529 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  3151.261 ±(99.9%) 162.129 ms/op [Average]
  (min, avg, max) = (3080.363, 3151.261, 3251.361), stdev = 57.817
  CI (99.9%): [2989.132, 3313.390] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = MESH_RESIDUAL)

# Run progress: 36.11% complete, ETA 00:17:50
# Fork: 1 of 2
# Warmup Iteration   1: 2363.471 ms/op
# Warmup Iteration   2: 1034.715 ms/op
Iteration   1: 894.027 ms/op
Iteration   2: 838.147 ms/op
Iteration   3: 828.533 ms/op

# Run progress: 36.81% complete, ETA 00:17:40
# Fork: 2 of 2
# Warmup Iteration   1: 2605.819 ms/op
# Warmup Iteration   2: 1076.583 ms/op
Iteration   1: 879.134 ms/op
Iteration   2: 849.756 ms/op
Iteration   3: 834.018 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  853.936 ±(99.9%) 74.731 ms/op [Average]
  (min, avg, max) = (828.533, 853.936, 894.027), stdev = 26.650
  CI (99.9%): [779.205, 928.666] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = AUTO)

# Run progress: 37.50% complete, ETA 00:17:30
# Fork: 1 of 2
# Warmup Iteration   1: 2329.914 ms/op
# Warmup Iteration   2: 887.182 ms/op
Iteration   1: 788.950 ms/op
Iteration   2: 720.391 ms/op
Iteration   3: 713.151 ms/op

# Run progress: 38.19% complete, ETA 00:17:19
# Fork: 2 of 2
# Warmup Iteration   1: 2349.110 ms/op
# Warmup Iteration   2: 904.773 ms/op
Iteration   1: 744.526 ms/op
Iteration   2: 725.695 ms/op
Iteration   3: 735.492 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  738.034 ±(99.9%) 76.526 ms/op [Average]
  (min, avg, max) = (713.151, 738.034, 788.950), stdev = 27.290
  CI (99.9%): [661.508, 814.560] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = DIRECT_SUBSTITUTION)

# Run progress: 38.89% complete, ETA 00:17:08
# Fork: 1 of 2
# Warmup Iteration   1: 2454.209 ms/op
# Warmup Iteration   2: 1240.585 ms/op
Iteration   1: 1157.228 ms/op
Iteration   2: 1122.749 ms/op
Iteration   3: 1131.664 ms/op

# Run progress: 39.58% complete, ETA 00:16:56
# Fork: 2 of 2
# Warmup Iteration   1: 2699.769 ms/op
# Warmup Iteration   2: 1300.817 ms/op
Iteration   1: 1191.024 ms/op
Iteration   2: 1162.337 ms/op
Iteration   3: 1148.598 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1152.267 ±(99.9%) 67.967 ms/op [Average]
  (min, avg, max) = (1122.749, 1152.267, 1191.024), stdev = 24.238
  CI (99.9%): [1084.300, 1220.234] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = INSIDE_OUT)

# Run progress: 40.28% complete, ETA 00:16:46
# Fork: 1 of 2
# Warmup Iteration   1: 3018.833 ms/op
# Warmup Iteration   2: 1474.043 ms/op
Iteration   1: 1406.626 ms/op
Iteration   2: 1366.308 ms/op
Iteration   3: 1330.273 ms/op

# Run progress: 40.97% complete, ETA 00:16:38
# Fork: 2 of 2
# Warmup Iteration   1: 2910.681 ms/op
# Warmup Iteration   2: 1475.342 ms/op
Iteration   1: 1427.901 ms/op
Iteration   2: 1393.134 ms/op
Iteration   3: 1347.044 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1378.548 ±(99.9%) 104.243 ms/op [Average]
  (min, avg, max) = (1330.273, 1378.548, 1427.901), stdev = 37.174
  CI (99.9%): [1274.304, 1482.791] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = MATRIX_INSIDE_OUT)

# Run progress: 41.67% complete, ETA 00:16:30
# Fork: 1 of 2
# Warmup Iteration   1: 2987.204 ms/op
# Warmup Iteration   2: 1500.886 ms/op
Iteration   1: 1397.944 ms/op
Iteration   2: 1348.842 ms/op
Iteration   3: 1354.909 ms/op

# Run progress: 42.36% complete, ETA 00:16:22
# Fork: 2 of 2
# Warmup Iteration   1: 2924.795 ms/op
# Warmup Iteration   2: 1527.989 ms/op
Iteration   1: 1390.888 ms/op
Iteration   2: 1352.171 ms/op
Iteration   3: 1368.770 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1368.921 ±(99.9%) 58.888 ms/op [Average]
  (min, avg, max) = (1348.842, 1368.921, 1397.944), stdev = 21.000
  CI (99.9%): [1310.033, 1427.808] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = NEWTON)

# Run progress: 43.06% complete, ETA 00:16:14
# Fork: 1 of 2
# Warmup Iteration   1: 3083.782 ms/op
# Warmup Iteration   2: 1809.667 ms/op
Iteration   1: 1680.789 ms/op
Iteration   2: 1686.217 ms/op
Iteration   3: 1646.166 ms/op

# Run progress: 43.75% complete, ETA 00:16:08
# Fork: 2 of 2
# Warmup Iteration   1: 3003.069 ms/op
# Warmup Iteration   2: 1752.700 ms/op
Iteration   1: 1695.522 ms/op
Iteration   2: 1683.626 ms/op
Iteration   3: 1687.828 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1680.025 ±(99.9%) 48.560 ms/op [Average]
  (min, avg, max) = (1646.166, 1680.025, 1695.522), stdev = 17.317
  CI (99.9%): [1631.465, 1728.585] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = NAPHTALI_SANDHOLM)

# Run progress: 44.44% complete, ETA 00:16:03
# Fork: 1 of 2
# Warmup Iteration   1: 734.152 ms/op
# Warmup Iteration   2: 243.849 ms/op
Iteration   1: 196.513 ms/op
Iteration   2: 182.164 ms/op
Iteration   3: 166.670 ms/op

# Run progress: 45.14% complete, ETA 00:15:49
# Fork: 2 of 2
# Warmup Iteration   1: 721.457 ms/op
# Warmup Iteration   2: 237.788 ms/op
Iteration   1: 190.614 ms/op
Iteration   2: 179.694 ms/op
Iteration   3: 173.944 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  181.600 ±(99.9%) 30.439 ms/op [Average]
  (min, avg, max) = (166.670, 181.600, 196.513), stdev = 10.855
  CI (99.9%): [151.161, 212.039] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = MESH_RESIDUAL)

# Run progress: 45.83% complete, ETA 00:15:36
# Fork: 1 of 2
# Warmup Iteration   1: 412.162 ms/op
# Warmup Iteration   2: 88.948 ms/op
Iteration   1: 66.247 ms/op
Iteration   2: 61.341 ms/op
Iteration   3: 63.595 ms/op

# Run progress: 46.53% complete, ETA 00:15:22
# Fork: 2 of 2
# Warmup Iteration   1: 298.560 ms/op
# Warmup Iteration   2: 77.715 ms/op
Iteration   1: 61.721 ms/op
Iteration   2: 58.539 ms/op
Iteration   3: 59.486 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  61.821 ±(99.9%) 7.852 ms/op [Average]
  (min, avg, max) = (58.539, 61.821, 66.247), stdev = 2.800
  CI (99.9%): [53.970, 69.673] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = AUTO)

# Run progress: 47.22% complete, ETA 00:15:09
# Fork: 1 of 2
# Warmup Iteration   1: 2725.781 ms/op
# Warmup Iteration   2: 1437.676 ms/op
Iteration   1: 1428.394 ms/op
Iteration   2: 1340.291 ms/op
Iteration   3: 1363.175 ms/op

# Run progress: 47.92% complete, ETA 00:14:59
# Fork: 2 of 2
# Warmup Iteration   1: 2887.128 ms/op
# Warmup Iteration   2: 1432.909 ms/op
Iteration   1: 1319.833 ms/op
Iteration   2: 1369.886 ms/op
Iteration   3: 1392.801 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1369.063 ±(99.9%) 107.664 ms/op [Average]
  (min, avg, max) = (1319.833, 1369.063, 1428.394), stdev = 38.394
  CI (99.9%): [1261.399, 1476.727] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = DIRECT_SUBSTITUTION)

# Run progress: 48.61% complete, ETA 00:14:49
# Fork: 1 of 2
# Warmup Iteration   1: <failure>

java.lang.IllegalStateException: debutanizer/DIRECT_SUBSTITUTION: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: DIRECT_SUBSTITUTION
  Last solver used: DIRECT_SUBSTITUTION
  Solve status: FALLBACK_PRODUCTS
  Solve status reason: Public products were generated from guarded fallback flash products
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 13.489172509 s
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual -0.5307361845834218 
    temperature: 0.9025744356735643 K (tolerance 0.1)
    applied temperature step: 0.4512872178367857 K
    internal flow change per sweep: 3.159142063578031 of total feed (tolerance 0.0125, growth 0.10885741388755449, growth ratio Infinity, accumulating=true)
    mass: 2.895692360120301E-16 (tolerance 0.2)
    energy: 3.815374989605379E-9 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.5307361845834218 (tolerance 1.0, enforced=false)
      material: 0.3856477788156848, equilibrium: 1.0998535415691091E-11, summation: 2.220446049250313E-16, energy: 1.907687498441961E-9, product draw: 0.0, specification: 0.5307361845834218
      per-tray material imbalance: 0.21914732975296478 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (3.16 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.21914732975296478, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
    - Inspect the residual above the tolerance: temperature usually points to tray/specification oscillation, while mass residual points to stream wiring or divergent internal L/V traffic.

	at com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.runColumn(DistillationSolverBenchmark.java:159)
	at com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn(DistillationSolverBenchmark.java:179)
	at com.equinor.neqsim.benchmark.process.jmh_generated.DistillationSolverBenchmark_representativeColumn_jmhTest.representativeColumn_avgt_jmhStub(DistillationSolverBenchmark_representativeColumn_jmhTest.java:195)
	at com.equinor.neqsim.benchmark.process.jmh_generated.DistillationSolverBenchmark_representativeColumn_jmhTest.representativeColumn_AverageTime(DistillationSolverBenchmark_representativeColumn_jmhTest.java:157)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at org.openjdk.jmh.runner.BenchmarkHandler$BenchmarkTask.call(BenchmarkHandler.java:527)
	at org.openjdk.jmh.runner.BenchmarkHandler$BenchmarkTask.call(BenchmarkHandler.java:504)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:317)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:572)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:317)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1144)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:642)
	at java.base/java.lang.Thread.run(Thread.java:1583)



# Run progress: 49.31% complete, ETA 00:14:40
# Fork: 2 of 2
# Warmup Iteration   1: <failure>

java.lang.IllegalStateException: debutanizer/DIRECT_SUBSTITUTION: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: DIRECT_SUBSTITUTION
  Last solver used: DIRECT_SUBSTITUTION
  Solve status: FALLBACK_PRODUCTS
  Solve status reason: Public products were generated from guarded fallback flash products
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 12.976749366 s
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual -0.5307361845834218 
    temperature: 0.9025744356735643 K (tolerance 0.1)
    applied temperature step: 0.4512872178367857 K
    internal flow change per sweep: 3.159142063578031 of total feed (tolerance 0.0125, growth 0.10885741388755449, growth ratio Infinity, accumulating=true)
    mass: 2.895692360120301E-16 (tolerance 0.2)
    energy: 3.815374989605379E-9 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.5307361845834218 (tolerance 1.0, enforced=false)
      material: 0.3856477788156848, equilibrium: 1.0998535415691091E-11, summation: 2.220446049250313E-16, energy: 1.907687498441961E-9, product draw: 0.0, specification: 0.5307361845834218
      per-tray material imbalance: 0.21914732975296478 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (3.16 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.21914732975296478, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
    - Inspect the residual above the tolerance: temperature usually points to tray/specification oscillation, while mass residual points to stream wiring or divergent internal L/V traffic.

	at com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.runColumn(DistillationSolverBenchmark.java:159)
	at com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn(DistillationSolverBenchmark.java:179)
	at com.equinor.neqsim.benchmark.process.jmh_generated.DistillationSolverBenchmark_representativeColumn_jmhTest.representativeColumn_avgt_jmhStub(DistillationSolverBenchmark_representativeColumn_jmhTest.java:195)
	at com.equinor.neqsim.benchmark.process.jmh_generated.DistillationSolverBenchmark_representativeColumn_jmhTest.representativeColumn_AverageTime(DistillationSolverBenchmark_representativeColumn_jmhTest.java:157)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at org.openjdk.jmh.runner.BenchmarkHandler$BenchmarkTask.call(BenchmarkHandler.java:527)
	at org.openjdk.jmh.runner.BenchmarkHandler$BenchmarkTask.call(BenchmarkHandler.java:504)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:317)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:572)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:317)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1144)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:642)
	at java.base/java.lang.Thread.run(Thread.java:1583)




# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = INSIDE_OUT)

# Run progress: 50.00% complete, ETA 00:14:30
# Fork: 1 of 2
# Warmup Iteration   1: 49737.583 ms/op
# Warmup Iteration   2: 47584.185 ms/op
Iteration   1: 46539.493 ms/op
Iteration   2: 46469.939 ms/op
Iteration   3: 46527.086 ms/op

# Run progress: 50.69% complete, ETA 00:17:57
# Fork: 2 of 2
# Warmup Iteration   1: 49025.646 ms/op
# Warmup Iteration   2: 49157.856 ms/op
Iteration   1: 48376.746 ms/op
Iteration   2: 47506.527 ms/op
Iteration   3: 49109.875 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  47421.611 ±(99.9%) 3136.108 ms/op [Average]
  (min, avg, max) = (46469.939, 47421.611, 49109.875), stdev = 1118.366
  CI (99.9%): [44285.503, 50557.719] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = MATRIX_INSIDE_OUT)

# Run progress: 51.39% complete, ETA 00:21:17
# Fork: 1 of 2
# Warmup Iteration   1: 51390.786 ms/op
# Warmup Iteration   2: 48403.719 ms/op
Iteration   1: 49345.083 ms/op
Iteration   2: 50230.272 ms/op
Iteration   3: 49279.925 ms/op

# Run progress: 52.08% complete, ETA 00:24:31
# Fork: 2 of 2
# Warmup Iteration   1: 53096.108 ms/op
# Warmup Iteration   2: 50395.150 ms/op
Iteration   1: 48904.853 ms/op
Iteration   2: 48309.473 ms/op
Iteration   3: 49178.494 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  49208.017 ±(99.9%) 1759.781 ms/op [Average]
  (min, avg, max) = (48309.473, 49208.017, 50230.272), stdev = 627.555
  CI (99.9%): [47448.236, 50967.797] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = NEWTON)

# Run progress: 52.78% complete, ETA 00:27:35
# Fork: 1 of 2
# Warmup Iteration   1: 50176.519 ms/op
# Warmup Iteration   2: 48017.729 ms/op
Iteration   1: 48770.312 ms/op
Iteration   2: 48936.297 ms/op
Iteration   3: 49952.262 ms/op

# Run progress: 53.47% complete, ETA 00:30:23
# Fork: 2 of 2
# Warmup Iteration   1: 52898.786 ms/op
# Warmup Iteration   2: 50130.603 ms/op
Iteration   1: 48853.133 ms/op
Iteration   2: 49629.088 ms/op
Iteration   3: 49692.638 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  49305.622 ±(99.9%) 1430.003 ms/op [Average]
  (min, avg, max) = (48770.312, 49305.622, 49952.262), stdev = 509.953
  CI (99.9%): [47875.619, 50735.624] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = NAPHTALI_SANDHOLM)

# Run progress: 54.17% complete, ETA 00:33:06
# Fork: 1 of 2
# Warmup Iteration   1: 2077.262 ms/op
# Warmup Iteration   2: 557.501 ms/op
Iteration   1: 484.100 ms/op
Iteration   2: 457.200 ms/op
Iteration   3: 441.305 ms/op

# Run progress: 54.86% complete, ETA 00:32:21
# Fork: 2 of 2
# Warmup Iteration   1: 1205.084 ms/op
# Warmup Iteration   2: 540.942 ms/op
Iteration   1: 449.132 ms/op
Iteration   2: 439.626 ms/op
Iteration   3: 455.923 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  454.548 ±(99.9%) 45.382 ms/op [Average]
  (min, avg, max) = (439.626, 454.548, 484.100), stdev = 16.184
  CI (99.9%): [409.165, 499.930] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = MESH_RESIDUAL)

# Run progress: 55.56% complete, ETA 00:31:36
# Fork: 1 of 2
# Warmup Iteration   1: 48006.833 ms/op
# Warmup Iteration   2: 45799.381 ms/op
Iteration   1: 44697.479 ms/op
Iteration   2: 44024.019 ms/op
Iteration   3: 44383.723 ms/op

# Run progress: 56.25% complete, ETA 00:33:40
# Fork: 2 of 2
# Warmup Iteration   1: 46519.965 ms/op
# Warmup Iteration   2: 43309.173 ms/op
Iteration   1: 44038.039 ms/op
Iteration   2: 43740.766 ms/op
Iteration   3: 43482.007 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  44061.006 ±(99.9%) 1221.631 ms/op [Average]
  (min, avg, max) = (43482.007, 44061.006, 44697.479), stdev = 435.645
  CI (99.9%): [42839.375, 45282.636] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = AUTO)

# Run progress: 56.94% complete, ETA 00:35:31
# Fork: 1 of 2
# Warmup Iteration   1: 92896.495 ms/op
# Warmup Iteration   2: 90405.216 ms/op
Iteration   1: 91245.613 ms/op
Iteration   2: 89947.644 ms/op
Iteration   3: 92035.701 ms/op

# Run progress: 57.64% complete, ETA 00:40:07
# Fork: 2 of 2
# Warmup Iteration   1: 95479.051 ms/op
# Warmup Iteration   2: 90725.260 ms/op
Iteration   1: 89124.239 ms/op
Iteration   2: 91923.601 ms/op
Iteration   3: 91789.530 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  91011.055 ±(99.9%) 3373.100 ms/op [Average]
  (min, avg, max) = (89124.239, 91011.055, 92035.701), stdev = 1202.880
  CI (99.9%): [87637.955, 94384.154] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = DIRECT_SUBSTITUTION)

# Run progress: 58.33% complete, ETA 00:44:28
# Fork: 1 of 2
# Warmup Iteration   1: 513.090 ms/op
# Warmup Iteration   2: 172.502 ms/op
Iteration   1: 141.728 ms/op
Iteration   2: 139.597 ms/op
Iteration   3: 138.342 ms/op

# Run progress: 59.03% complete, ETA 00:43:20
# Fork: 2 of 2
# Warmup Iteration   1: 562.002 ms/op
# Warmup Iteration   2: 171.334 ms/op
Iteration   1: 141.128 ms/op
Iteration   2: 138.974 ms/op
Iteration   3: 136.580 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  139.391 ±(99.9%) 5.276 ms/op [Average]
  (min, avg, max) = (136.580, 139.391, 141.728), stdev = 1.881
  CI (99.9%): [134.115, 144.667] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = INSIDE_OUT)

# Run progress: 59.72% complete, ETA 00:42:13
# Fork: 1 of 2
# Warmup Iteration   1: 554.220 ms/op
# Warmup Iteration   2: 196.871 ms/op
Iteration   1: 180.935 ms/op
Iteration   2: 168.178 ms/op
Iteration   3: 171.568 ms/op

# Run progress: 60.42% complete, ETA 00:41:08
# Fork: 2 of 2
# Warmup Iteration   1: 691.273 ms/op
# Warmup Iteration   2: 202.369 ms/op
Iteration   1: 182.777 ms/op
Iteration   2: 184.961 ms/op
Iteration   3: 177.007 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  177.571 ±(99.9%) 18.500 ms/op [Average]
  (min, avg, max) = (168.178, 177.571, 184.961), stdev = 6.597
  CI (99.9%): [159.071, 196.071] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = MATRIX_INSIDE_OUT)

# Run progress: 61.11% complete, ETA 00:40:04
# Fork: 1 of 2
# Warmup Iteration   1: 553.317 ms/op
# Warmup Iteration   2: 203.931 ms/op
Iteration   1: 172.538 ms/op
Iteration   2: 172.583 ms/op
Iteration   3: 170.013 ms/op

# Run progress: 61.81% complete, ETA 00:39:01
# Fork: 2 of 2
# Warmup Iteration   1: 713.767 ms/op
# Warmup Iteration   2: 213.672 ms/op
Iteration   1: 165.674 ms/op
Iteration   2: 161.175 ms/op
Iteration   3: 163.519 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  167.584 ±(99.9%) 13.546 ms/op [Average]
  (min, avg, max) = (161.175, 167.584, 172.583), stdev = 4.831
  CI (99.9%): [154.038, 181.130] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = NEWTON)

# Run progress: 62.50% complete, ETA 00:37:59
# Fork: 1 of 2
# Warmup Iteration   1: 428.156 ms/op
# Warmup Iteration   2: 161.810 ms/op
Iteration   1: 138.428 ms/op
Iteration   2: 138.619 ms/op
Iteration   3: 133.674 ms/op

# Run progress: 63.19% complete, ETA 00:36:59
# Fork: 2 of 2
# Warmup Iteration   1: 515.889 ms/op
# Warmup Iteration   2: 166.945 ms/op
Iteration   1: 147.288 ms/op
Iteration   2: 140.108 ms/op
Iteration   3: 135.600 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  138.953 ±(99.9%) 13.171 ms/op [Average]
  (min, avg, max) = (133.674, 138.953, 147.288), stdev = 4.697
  CI (99.9%): [125.781, 152.124] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = NAPHTALI_SANDHOLM)

# Run progress: 63.89% complete, ETA 00:35:59
# Fork: 1 of 2
# Warmup Iteration   1: 1031.704 ms/op
# Warmup Iteration   2: 319.915 ms/op
Iteration   1: 239.863 ms/op
Iteration   2: 241.785 ms/op
Iteration   3: 248.999 ms/op

# Run progress: 64.58% complete, ETA 00:35:01
# Fork: 2 of 2
# Warmup Iteration   1: 1168.134 ms/op
# Warmup Iteration   2: 363.001 ms/op
Iteration   1: 262.389 ms/op
Iteration   2: 267.857 ms/op
Iteration   3: 235.150 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  249.341 ±(99.9%) 36.809 ms/op [Average]
  (min, avg, max) = (235.150, 249.341, 267.857), stdev = 13.126
  CI (99.9%): [212.532, 286.149] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = MESH_RESIDUAL)

# Run progress: 65.28% complete, ETA 00:34:04
# Fork: 1 of 2
# Warmup Iteration   1: 732.968 ms/op
# Warmup Iteration   2: 213.590 ms/op
Iteration   1: 176.237 ms/op
Iteration   2: 168.243 ms/op
Iteration   3: 158.388 ms/op

# Run progress: 65.97% complete, ETA 00:33:08
# Fork: 2 of 2
# Warmup Iteration   1: 677.127 ms/op
# Warmup Iteration   2: 186.919 ms/op
Iteration   1: 169.249 ms/op
Iteration   2: 179.152 ms/op
Iteration   3: 169.252 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  170.087 ±(99.9%) 20.286 ms/op [Average]
  (min, avg, max) = (158.388, 170.087, 179.152), stdev = 7.234
  CI (99.9%): [149.801, 190.373] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = AUTO)

# Run progress: 66.67% complete, ETA 00:32:12
# Fork: 1 of 2
# Warmup Iteration   1: 680.667 ms/op
# Warmup Iteration   2: 176.320 ms/op
Iteration   1: 139.154 ms/op
Iteration   2: 127.751 ms/op
Iteration   3: 134.571 ms/op

# Run progress: 67.36% complete, ETA 00:31:17
# Fork: 2 of 2
# Warmup Iteration   1: 711.412 ms/op
# Warmup Iteration   2: 194.154 ms/op
Iteration   1: 141.590 ms/op
Iteration   2: 138.424 ms/op
Iteration   3: 135.088 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  136.096 ±(99.9%) 13.620 ms/op [Average]
  (min, avg, max) = (127.751, 136.096, 141.590), stdev = 4.857
  CI (99.9%): [122.477, 149.716] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel

# Run progress: 68.06% complete, ETA 00:30:24
# Fork: 1 of 2
# Warmup Iteration   1: 12.204 ms/op
# Warmup Iteration   2: 7.436 ms/op
Iteration   1: 7.670 ms/op
Iteration   2: 8.027 ms/op
Iteration   3: 7.436 ms/op

# Run progress: 68.75% complete, ETA 00:29:32
# Fork: 2 of 2
# Warmup Iteration   1: 17.056 ms/op
# Warmup Iteration   2: 7.327 ms/op
Iteration   1: 7.162 ms/op
Iteration   2: 7.545 ms/op
Iteration   3: 7.607 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  7.574 ±(99.9%) 0.798 ms/op [Average]
  (min, avg, max) = (7.162, 7.574, 8.027), stdev = 0.285
  CI (99.9%): [6.776, 8.373] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial

# Run progress: 69.44% complete, ETA 00:28:40
# Fork: 1 of 2
# Warmup Iteration   1: 21.822 ms/op
# Warmup Iteration   2: 15.540 ms/op
Iteration   1: 14.679 ms/op
Iteration   2: 14.723 ms/op
Iteration   3: 14.395 ms/op

# Run progress: 70.14% complete, ETA 00:27:50
# Fork: 2 of 2
# Warmup Iteration   1: 19.876 ms/op
# Warmup Iteration   2: 14.633 ms/op
Iteration   1: 15.272 ms/op
Iteration   2: 14.435 ms/op
Iteration   3: 15.013 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  14.753 ±(99.9%) 0.949 ms/op [Average]
  (min, avg, max) = (14.395, 14.753, 15.272), stdev = 0.339
  CI (99.9%): [13.804, 15.702] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = false, trainCount = 1)

# Run progress: 70.83% complete, ETA 00:27:00
# Fork: 1 of 2
# Warmup Iteration   1: 5.964 ms/op
# Warmup Iteration   2: 3.578 ms/op
Iteration   1: 3.148 ms/op
Iteration   2: 3.048 ms/op
Iteration   3: 3.214 ms/op

# Run progress: 71.53% complete, ETA 00:26:10
# Fork: 2 of 2
# Warmup Iteration   1: 5.410 ms/op
# Warmup Iteration   2: 3.330 ms/op
Iteration   1: 3.080 ms/op
Iteration   2: 3.085 ms/op
Iteration   3: 3.140 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  3.119 ±(99.9%) 0.168 ms/op [Average]
  (min, avg, max) = (3.048, 3.119, 3.214), stdev = 0.060
  CI (99.9%): [2.951, 3.288] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = false, trainCount = 4)

# Run progress: 72.22% complete, ETA 00:25:22
# Fork: 1 of 2
# Warmup Iteration   1: 25.143 ms/op
# Warmup Iteration   2: 14.879 ms/op
Iteration   1: 12.558 ms/op
Iteration   2: 12.396 ms/op
Iteration   3: 12.666 ms/op

# Run progress: 72.92% complete, ETA 00:24:34
# Fork: 2 of 2
# Warmup Iteration   1: 23.537 ms/op
# Warmup Iteration   2: 13.828 ms/op
Iteration   1: 13.038 ms/op
Iteration   2: 12.324 ms/op
Iteration   3: 12.555 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  12.589 ±(99.9%) 0.706 ms/op [Average]
  (min, avg, max) = (12.324, 12.589, 13.038), stdev = 0.252
  CI (99.9%): [11.883, 13.296] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = false, trainCount = 8)

# Run progress: 73.61% complete, ETA 00:23:47
# Fork: 1 of 2
# Warmup Iteration   1: 47.435 ms/op
# Warmup Iteration   2: 28.094 ms/op
Iteration   1: 25.403 ms/op
Iteration   2: 24.245 ms/op
Iteration   3: 24.937 ms/op

# Run progress: 74.31% complete, ETA 00:23:01
# Fork: 2 of 2
# Warmup Iteration   1: 34.844 ms/op
# Warmup Iteration   2: 29.357 ms/op
Iteration   1: 24.825 ms/op
Iteration   2: 25.181 ms/op
Iteration   3: 24.059 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  24.775 ±(99.9%) 1.474 ms/op [Average]
  (min, avg, max) = (24.059, 24.775, 25.403), stdev = 0.526
  CI (99.9%): [23.301, 26.249] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = true, trainCount = 1)

# Run progress: 75.00% complete, ETA 00:22:15
# Fork: 1 of 2
# Warmup Iteration   1: 0.058 ms/op
# Warmup Iteration   2: 0.044 ms/op
Iteration   1: 0.045 ms/op
Iteration   2: 0.045 ms/op
Iteration   3: 0.045 ms/op

# Run progress: 75.69% complete, ETA 00:21:30
# Fork: 2 of 2
# Warmup Iteration   1: 0.061 ms/op
# Warmup Iteration   2: 0.045 ms/op
Iteration   1: 0.043 ms/op
Iteration   2: 0.045 ms/op
Iteration   3: 0.045 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.045 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.043, 0.045, 0.045), stdev = 0.001
  CI (99.9%): [0.042, 0.047] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = true, trainCount = 4)

# Run progress: 76.39% complete, ETA 00:20:45
# Fork: 1 of 2
# Warmup Iteration   1: 0.266 ms/op
# Warmup Iteration   2: 0.294 ms/op
Iteration   1: 0.269 ms/op
Iteration   2: 0.401 ms/op
Iteration   3: 0.230 ms/op

# Run progress: 77.08% complete, ETA 00:20:01
# Fork: 2 of 2
# Warmup Iteration   1: 0.238 ms/op
# Warmup Iteration   2: 0.189 ms/op
Iteration   1: 0.251 ms/op
Iteration   2: 0.325 ms/op
Iteration   3: 0.228 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.284 ±(99.9%) 0.189 ms/op [Average]
  (min, avg, max) = (0.228, 0.284, 0.401), stdev = 0.067
  CI (99.9%): [0.095, 0.473] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = true, trainCount = 8)

# Run progress: 77.78% complete, ETA 00:19:17
# Fork: 1 of 2
# Warmup Iteration   1: 0.411 ms/op
# Warmup Iteration   2: 0.333 ms/op
Iteration   1: 0.332 ms/op
Iteration   2: 0.305 ms/op
Iteration   3: 0.367 ms/op

# Run progress: 78.47% complete, ETA 00:18:35
# Fork: 2 of 2
# Warmup Iteration   1: 0.620 ms/op
# Warmup Iteration   2: 0.396 ms/op
Iteration   1: 0.368 ms/op
Iteration   2: 0.353 ms/op
Iteration   3: 0.307 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.339 ±(99.9%) 0.080 ms/op [Average]
  (min, avg, max) = (0.305, 0.339, 0.368), stdev = 0.028
  CI (99.9%): [0.259, 0.419] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = false, trainCount = 1)

# Run progress: 79.17% complete, ETA 00:17:52
# Fork: 1 of 2
# Warmup Iteration   1: 6.415 ms/op
# Warmup Iteration   2: 3.722 ms/op
Iteration   1: 2.928 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     684.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995623074.000 #

Iteration   2: 3.104 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     645.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995695115.000 #

Iteration   3: 3.305 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     606.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995564687.000 #


# Run progress: 79.86% complete, ETA 00:17:10
# Fork: 2 of 2
# Warmup Iteration   1: 5.919 ms/op
# Warmup Iteration   2: 4.206 ms/op
Iteration   1: 3.219 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     622.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995209896.000 #

Iteration   2: 3.035 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     660.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997114356.000 #

Iteration   3: 2.896 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     692.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997804850.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  3.081 ±(99.9%) 0.451 ms/op [Average]
  (min, avg, max) = (2.896, 3.081, 3.305), stdev = 0.161
  CI (99.9%): [2.630, 3.532] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  3909.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (606.000, 651.500, 692.000), stdev = 33.916
  CI (99.9%): [3909.000, 3909.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11977011978.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1995209896.000, 1996168663.000, 1997804850.000), stdev = 1037051.530
  CI (99.9%): [11977011978.000, 11977011978.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = false, trainCount = 4)

# Run progress: 80.56% complete, ETA 00:16:29
# Fork: 1 of 2
# Warmup Iteration   1: 23.702 ms/op
# Warmup Iteration   2: 14.013 ms/op
Iteration   1: 11.699 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     171.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994079925.000 #

Iteration   2: 11.613 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     173.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2004352078.000 #

Iteration   3: 11.658 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     172.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2001627588.000 #


# Run progress: 81.25% complete, ETA 00:15:49
# Fork: 2 of 2
# Warmup Iteration   1: 18.275 ms/op
# Warmup Iteration   2: 12.618 ms/op
Iteration   1: 12.094 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     166.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2001697961.000 #

Iteration   2: 12.836 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     156.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997371182.000 #

Iteration   3: 11.988 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     167.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998383977.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  11.981 ±(99.9%) 1.293 ms/op [Average]
  (min, avg, max) = (11.613, 11.981, 12.836), stdev = 0.461
  CI (99.9%): [10.688, 13.274] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  1005.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (156.000, 167.500, 173.000), stdev = 6.285
  CI (99.9%): [1005.000, 1005.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11997512711.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1994079925.000, 1999585451.833, 2004352078.000), stdev = 3688118.721
  CI (99.9%): [11997512711.000, 11997512711.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = false, trainCount = 8)

# Run progress: 81.94% complete, ETA 00:15:08
# Fork: 1 of 2
# Warmup Iteration   1: 31.553 ms/op
# Warmup Iteration   2: 25.352 ms/op
Iteration   1: 23.589 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     85.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2000495606.000 #

Iteration   2: 23.974 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     84.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2009210559.000 #

Iteration   3: 23.238 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     87.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2018406557.000 #


# Run progress: 82.64% complete, ETA 00:14:29
# Fork: 2 of 2
# Warmup Iteration   1: 35.883 ms/op
# Warmup Iteration   2: 24.700 ms/op
Iteration   1: 24.434 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     82.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998840873.000 #

Iteration   2: 23.559 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     85.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997679172.000 #

Iteration   3: 24.627 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     82.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2014941397.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  23.904 ±(99.9%) 1.521 ms/op [Average]
  (min, avg, max) = (23.238, 23.904, 24.627), stdev = 0.542
  CI (99.9%): [22.383, 25.424] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  505.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (82.000, 84.167, 87.000), stdev = 1.941
  CI (99.9%): [505.000, 505.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  12039574164.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1997679172.000, 2006595694.000, 2018406557.000), stdev = 8863830.428
  CI (99.9%): [12039574164.000, 12039574164.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = true, trainCount = 1)

# Run progress: 83.33% complete, ETA 00:13:50
# Fork: 1 of 2
# Warmup Iteration   1: 0.056 ms/op
# Warmup Iteration   2: 0.043 ms/op
Iteration   1: 0.042 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47814.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1948417134.000 #

Iteration   2: 0.043 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     46364.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1947784973.000 #

Iteration   3: 0.041 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     48519.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1948372260.000 #


# Run progress: 84.03% complete, ETA 00:13:11
# Fork: 2 of 2
# Warmup Iteration   1: 0.059 ms/op
# Warmup Iteration   2: 0.044 ms/op
Iteration   1: 0.042 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47419.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1946530873.000 #

Iteration   2: 0.041 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     48858.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1949002304.000 #

Iteration   3: 0.042 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47927.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1942737930.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.042 ±(99.9%) 0.002 ms/op [Average]
  (min, avg, max) = (0.041, 0.042, 0.043), stdev = 0.001
  CI (99.9%): [0.040, 0.044] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  286901.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (46364.000, 47816.833, 48858.000), stdev = 878.431
  CI (99.9%): [286901.000, 286901.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11682845474.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1942737930.000, 1947140912.333, 1949002304.000), stdev = 2314430.959
  CI (99.9%): [11682845474.000, 11682845474.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = true, trainCount = 4)

# Run progress: 84.72% complete, ETA 00:12:32
# Fork: 1 of 2
# Warmup Iteration   1: 0.251 ms/op
# Warmup Iteration   2: 0.239 ms/op
Iteration   1: 0.242 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     8283.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1931281661.000 #

Iteration   2: 0.269 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7434.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1935883629.000 #

Iteration   3: 0.269 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7441.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1938765449.000 #


# Run progress: 85.42% complete, ETA 00:11:54
# Fork: 2 of 2
# Warmup Iteration   1: 0.308 ms/op
# Warmup Iteration   2: 0.222 ms/op
Iteration   1: 0.275 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7279.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1941528758.000 #

Iteration   2: 0.196 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10205.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1931617517.000 #

Iteration   3: 0.320 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6259.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1943992552.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.262 ±(99.9%) 0.115 ms/op [Average]
  (min, avg, max) = (0.196, 0.262, 0.320), stdev = 0.041
  CI (99.9%): [0.147, 0.376] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  46901.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (6259.000, 7816.833, 10205.000), stdev = 1336.007
  CI (99.9%): [46901.000, 46901.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11623069566.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1931281661.000, 1937178261.000, 1943992552.000), stdev = 5200930.477
  CI (99.9%): [11623069566.000, 11623069566.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = true, trainCount = 8)

# Run progress: 86.11% complete, ETA 00:11:17
# Fork: 1 of 2
# Warmup Iteration   1: 0.564 ms/op
# Warmup Iteration   2: 0.301 ms/op
Iteration   1: 0.324 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6180.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1909443953.000 #

Iteration   2: 0.357 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     5607.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1914891381.000 #

Iteration   3: 0.318 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6296.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1916129653.000 #


# Run progress: 86.81% complete, ETA 00:10:39
# Fork: 2 of 2
# Warmup Iteration   1: 0.574 ms/op
# Warmup Iteration   2: 0.343 ms/op
Iteration   1: 0.442 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     4529.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1920755592.000 #

Iteration   2: 0.330 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6069.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1911329389.000 #

Iteration   3: 0.372 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     5378.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1920988401.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.357 ±(99.9%) 0.130 ms/op [Average]
  (min, avg, max) = (0.318, 0.357, 0.442), stdev = 0.047
  CI (99.9%): [0.227, 0.487] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  34059.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (4529.000, 5676.500, 6296.000), stdev = 663.632
  CI (99.9%): [34059.000, 34059.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11493538369.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1909443953.000, 1915589728.167, 1920988401.000), stdev = 4744092.480
  CI (99.9%): [11493538369.000, 11493538369.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport

# Run progress: 87.50% complete, ETA 00:10:03
# Fork: 1 of 2
# Warmup Iteration   1: 33208.879 ms/op
# Warmup Iteration   2: 30866.478 ms/op
Iteration   1: 30301.635 ms/op
Iteration   2: 30387.460 ms/op
Iteration   3: 30501.100 ms/op

# Run progress: 88.19% complete, ETA 00:09:46
# Fork: 2 of 2
# Warmup Iteration   1: 33442.614 ms/op
# Warmup Iteration   2: 31512.075 ms/op
Iteration   1: 31888.494 ms/op
Iteration   2: 32004.808 ms/op
Iteration   3: 31708.392 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  31131.982 ±(99.9%) 2280.956 ms/op [Average]
  (min, avg, max) = (30301.635, 31131.982, 32004.808), stdev = 813.411
  CI (99.9%): [28851.026, 33412.937] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange

# Run progress: 88.89% complete, ETA 00:09:27
# Fork: 1 of 2
# Warmup Iteration   1: 5458.277 ms/op
# Warmup Iteration   2: 3329.371 ms/op
Iteration   1: 4905.640 ms/op
Iteration   2: 2832.246 ms/op
Iteration   3: 3508.514 ms/op

# Run progress: 89.58% complete, ETA 00:09:11
# Fork: 2 of 2
# Warmup Iteration   1: 5299.903 ms/op
# Warmup Iteration   2: 3158.089 ms/op
Iteration   1: 4631.006 ms/op
Iteration   2: 2697.736 ms/op
Iteration   3: 3257.878 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  3638.837 ±(99.9%) 2596.732 ms/op [Average]
  (min, avg, max) = (2697.736, 3638.837, 4905.640), stdev = 926.020
  CI (99.9%): [1042.105, 6235.569] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess

# Run progress: 90.28% complete, ETA 00:08:52
# Fork: 1 of 2
# Warmup Iteration   1: 3203.495 ms/op
# Warmup Iteration   2: 1459.919 ms/op
Iteration   1: 1178.285 ms/op
Iteration   2: 1179.024 ms/op
Iteration   3: 1186.258 ms/op

# Run progress: 90.97% complete, ETA 00:08:11
# Fork: 2 of 2
# Warmup Iteration   1: 2988.437 ms/op
# Warmup Iteration   2: 1421.057 ms/op
Iteration   1: 1283.120 ms/op
Iteration   2: 1255.344 ms/op
Iteration   3: 1172.448 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1209.080 ±(99.9%) 133.525 ms/op [Average]
  (min, avg, max) = (1172.448, 1209.080, 1283.120), stdev = 47.616
  CI (99.9%): [1075.555, 1342.605] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension
# Parameters: (model = Full Gradient Theory)

# Run progress: 91.67% complete, ETA 00:07:31
# Fork: 1 of 2
# Warmup Iteration   1: Dec 03, 2026 3:02:48 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 3:02:48 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.275 ms/op
# Warmup Iteration   2: 2.270 ms/op
Iteration   1: 2.169 ms/op
Iteration   2: 2.145 ms/op
Iteration   3: 2.238 ms/op

# Run progress: 92.36% complete, ETA 00:06:51
# Fork: 2 of 2
# Warmup Iteration   1: Dec 03, 2026 3:02:59 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 3:02:59 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.275 ms/op
# Warmup Iteration   2: 2.314 ms/op
Iteration   1: 2.139 ms/op
Iteration   2: 2.212 ms/op
Iteration   3: 2.220 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  2.187 ±(99.9%) 0.117 ms/op [Average]
  (min, avg, max) = (2.139, 2.187, 2.238), stdev = 0.042
  CI (99.9%): [2.071, 2.304] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension
# Parameters: (model = Simple Gradient Theory)

# Run progress: 93.06% complete, ETA 00:06:12
# Fork: 1 of 2
# Warmup Iteration   1: 13.177 ms/op
# Warmup Iteration   2: 11.335 ms/op
Iteration   1: 11.305 ms/op
Iteration   2: 10.874 ms/op
Iteration   3: 11.084 ms/op

# Run progress: 93.75% complete, ETA 00:05:33
# Fork: 2 of 2
# Warmup Iteration   1: 14.292 ms/op
# Warmup Iteration   2: 11.383 ms/op
Iteration   1: 11.055 ms/op
Iteration   2: 11.592 ms/op
Iteration   3: 11.321 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  11.205 ±(99.9%) 0.710 ms/op [Average]
  (min, avg, max) = (10.874, 11.205, 11.592), stdev = 0.253
  CI (99.9%): [10.495, 11.914] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension
# Parameters: (model = Parachor)

# Run progress: 94.44% complete, ETA 00:04:54
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op

# Run progress: 95.14% complete, ETA 00:04:16
# Fork: 2 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  ≈ 10⁻³ ms/op


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate

# Run progress: 95.83% complete, ETA 00:03:38
# Fork: 1 of 2
# Warmup Iteration   1: 44.614 ms/op
# Warmup Iteration   2: 36.756 ms/op
Iteration   1: 34.862 ms/op
Iteration   2: 35.964 ms/op
Iteration   3: 35.118 ms/op

# Run progress: 96.53% complete, ETA 00:03:01
# Fork: 2 of 2
# Warmup Iteration   1: 50.365 ms/op
# Warmup Iteration   2: 42.116 ms/op
Iteration   1: 40.208 ms/op
Iteration   2: 40.600 ms/op
Iteration   3: 39.756 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  37.751 ±(99.9%) 7.591 ms/op [Average]
  (min, avg, max) = (34.862, 37.751, 40.600), stdev = 2.707
  CI (99.9%): [30.160, 45.342] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid

# Run progress: 97.22% complete, ETA 00:02:24
# Fork: 1 of 2
# Warmup Iteration   1: 7.546 ms/op
# Warmup Iteration   2: 5.946 ms/op
Iteration   1: 5.752 ms/op
Iteration   2: 5.802 ms/op
Iteration   3: 5.851 ms/op

# Run progress: 97.92% complete, ETA 00:01:47
# Fork: 2 of 2
# Warmup Iteration   1: 7.705 ms/op
# Warmup Iteration   2: 5.817 ms/op
Iteration   1: 5.728 ms/op
Iteration   2: 5.691 ms/op
Iteration   3: 5.618 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  5.740 ±(99.9%) 0.230 ms/op [Average]
  (min, avg, max) = (5.618, 5.740, 5.851), stdev = 0.082
  CI (99.9%): [5.510, 5.971] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid

# Run progress: 98.61% complete, ETA 00:01:11
# Fork: 1 of 2
# Warmup Iteration   1: 15.410 ms/op
# Warmup Iteration   2: 14.088 ms/op
Iteration   1: 14.478 ms/op
Iteration   2: 13.929 ms/op
Iteration   3: 14.073 ms/op

# Run progress: 99.31% complete, ETA 00:00:35
# Fork: 2 of 2
# Warmup Iteration   1: 15.414 ms/op
# Warmup Iteration   2: 14.144 ms/op
Iteration   1: 13.892 ms/op
Iteration   2: 13.810 ms/op
Iteration   3: 13.810 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  13.999 ±(99.9%) 0.712 ms/op [Average]
  (min, avg, max) = (13.810, 13.999, 14.478), stdev = 0.254
  CI (99.9%): [13.287, 14.710] (assumes normal distribution)


# Run complete. Total time: 01:25:04

REMEMBER: The numbers below are just data. To gain reusable insights, you need to follow up on
why the numbers are the way they are. Use profilers (see -prof, -lprof), design factorial
experiments, perform baseline and negative tests that provide experimental control, make sure
the benchmarking environment is safe on JVM/OS/HW level, ask for reviews from the domain experts.
Do not assume the numbers tell you what you want them to tell.

NOTE: Current JVM experimentally supports Compiler Blackholes, and they are in use. Please exercise
extra caution when trusting the results, look into the generated code to check the benchmark still
works, and factor in a small probability of new VM bugs. Additionally, while comparisons between
different JVMs are already problematic, the performance difference caused by different Blackhole
modes can be very significant. Please make sure you use the consistent Blackhole mode for comparisons.

Benchmark                                                                                     (caseName)                 (model)  (nodes)  (optimized)             (solver)  (trainCount)  Mode  Cnt            Score      Error  Units
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           11.530 ±    0.643  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.678 ±    0.019  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            4.607 ±    0.177  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            4.741 ±    0.146  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.827 ±    0.325  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          254.370 ±   22.531  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          290.722 ±   29.739  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          296.951 ±    9.782  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          692.112 ±   69.267  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.067 ±    0.004  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            4.831 ±    0.480  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.354 ±    0.028  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.905 ±    0.049  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           12.739 ±    5.575  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          677.836 ±   29.343  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          356.193 ±   20.625  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          358.057 ±   44.200  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          306.388 ±   20.533  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          531.877 ±   56.106  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          359.440 ±   29.443  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          278.392 ±   38.337  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6         2180.324 ±  194.505  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          840.710 ±   96.365  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          866.389 ±  105.896  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          778.254 ±  122.442  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6         3151.261 ±  162.129  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          853.936 ±   74.731  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          738.034 ±   76.526  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6         1152.267 ±   67.967  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6         1378.548 ±  104.243  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6         1368.921 ±   58.888  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6         1680.025 ±   48.560  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          181.600 ±   30.439  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           61.821 ±    7.852  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6         1369.063 ±  107.664  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6        47421.611 ± 3136.108  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6        49208.017 ± 1759.781  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6        49305.622 ± 1430.003  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          454.548 ±   45.382  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6        44061.006 ± 1221.631  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6        91011.055 ± 3373.100  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          139.391 ±    5.276  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          177.571 ±   18.500  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          167.584 ±   13.546  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          138.953 ±   13.171  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          249.341 ±   36.809  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          170.087 ±   20.286  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          136.096 ±   13.620  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.574 ±    0.798  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           14.753 ±    0.949  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            3.119 ±    0.168  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           12.589 ±    0.706  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           24.775 ±    1.474  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.045 ±    0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.284 ±    0.189  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.339 ±    0.080  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            3.081 ±    0.451  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         3909.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11977011978.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           11.981 ±    1.293  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6         1005.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  11997512711.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           23.904 ±    1.521  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          505.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12039574164.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.042 ±    0.002  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       286901.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11682845474.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.262 ±    0.115  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6        46901.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11623069566.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.357 ±    0.130  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        34059.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11493538369.000                 #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6        31131.982 ± 2280.956  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         3638.837 ± 2596.732  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1209.080 ±  133.525  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            2.187 ±    0.117  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           11.205 ±    0.710  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻³             ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           37.751 ±    7.591  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            5.740 ±    0.230  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           13.999 ±    0.712  ms/op

Benchmark result is saved to /home/runner/work/_temp/baseline-regular-benchmarks.json
# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient

# Run progress: 0.00% complete, ETA 00:00:00
# Fork: 1 of 1
# Warmup Iteration   1: 32404.019 ms/op
Iteration   1: 29692.202 ms/op
Iteration   2: 28996.599 ms/op
Iteration   3: 29350.263 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  29346.355 ±(99.9%) 6345.489 ms/op [Average]
  (min, avg, max) = (28996.599, 29346.355, 29692.202), stdev = 347.818
  CI (99.9%): [23000.866, 35691.844] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset

# Run progress: 14.29% complete, ETA 00:12:04
# Fork: 1 of 1
# Warmup Iteration   1: 110923.502 ms/op
Iteration   1: 109928.779 ms/op
Iteration   2: 105915.477 ms/op
Iteration   3: 108967.196 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  108270.484 ±(99.9%) 38227.910 ms/op [Average]
  (min, avg, max) = (105915.477, 108270.484, 109928.779), stdev = 2095.401
  CI (99.9%): [70042.573, 146498.394] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep
# Parameters: (eos = SRK)

# Run progress: 28.57% complete, ETA 00:23:12
# Fork: 1 of 1
# Warmup Iteration   1: 12455.839 ms/op
Iteration   1: 9970.490 ms/op
Iteration   2: 9918.000 ms/op
Iteration   3: 9819.062 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  9902.517 ±(99.9%) 1402.792 ms/op [Average]
  (min, avg, max) = (9819.062, 9902.517, 9970.490), stdev = 76.892
  CI (99.9%): [8499.725, 11305.310] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep
# Parameters: (eos = PR)

# Run progress: 42.86% complete, ETA 00:13:20
# Fork: 1 of 1
# Warmup Iteration   1: 13145.964 ms/op
Iteration   1: 10430.787 ms/op
Iteration   2: 10457.192 ms/op
Iteration   3: 10558.257 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  10482.078 ±(99.9%) 1227.453 ms/op [Average]
  (min, avg, max) = (10430.787, 10482.078, 10558.257), stdev = 67.281
  CI (99.9%): [9254.626, 11709.531] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable

# Run progress: 57.14% complete, ETA 00:08:04
# Fork: 1 of 1
# Warmup Iteration   1: 14076.982 ms/op
Iteration   1: 11872.129 ms/op
Iteration   2: 11352.556 ms/op
Iteration   3: 11184.438 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  11469.708 ±(99.9%) 6540.392 ms/op [Average]
  (min, avg, max) = (11184.438, 11469.708, 11872.129), stdev = 358.501
  CI (99.9%): [4929.316, 18010.099] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid

# Run progress: 71.43% complete, ETA 00:04:37
# Fork: 1 of 1
# Warmup Iteration   1: 19321.708 ms/op
Iteration   1: 16020.834 ms/op
Iteration   2: 15984.011 ms/op
Iteration   3: 16035.761 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  16013.535 ±(99.9%) 485.934 ms/op [Average]
  (min, avg, max) = (15984.011, 16013.535, 16035.761), stdev = 26.636
  CI (99.9%): [15527.601, 16499.470] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp

# Run progress: 85.71% complete, ETA 00:02:07
# Fork: 1 of 1
# Warmup Iteration   1: 43871.492 ms/op
Iteration   1: 41669.640 ms/op
Iteration   2: 41201.207 ms/op
Iteration   3: 41608.583 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  41493.143 ±(99.9%) 4645.961 ms/op [Average]
  (min, avg, max) = (41201.207, 41493.143, 41669.640), stdev = 254.661
  CI (99.9%): [36847.182, 46139.104] (assumes normal distribution)


# Run complete. Total time: 00:15:30

REMEMBER: The numbers below are just data. To gain reusable insights, you need to follow up on
why the numbers are the way they are. Use profilers (see -prof, -lprof), design factorial
experiments, perform baseline and negative tests that provide experimental control, make sure
the benchmarking environment is safe on JVM/OS/HW level, ask for reviews from the domain experts.
Do not assume the numbers tell you what you want them to tell.

NOTE: Current JVM experimentally supports Compiler Blackholes, and they are in use. Please exercise
extra caution when trusting the results, look into the generated code to check the benchmark still
works, and factor in a small probability of new VM bugs. Additionally, while comparisons between
different JVMs are already problematic, the performance difference caused by different Blackhole
modes can be very significant. Please make sure you use the consistent Blackhole mode for comparisons.

Benchmark                                               (eos)  Mode  Cnt       Score       Error  Units
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   29346.355 ±  6345.489  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  108270.484 ± 38227.910  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3    9902.517 ±  1402.792  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   10482.078 ±  1227.453  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   11469.708 ±  6540.392  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   16013.535 ±   485.934  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   41493.143 ±  4645.961  ms/op

Benchmark result is saved to /home/runner/work/_temp/baseline-long-running-benchmarks.json

```


## current-build-exit-code.txt

```text
0

```


## current-build.log

```text
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------< com.equinor.neqsim:neqsim-benchmark >-----------------
[INFO] Building JMH benchmark sample: Java 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- dependency:3.8.1:build-classpath (default-cli) @ neqsim-benchmark ---
[INFO] Wrote classpath file '/home/runner/work/_temp/current-classpath.txt'.
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  1.746 s
[INFO] Finished at: 2026-12-03T15:20:35Z
[INFO] ------------------------------------------------------------------------
NeqSim JAR version: 3.30.0 (neqsim-3.30.0.jar); requested: 3.30.0
$ mvn clean package -DskipTests -Dneqsim.version=3.30.0
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------< com.equinor.neqsim:neqsim-benchmark >-----------------
[INFO] Building JMH benchmark sample: Java 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- clean:2.5:clean (default-clean) @ neqsim-benchmark ---
[INFO] Deleting /home/runner/work/_temp/benchmark-project/target
[INFO] 
[INFO] --- resources:3.4.0:resources (default-resources) @ neqsim-benchmark ---
[INFO] Copying 1 resource from src/main/resources to target/classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ neqsim-benchmark ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 21 source files with javac [debug release 17] to target/classes
[INFO] /home/runner/work/_temp/benchmark-project/src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java: Some input files use or override a deprecated API.
[INFO] /home/runner/work/_temp/benchmark-project/src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java: Recompile with -Xlint:deprecation for details.
[INFO] 
[INFO] --- resources:3.4.0:testResources (default-testResources) @ neqsim-benchmark ---
[INFO] skip non existing resourceDirectory /home/runner/work/_temp/benchmark-project/src/test/resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ neqsim-benchmark ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 8 source files with javac [debug release 17] to target/test-classes
[INFO] 
[INFO] --- surefire:3.5.2:test (default-test) @ neqsim-benchmark ---
[INFO] Tests are skipped.
[INFO] 
[INFO] --- jar:2.4:jar (default-jar) @ neqsim-benchmark ---
[INFO] Building jar: /home/runner/work/_temp/benchmark-project/target/neqsim-benchmark-1.0-SNAPSHOT.jar
[INFO] 
[INFO] --- shade:3.2.1:shade (default) @ neqsim-benchmark ---
[INFO] Including com.equinor.neqsim:neqsim:jar:3.30.0 in the shaded jar.
[INFO] Including org.openjdk.jmh:jmh-core:jar:1.37 in the shaded jar.
[INFO] Including net.sf.jopt-simple:jopt-simple:jar:5.0.4 in the shaded jar.
[INFO] Including org.apache.commons:commons-math3:jar:3.6.1 in the shaded jar.
[WARNING] neqsim-3.30.0.jar, commons-math3-3.6.1.jar define 1301 overlapping classes: 
[WARNING]   - org.apache.commons.math3.optim.linear.LinearOptimizer
[WARNING]   - org.apache.commons.math3.ode.nonstiff.ClassicalRungeKuttaFieldStepInterpolator
[WARNING]   - org.apache.commons.math3.linear.LUDecomposition$Solver
[WARNING]   - org.apache.commons.math3.analysis.function.Gaussian$Parametric
[WARNING]   - org.apache.commons.math3.stat.descriptive.WeightedEvaluation
[WARNING]   - org.apache.commons.math3.analysis.FunctionUtils$3
[WARNING]   - org.apache.commons.math3.stat.descriptive.AbstractStorelessUnivariateStatistic
[WARNING]   - org.apache.commons.math3.ml.clustering.FuzzyKMeansClusterer
[WARNING]   - org.apache.commons.math3.analysis.FunctionUtils$3$1
[WARNING]   - org.apache.commons.math3.ode.nonstiff.MidpointStepInterpolator
[WARNING]   - 1291 more...
[WARNING] maven-shade-plugin has detected that some class files are
[WARNING] present in two or more JARs. When this happens, only one
[WARNING] single version of the class is copied to the uber jar.
[WARNING] Usually this is not harmful and you can skip these warnings,
[WARNING] otherwise try to manually exclude artifacts based on
[WARNING] mvn dependency:tree -Ddetail=true and the above output.
[WARNING] See http://maven.apache.org/plugins/maven-shade-plugin/
[INFO] Replacing /home/runner/work/_temp/benchmark-project/target/benchmarks.jar with /home/runner/work/_temp/benchmark-project/target/neqsim-benchmark-1.0-SNAPSHOT-shaded.jar
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  8.070 s
[INFO] Finished at: 2026-12-03T15:20:44Z
[INFO] ------------------------------------------------------------------------

```


## current-benchmarks.txt

```text
Benchmarks: 
com.equinor.neqsim.benchmark.flash.TPflash.testFlash
com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR
com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess
com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess
com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid
com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas
com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr
com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk
com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties
com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState
com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState
com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient
com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset
com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep
com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable
com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid
com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp
com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation
com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine
com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential
com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel
com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial
com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport
com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange
com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension
com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate
com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid
com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid

```


## current-benchmarks.log

```text
# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid

# Run progress: 0.00% complete, ETA 00:24:00
# Fork: 1 of 2
# Warmup Iteration   1: 14.935 ms/op
# Warmup Iteration   2: 11.664 ms/op
Iteration   1: 11.643 ms/op
Iteration   2: 11.771 ms/op
Iteration   3: 11.962 ms/op

# Run progress: 0.69% complete, ETA 00:27:27
# Fork: 2 of 2
# Warmup Iteration   1: 14.645 ms/op
# Warmup Iteration   2: 11.647 ms/op
Iteration   1: 11.288 ms/op
Iteration   2: 11.323 ms/op
Iteration   3: 11.105 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  11.515 ±(99.9%) 0.920 ms/op [Average]
  (min, avg, max) = (11.105, 11.515, 11.962), stdev = 0.328
  CI (99.9%): [10.595, 12.436] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas

# Run progress: 1.39% complete, ETA 00:27:17
# Fork: 1 of 2
# Warmup Iteration   1: 0.861 ms/op
# Warmup Iteration   2: 0.719 ms/op
Iteration   1: 0.681 ms/op
Iteration   2: 0.692 ms/op
Iteration   3: 0.687 ms/op

# Run progress: 2.08% complete, ETA 00:27:06
# Fork: 2 of 2
# Warmup Iteration   1: 1.014 ms/op
# Warmup Iteration   2: 0.709 ms/op
Iteration   1: 0.718 ms/op
Iteration   2: 0.696 ms/op
Iteration   3: 0.699 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  0.696 ±(99.9%) 0.036 ms/op [Average]
  (min, avg, max) = (0.681, 0.696, 0.718), stdev = 0.013
  CI (99.9%): [0.659, 0.732] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr

# Run progress: 2.78% complete, ETA 00:26:53
# Fork: 1 of 2
# Warmup Iteration   1: 6.979 ms/op
# Warmup Iteration   2: 4.753 ms/op
Iteration   1: 4.758 ms/op
Iteration   2: 4.664 ms/op
Iteration   3: 4.796 ms/op

# Run progress: 3.47% complete, ETA 00:26:42
# Fork: 2 of 2
# Warmup Iteration   1: 6.909 ms/op
# Warmup Iteration   2: 4.847 ms/op
Iteration   1: 4.677 ms/op
Iteration   2: 5.191 ms/op
Iteration   3: 4.928 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  4.836 ±(99.9%) 0.557 ms/op [Average]
  (min, avg, max) = (4.664, 4.836, 5.191), stdev = 0.198
  CI (99.9%): [4.279, 5.392] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk

# Run progress: 4.17% complete, ETA 00:26:30
# Fork: 1 of 2
# Warmup Iteration   1: 8.007 ms/op
# Warmup Iteration   2: 5.015 ms/op
Iteration   1: 4.964 ms/op
Iteration   2: 5.116 ms/op
Iteration   3: 5.031 ms/op

# Run progress: 4.86% complete, ETA 00:26:17
# Fork: 2 of 2
# Warmup Iteration   1: 7.727 ms/op
# Warmup Iteration   2: 5.109 ms/op
Iteration   1: 5.049 ms/op
Iteration   2: 4.826 ms/op
Iteration   3: 4.782 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  4.962 ±(99.9%) 0.370 ms/op [Average]
  (min, avg, max) = (4.782, 4.962, 5.116), stdev = 0.132
  CI (99.9%): [4.591, 5.332] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties

# Run progress: 5.56% complete, ETA 00:26:05
# Fork: 1 of 2
# Warmup Iteration   1: 12.846 ms/op
# Warmup Iteration   2: 8.214 ms/op
Iteration   1: 8.191 ms/op
Iteration   2: 7.978 ms/op
Iteration   3: 7.910 ms/op

# Run progress: 6.25% complete, ETA 00:25:54
# Fork: 2 of 2
# Warmup Iteration   1: 12.528 ms/op
# Warmup Iteration   2: 8.424 ms/op
Iteration   1: 8.004 ms/op
Iteration   2: 7.906 ms/op
Iteration   3: 7.853 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  7.974 ±(99.9%) 0.335 ms/op [Average]
  (min, avg, max) = (7.853, 7.974, 8.191), stdev = 0.119
  CI (99.9%): [7.639, 8.308] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.TPflash.testFlash

# Run progress: 6.94% complete, ETA 00:25:41
# Fork: 1 of 2
# Warmup Iteration   1: 777.523 ms/op
# Warmup Iteration   2: 290.565 ms/op
Iteration   1: 271.566 ms/op
Iteration   2: 272.144 ms/op
Iteration   3: 253.920 ms/op

# Run progress: 7.64% complete, ETA 00:25:24
# Fork: 2 of 2
# Warmup Iteration   1: 1005.267 ms/op
# Warmup Iteration   2: 310.091 ms/op
Iteration   1: 264.382 ms/op
Iteration   2: 258.340 ms/op
Iteration   3: 247.753 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  261.351 ±(99.9%) 27.452 ms/op [Average]
  (min, avg, max) = (247.753, 261.351, 272.144), stdev = 9.790
  CI (99.9%): [233.898, 288.803] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR

# Run progress: 8.33% complete, ETA 00:25:06
# Fork: 1 of 2
# Warmup Iteration   1: 1188.200 ms/op
# Warmup Iteration   2: 605.390 ms/op
Iteration   1: 522.510 ms/op
Iteration   2: 525.950 ms/op
Iteration   3: 502.587 ms/op

# Run progress: 9.03% complete, ETA 00:24:53
# Fork: 2 of 2
# Warmup Iteration   1: 1241.603 ms/op
# Warmup Iteration   2: 587.568 ms/op
Iteration   1: 554.494 ms/op
Iteration   2: 556.378 ms/op
Iteration   3: 517.866 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  529.964 ±(99.9%) 59.710 ms/op [Average]
  (min, avg, max) = (502.587, 529.964, 556.378), stdev = 21.293
  CI (99.9%): [470.255, 589.674] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState

# Run progress: 9.72% complete, ETA 00:24:43
# Fork: 1 of 2
# Warmup Iteration   1: 576.924 ms/op
# Warmup Iteration   2: 319.586 ms/op
Iteration   1: 298.341 ms/op
Iteration   2: 303.332 ms/op
Iteration   3: 312.465 ms/op

# Run progress: 10.42% complete, ETA 00:24:30
# Fork: 2 of 2
# Warmup Iteration   1: 565.774 ms/op
# Warmup Iteration   2: 304.835 ms/op
Iteration   1: 296.217 ms/op
Iteration   2: 294.686 ms/op
Iteration   3: 290.319 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  299.227 ±(99.9%) 21.790 ms/op [Average]
  (min, avg, max) = (290.319, 299.227, 312.465), stdev = 7.771
  CI (99.9%): [277.437, 321.017] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState

# Run progress: 11.11% complete, ETA 00:24:14
# Fork: 1 of 2
# Warmup Iteration   1: 1171.330 ms/op
# Warmup Iteration   2: 707.413 ms/op
Iteration   1: 667.370 ms/op
Iteration   2: 697.178 ms/op
Iteration   3: 673.283 ms/op

# Run progress: 11.81% complete, ETA 00:23:58
# Fork: 2 of 2
# Warmup Iteration   1: 1232.556 ms/op
# Warmup Iteration   2: 692.390 ms/op
Iteration   1: 679.427 ms/op
Iteration   2: 739.886 ms/op
Iteration   3: 706.784 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  693.988 ±(99.9%) 75.555 ms/op [Average]
  (min, avg, max) = (667.370, 693.988, 739.886), stdev = 26.943
  CI (99.9%): [618.433, 769.543] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation
# Parameters: (nodes = 20)

# Run progress: 12.50% complete, ETA 00:23:50
# Fork: 1 of 2
# Warmup Iteration   1: 0.092 ms/op
# Warmup Iteration   2: 0.065 ms/op
Iteration   1: 0.062 ms/op
Iteration   2: 0.067 ms/op
Iteration   3: 0.064 ms/op

# Run progress: 13.19% complete, ETA 00:23:32
# Fork: 2 of 2
# Warmup Iteration   1: 0.092 ms/op
# Warmup Iteration   2: 0.071 ms/op
Iteration   1: 0.068 ms/op
Iteration   2: 0.068 ms/op
Iteration   3: 0.064 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.066 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.062, 0.066, 0.068), stdev = 0.002
  CI (99.9%): [0.059, 0.072] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation
# Parameters: (nodes = 100)

# Run progress: 13.89% complete, ETA 00:23:14
# Fork: 1 of 2
# Warmup Iteration   1: 6.148 ms/op
# Warmup Iteration   2: 4.528 ms/op
Iteration   1: 4.525 ms/op
Iteration   2: 4.589 ms/op
Iteration   3: 4.814 ms/op

# Run progress: 14.58% complete, ETA 00:22:57
# Fork: 2 of 2
# Warmup Iteration   1: 6.178 ms/op
# Warmup Iteration   2: 4.733 ms/op
Iteration   1: 4.779 ms/op
Iteration   2: 4.923 ms/op
Iteration   3: 4.798 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  4.738 ±(99.9%) 0.421 ms/op [Average]
  (min, avg, max) = (4.525, 4.738, 4.923), stdev = 0.150
  CI (99.9%): [4.317, 5.159] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine

# Run progress: 15.28% complete, ETA 00:22:41
# Fork: 1 of 2
# Warmup Iteration   1: 0.506 ms/op
# Warmup Iteration   2: 0.370 ms/op
Iteration   1: 0.372 ms/op
Iteration   2: 0.356 ms/op
Iteration   3: 0.361 ms/op

# Run progress: 15.97% complete, ETA 00:22:25
# Fork: 2 of 2
# Warmup Iteration   1: 0.529 ms/op
# Warmup Iteration   2: 0.364 ms/op
Iteration   1: 0.361 ms/op
Iteration   2: 0.363 ms/op
Iteration   3: 0.368 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.363 ±(99.9%) 0.016 ms/op [Average]
  (min, avg, max) = (0.356, 0.363, 0.372), stdev = 0.006
  CI (99.9%): [0.347, 0.380] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential

# Run progress: 16.67% complete, ETA 00:22:10
# Fork: 1 of 2
# Warmup Iteration   1: 1.315 ms/op
# Warmup Iteration   2: 0.975 ms/op
Iteration   1: 0.940 ms/op
Iteration   2: 0.971 ms/op
Iteration   3: 0.965 ms/op

# Run progress: 17.36% complete, ETA 00:21:55
# Fork: 2 of 2
# Warmup Iteration   1: 1.240 ms/op
# Warmup Iteration   2: 0.960 ms/op
Iteration   1: 0.943 ms/op
Iteration   2: 0.963 ms/op
Iteration   3: 0.937 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  0.953 ±(99.9%) 0.041 ms/op [Average]
  (min, avg, max) = (0.937, 0.953, 0.971), stdev = 0.015
  CI (99.9%): [0.912, 0.994] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess

# Run progress: 18.06% complete, ETA 00:21:40
# Fork: 1 of 2
# Warmup Iteration   1: 74.274 ms/op
# Warmup Iteration   2: 26.090 ms/op
Iteration   1: 12.811 ms/op
Iteration   2: 12.227 ms/op
Iteration   3: 12.485 ms/op

# Run progress: 18.75% complete, ETA 00:21:26
# Fork: 2 of 2
# Warmup Iteration   1: 72.142 ms/op
# Warmup Iteration   2: 23.673 ms/op
Iteration   1: 15.212 ms/op
Iteration   2: 12.583 ms/op
Iteration   3: 12.693 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  13.002 ±(99.9%) 3.087 ms/op [Average]
  (min, avg, max) = (12.227, 13.002, 15.212), stdev = 1.101
  CI (99.9%): [9.915, 16.089] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = DIRECT_SUBSTITUTION)

# Run progress: 19.44% complete, ETA 00:21:12
# Fork: 1 of 2
# Warmup Iteration   1: 717.032 ms/op
# Warmup Iteration   2: 204.514 ms/op
Iteration   1: 171.771 ms/op
Iteration   2: 153.622 ms/op
Iteration   3: 148.812 ms/op

# Run progress: 20.14% complete, ETA 00:21:00
# Fork: 2 of 2
# Warmup Iteration   1: 737.367 ms/op
# Warmup Iteration   2: 192.910 ms/op
Iteration   1: 157.702 ms/op
Iteration   2: 153.101 ms/op
Iteration   3: 145.599 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  155.101 ±(99.9%) 25.721 ms/op [Average]
  (min, avg, max) = (145.599, 155.101, 171.771), stdev = 9.173
  CI (99.9%): [129.380, 180.823] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = INSIDE_OUT)

# Run progress: 20.83% complete, ETA 00:20:49
# Fork: 1 of 2
# Warmup Iteration   1: 1086.326 ms/op
# Warmup Iteration   2: 320.309 ms/op
Iteration   1: 286.139 ms/op
Iteration   2: 269.277 ms/op
Iteration   3: 260.087 ms/op

# Run progress: 21.53% complete, ETA 00:20:38
# Fork: 2 of 2
# Warmup Iteration   1: 1181.703 ms/op
# Warmup Iteration   2: 347.795 ms/op
Iteration   1: 263.247 ms/op
Iteration   2: 266.708 ms/op
Iteration   3: 263.105 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  268.094 ±(99.9%) 26.348 ms/op [Average]
  (min, avg, max) = (260.087, 268.094, 286.139), stdev = 9.396
  CI (99.9%): [241.746, 294.442] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = MATRIX_INSIDE_OUT)

# Run progress: 22.22% complete, ETA 00:20:27
# Fork: 1 of 2
# Warmup Iteration   1: 1028.495 ms/op
# Warmup Iteration   2: 312.394 ms/op
Iteration   1: 267.294 ms/op
Iteration   2: 266.517 ms/op
Iteration   3: 245.268 ms/op

# Run progress: 22.92% complete, ETA 00:20:16
# Fork: 2 of 2
# Warmup Iteration   1: 1055.561 ms/op
# Warmup Iteration   2: 311.349 ms/op
Iteration   1: 276.865 ms/op
Iteration   2: 279.047 ms/op
Iteration   3: 252.451 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  264.574 ±(99.9%) 37.442 ms/op [Average]
  (min, avg, max) = (245.268, 264.574, 279.047), stdev = 13.352
  CI (99.9%): [227.132, 302.016] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = NEWTON)

# Run progress: 23.61% complete, ETA 00:20:06
# Fork: 1 of 2
# Warmup Iteration   1: 1038.063 ms/op
# Warmup Iteration   2: 301.412 ms/op
Iteration   1: 234.138 ms/op
Iteration   2: 216.650 ms/op
Iteration   3: 218.507 ms/op

# Run progress: 24.31% complete, ETA 00:19:55
# Fork: 2 of 2
# Warmup Iteration   1: 1081.981 ms/op
# Warmup Iteration   2: 273.134 ms/op
Iteration   1: 225.969 ms/op
Iteration   2: 223.080 ms/op
Iteration   3: 218.082 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  222.738 ±(99.9%) 18.481 ms/op [Average]
  (min, avg, max) = (216.650, 222.738, 234.138), stdev = 6.590
  CI (99.9%): [204.257, 241.219] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = NAPHTALI_SANDHOLM)

# Run progress: 25.00% complete, ETA 00:19:43
# Fork: 1 of 2
# Warmup Iteration   1: 2135.215 ms/op
# Warmup Iteration   2: 459.050 ms/op
Iteration   1: 408.082 ms/op
Iteration   2: 379.751 ms/op
Iteration   3: 358.265 ms/op

# Run progress: 25.69% complete, ETA 00:19:33
# Fork: 2 of 2
# Warmup Iteration   1: 2048.090 ms/op
# Warmup Iteration   2: 554.561 ms/op
Iteration   1: 418.142 ms/op
Iteration   2: 406.372 ms/op
Iteration   3: 343.338 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  385.658 ±(99.9%) 84.716 ms/op [Average]
  (min, avg, max) = (343.338, 385.658, 418.142), stdev = 30.211
  CI (99.9%): [300.942, 470.374] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = MESH_RESIDUAL)

# Run progress: 26.39% complete, ETA 00:19:21
# Fork: 1 of 2
# Warmup Iteration   1: 1045.996 ms/op
# Warmup Iteration   2: 306.369 ms/op
Iteration   1: 287.931 ms/op
Iteration   2: 274.769 ms/op
Iteration   3: 263.951 ms/op

# Run progress: 27.08% complete, ETA 00:19:10
# Fork: 2 of 2
# Warmup Iteration   1: 1056.271 ms/op
# Warmup Iteration   2: 350.014 ms/op
Iteration   1: 293.269 ms/op
Iteration   2: 266.810 ms/op
Iteration   3: 263.211 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  274.990 ±(99.9%) 36.112 ms/op [Average]
  (min, avg, max) = (263.211, 274.990, 293.269), stdev = 12.878
  CI (99.9%): [238.878, 311.102] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer
# Parameters: (solver = AUTO)

# Run progress: 27.78% complete, ETA 00:18:58
# Fork: 1 of 2
# Warmup Iteration   1: 1087.577 ms/op
# Warmup Iteration   2: 265.056 ms/op
Iteration   1: 205.187 ms/op
Iteration   2: 216.654 ms/op
Iteration   3: 203.454 ms/op

# Run progress: 28.47% complete, ETA 00:18:47
# Fork: 2 of 2
# Warmup Iteration   1: 1055.791 ms/op
# Warmup Iteration   2: 270.093 ms/op
Iteration   1: 213.376 ms/op
Iteration   2: 211.559 ms/op
Iteration   3: 207.125 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  209.559 ±(99.9%) 14.366 ms/op [Average]
  (min, avg, max) = (203.454, 209.559, 216.654), stdev = 5.123
  CI (99.9%): [195.193, 223.925] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = DIRECT_SUBSTITUTION)

# Run progress: 29.17% complete, ETA 00:18:36
# Fork: 1 of 2
# Warmup Iteration   1: 2142.337 ms/op
# Warmup Iteration   2: 680.700 ms/op
Iteration   1: 564.502 ms/op
Iteration   2: 512.899 ms/op
Iteration   3: 506.774 ms/op

# Run progress: 29.86% complete, ETA 00:18:25
# Fork: 2 of 2
# Warmup Iteration   1: 2145.910 ms/op
# Warmup Iteration   2: 709.804 ms/op
Iteration   1: 554.852 ms/op
Iteration   2: 524.622 ms/op
Iteration   3: 497.829 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  526.913 ±(99.9%) 75.730 ms/op [Average]
  (min, avg, max) = (497.829, 526.913, 564.502), stdev = 27.006
  CI (99.9%): [451.183, 602.643] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = INSIDE_OUT)

# Run progress: 30.56% complete, ETA 00:18:15
# Fork: 1 of 2
# Warmup Iteration   1: 2441.821 ms/op
# Warmup Iteration   2: 800.076 ms/op
Iteration   1: 724.534 ms/op
Iteration   2: 677.550 ms/op
Iteration   3: 652.599 ms/op

# Run progress: 31.25% complete, ETA 00:18:06
# Fork: 2 of 2
# Warmup Iteration   1: 2274.636 ms/op
# Warmup Iteration   2: 776.355 ms/op
Iteration   1: 706.581 ms/op
Iteration   2: 641.180 ms/op
Iteration   3: 637.655 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  673.350 ±(99.9%) 100.961 ms/op [Average]
  (min, avg, max) = (637.655, 673.350, 724.534), stdev = 36.004
  CI (99.9%): [572.389, 774.311] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = MATRIX_INSIDE_OUT)

# Run progress: 31.94% complete, ETA 00:17:57
# Fork: 1 of 2
# Warmup Iteration   1: 2094.029 ms/op
# Warmup Iteration   2: 762.230 ms/op
Iteration   1: 694.784 ms/op
Iteration   2: 628.532 ms/op
Iteration   3: 620.098 ms/op

# Run progress: 32.64% complete, ETA 00:17:48
# Fork: 2 of 2
# Warmup Iteration   1: 2287.269 ms/op
# Warmup Iteration   2: 803.754 ms/op
Iteration   1: 709.633 ms/op
Iteration   2: 675.602 ms/op
Iteration   3: 669.363 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  666.335 ±(99.9%) 99.902 ms/op [Average]
  (min, avg, max) = (620.098, 666.335, 709.633), stdev = 35.626
  CI (99.9%): [566.433, 766.238] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = NEWTON)

# Run progress: 33.33% complete, ETA 00:17:37
# Fork: 1 of 2
# Warmup Iteration   1: 2113.984 ms/op
# Warmup Iteration   2: 723.488 ms/op
Iteration   1: 608.328 ms/op
Iteration   2: 600.060 ms/op
Iteration   3: 614.614 ms/op

# Run progress: 34.03% complete, ETA 00:17:27
# Fork: 2 of 2
# Warmup Iteration   1: 2215.514 ms/op
# Warmup Iteration   2: 743.108 ms/op
Iteration   1: 616.108 ms/op
Iteration   2: 577.477 ms/op
Iteration   3: 581.102 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  599.615 ±(99.9%) 47.022 ms/op [Average]
  (min, avg, max) = (577.477, 599.615, 616.108), stdev = 16.768
  CI (99.9%): [552.593, 646.637] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = NAPHTALI_SANDHOLM)

# Run progress: 34.72% complete, ETA 00:17:18
# Fork: 1 of 2
# Warmup Iteration   1: 2740.652 ms/op
# Warmup Iteration   2: 924.670 ms/op
Iteration   1: 779.367 ms/op
Iteration   2: 697.374 ms/op
Iteration   3: 646.709 ms/op

# Run progress: 35.42% complete, ETA 00:17:10
# Fork: 2 of 2
# Warmup Iteration   1: 2483.944 ms/op
# Warmup Iteration   2: 831.321 ms/op
Iteration   1: 838.878 ms/op
Iteration   2: 786.304 ms/op
Iteration   3: 718.967 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  744.600 ±(99.9%) 195.515 ms/op [Average]
  (min, avg, max) = (646.709, 744.600, 838.878), stdev = 69.723
  CI (99.9%): [549.084, 940.115] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = MESH_RESIDUAL)

# Run progress: 36.11% complete, ETA 00:17:01
# Fork: 1 of 2
# Warmup Iteration   1: 2260.064 ms/op
# Warmup Iteration   2: 789.755 ms/op
Iteration   1: 707.143 ms/op
Iteration   2: 670.889 ms/op
Iteration   3: 631.872 ms/op

# Run progress: 36.81% complete, ETA 00:16:51
# Fork: 2 of 2
# Warmup Iteration   1: 2362.571 ms/op
# Warmup Iteration   2: 767.952 ms/op
Iteration   1: 726.215 ms/op
Iteration   2: 649.014 ms/op
Iteration   3: 645.005 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  671.690 ±(99.9%) 105.240 ms/op [Average]
  (min, avg, max) = (631.872, 671.690, 726.215), stdev = 37.529
  CI (99.9%): [566.450, 776.929] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = deethanizer_10, solver = AUTO)

# Run progress: 37.50% complete, ETA 00:16:42
# Fork: 1 of 2
# Warmup Iteration   1: 2260.052 ms/op
# Warmup Iteration   2: 763.980 ms/op
Iteration   1: 628.738 ms/op
Iteration   2: 563.507 ms/op
Iteration   3: 571.414 ms/op

# Run progress: 38.19% complete, ETA 00:16:32
# Fork: 2 of 2
# Warmup Iteration   1: 2147.271 ms/op
# Warmup Iteration   2: 757.225 ms/op
Iteration   1: 590.337 ms/op
Iteration   2: 568.450 ms/op
Iteration   3: 563.003 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  580.908 ±(99.9%) 71.442 ms/op [Average]
  (min, avg, max) = (563.003, 580.908, 628.738), stdev = 25.477
  CI (99.9%): [509.466, 652.350] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = DIRECT_SUBSTITUTION)

# Run progress: 38.89% complete, ETA 00:16:21
# Fork: 1 of 2
# Warmup Iteration   1: 257.394 ms/op
# Warmup Iteration   2: 75.589 ms/op
Iteration   1: 57.909 ms/op
Iteration   2: 54.960 ms/op
Iteration   3: 53.195 ms/op

# Run progress: 39.58% complete, ETA 00:16:09
# Fork: 2 of 2
# Warmup Iteration   1: 336.451 ms/op
# Warmup Iteration   2: 77.873 ms/op
Iteration   1: 60.581 ms/op
Iteration   2: 58.100 ms/op
Iteration   3: 59.469 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  57.369 ±(99.9%) 7.809 ms/op [Average]
  (min, avg, max) = (53.195, 57.369, 60.581), stdev = 2.785
  CI (99.9%): [49.560, 65.178] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = INSIDE_OUT)

# Run progress: 40.28% complete, ETA 00:15:57
# Fork: 1 of 2
# Warmup Iteration   1: 751.774 ms/op
# Warmup Iteration   2: 229.731 ms/op
Iteration   1: 209.506 ms/op
Iteration   2: 192.241 ms/op
Iteration   3: 193.786 ms/op

# Run progress: 40.97% complete, ETA 00:15:46
# Fork: 2 of 2
# Warmup Iteration   1: 761.240 ms/op
# Warmup Iteration   2: 216.682 ms/op
Iteration   1: 196.080 ms/op
Iteration   2: 182.405 ms/op
Iteration   3: 199.236 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  195.542 ±(99.9%) 24.940 ms/op [Average]
  (min, avg, max) = (182.405, 195.542, 209.506), stdev = 8.894
  CI (99.9%): [170.602, 220.482] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = MATRIX_INSIDE_OUT)

# Run progress: 41.67% complete, ETA 00:15:34
# Fork: 1 of 2
# Warmup Iteration   1: 730.455 ms/op
# Warmup Iteration   2: 234.999 ms/op
Iteration   1: 203.589 ms/op
Iteration   2: 193.503 ms/op
Iteration   3: 189.005 ms/op

# Run progress: 42.36% complete, ETA 00:15:23
# Fork: 2 of 2
# Warmup Iteration   1: 1049.797 ms/op
# Warmup Iteration   2: 262.731 ms/op
Iteration   1: 199.198 ms/op
Iteration   2: 197.384 ms/op
Iteration   3: 195.092 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  196.295 ±(99.9%) 14.032 ms/op [Average]
  (min, avg, max) = (189.005, 196.295, 203.589), stdev = 5.004
  CI (99.9%): [182.263, 210.327] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = NEWTON)

# Run progress: 43.06% complete, ETA 00:15:12
# Fork: 1 of 2
# Warmup Iteration   1: 348.102 ms/op
# Warmup Iteration   2: 116.712 ms/op
Iteration   1: 96.492 ms/op
Iteration   2: 95.500 ms/op
Iteration   3: 98.232 ms/op

# Run progress: 43.75% complete, ETA 00:15:00
# Fork: 2 of 2
# Warmup Iteration   1: 358.988 ms/op
# Warmup Iteration   2: 115.254 ms/op
Iteration   1: 94.298 ms/op
Iteration   2: 96.439 ms/op
Iteration   3: 91.763 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  95.454 ±(99.9%) 6.236 ms/op [Average]
  (min, avg, max) = (91.763, 95.454, 98.232), stdev = 2.224
  CI (99.9%): [89.219, 101.690] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = NAPHTALI_SANDHOLM)

# Run progress: 44.44% complete, ETA 00:14:48
# Fork: 1 of 2
# Warmup Iteration   1: 106.295 ms/op
# Warmup Iteration   2: 25.898 ms/op
Iteration   1: 20.919 ms/op
Iteration   2: 16.723 ms/op
Iteration   3: 13.252 ms/op

# Run progress: 45.14% complete, ETA 00:14:36
# Fork: 2 of 2
# Warmup Iteration   1: 107.353 ms/op
# Warmup Iteration   2: 27.095 ms/op
Iteration   1: 21.911 ms/op
Iteration   2: 20.438 ms/op
Iteration   3: 20.251 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  18.916 ±(99.9%) 9.213 ms/op [Average]
  (min, avg, max) = (13.252, 18.916, 21.911), stdev = 3.285
  CI (99.9%): [9.703, 28.128] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = MESH_RESIDUAL)

# Run progress: 45.83% complete, ETA 00:14:24
# Fork: 1 of 2
# Warmup Iteration   1: 170.983 ms/op
# Warmup Iteration   2: 41.234 ms/op
Iteration   1: 33.527 ms/op
Iteration   2: 31.013 ms/op
Iteration   3: 30.387 ms/op

# Run progress: 46.53% complete, ETA 00:14:12
# Fork: 2 of 2
# Warmup Iteration   1: 187.199 ms/op
# Warmup Iteration   2: 44.968 ms/op
Iteration   1: 31.497 ms/op
Iteration   2: 31.663 ms/op
Iteration   3: 27.561 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  30.941 ±(99.9%) 5.503 ms/op [Average]
  (min, avg, max) = (27.561, 30.941, 33.527), stdev = 1.962
  CI (99.9%): [25.439, 36.444] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = depropanizer, solver = AUTO)

# Run progress: 47.22% complete, ETA 00:14:00
# Fork: 1 of 2
# Warmup Iteration   1: 111.757 ms/op
# Warmup Iteration   2: 26.903 ms/op
Iteration   1: 21.084 ms/op
Iteration   2: 18.388 ms/op
Iteration   3: 14.945 ms/op

# Run progress: 47.92% complete, ETA 00:13:49
# Fork: 2 of 2
# Warmup Iteration   1: 101.590 ms/op
# Warmup Iteration   2: 26.809 ms/op
Iteration   1: 21.108 ms/op
Iteration   2: 13.027 ms/op
Iteration   3: 12.835 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  16.898 ±(99.9%) 10.698 ms/op [Average]
  (min, avg, max) = (12.835, 16.898, 21.108), stdev = 3.815
  CI (99.9%): [6.200, 27.596] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = DIRECT_SUBSTITUTION)

# Run progress: 48.61% complete, ETA 00:13:37
# Fork: 1 of 2
# Warmup Iteration   1: 1006.533 ms/op
# Warmup Iteration   2: 234.634 ms/op
Iteration   1: 190.748 ms/op
Iteration   2: 177.172 ms/op
Iteration   3: 171.673 ms/op

# Run progress: 49.31% complete, ETA 00:13:25
# Fork: 2 of 2
# Warmup Iteration   1: 1045.066 ms/op
# Warmup Iteration   2: 237.549 ms/op
Iteration   1: 177.027 ms/op
Iteration   2: 171.205 ms/op
Iteration   3: 177.031 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  177.476 ±(99.9%) 19.814 ms/op [Average]
  (min, avg, max) = (171.205, 177.476, 190.748), stdev = 7.066
  CI (99.9%): [157.662, 197.291] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = INSIDE_OUT)

# Run progress: 50.00% complete, ETA 00:13:15
# Fork: 1 of 2
# Warmup Iteration   1: 1189.620 ms/op
# Warmup Iteration   2: 349.306 ms/op
Iteration   1: 288.909 ms/op
Iteration   2: 271.935 ms/op
Iteration   3: 276.050 ms/op

# Run progress: 50.69% complete, ETA 00:13:04
# Fork: 2 of 2
# Warmup Iteration   1: 1114.487 ms/op
# Warmup Iteration   2: 336.213 ms/op
Iteration   1: 290.975 ms/op
Iteration   2: 286.148 ms/op
Iteration   3: 277.883 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  281.983 ±(99.9%) 21.690 ms/op [Average]
  (min, avg, max) = (271.935, 281.983, 290.975), stdev = 7.735
  CI (99.9%): [260.293, 303.674] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = MATRIX_INSIDE_OUT)

# Run progress: 51.39% complete, ETA 00:12:53
# Fork: 1 of 2
# Warmup Iteration   1: 1138.989 ms/op
# Warmup Iteration   2: 379.901 ms/op
Iteration   1: 315.870 ms/op
Iteration   2: 281.593 ms/op
Iteration   3: 275.004 ms/op

# Run progress: 52.08% complete, ETA 00:12:42
# Fork: 2 of 2
# Warmup Iteration   1: 1164.111 ms/op
# Warmup Iteration   2: 371.575 ms/op
Iteration   1: 300.282 ms/op
Iteration   2: 283.570 ms/op
Iteration   3: 270.948 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  287.878 ±(99.9%) 47.718 ms/op [Average]
  (min, avg, max) = (270.948, 287.878, 315.870), stdev = 17.017
  CI (99.9%): [240.160, 335.595] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = NEWTON)

# Run progress: 52.78% complete, ETA 00:12:31
# Fork: 1 of 2
# Warmup Iteration   1: 1012.926 ms/op
# Warmup Iteration   2: 305.909 ms/op
Iteration   1: 274.417 ms/op
Iteration   2: 269.460 ms/op
Iteration   3: 262.871 ms/op

# Run progress: 53.47% complete, ETA 00:12:20
# Fork: 2 of 2
# Warmup Iteration   1: 1127.325 ms/op
# Warmup Iteration   2: 309.680 ms/op
Iteration   1: 274.000 ms/op
Iteration   2: 274.805 ms/op
Iteration   3: 249.023 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  267.429 ±(99.9%) 28.323 ms/op [Average]
  (min, avg, max) = (249.023, 267.429, 274.805), stdev = 10.100
  CI (99.9%): [239.106, 295.753] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = NAPHTALI_SANDHOLM)

# Run progress: 54.17% complete, ETA 00:12:10
# Fork: 1 of 2
# Warmup Iteration   1: 144.956 ms/op
# Warmup Iteration   2: 34.919 ms/op
Iteration   1: 24.508 ms/op
Iteration   2: 21.906 ms/op
Iteration   3: 18.983 ms/op

# Run progress: 54.86% complete, ETA 00:11:58
# Fork: 2 of 2
# Warmup Iteration   1: 134.602 ms/op
# Warmup Iteration   2: 30.917 ms/op
Iteration   1: 20.519 ms/op
Iteration   2: 20.670 ms/op
Iteration   3: 24.495 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  21.847 ±(99.9%) 6.326 ms/op [Average]
  (min, avg, max) = (18.983, 21.847, 24.508), stdev = 2.256
  CI (99.9%): [15.521, 28.173] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = MESH_RESIDUAL)

# Run progress: 55.56% complete, ETA 00:11:46
# Fork: 1 of 2
# Warmup Iteration   1: 506.218 ms/op
# Warmup Iteration   2: 133.863 ms/op
Iteration   1: 111.568 ms/op
Iteration   2: 115.147 ms/op
Iteration   3: 107.817 ms/op

# Run progress: 56.25% complete, ETA 00:11:35
# Fork: 2 of 2
# Warmup Iteration   1: 533.266 ms/op
# Warmup Iteration   2: 154.431 ms/op
Iteration   1: 122.663 ms/op
Iteration   2: 103.393 ms/op
Iteration   3: 110.310 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  111.816 ±(99.9%) 18.517 ms/op [Average]
  (min, avg, max) = (103.393, 111.816, 122.663), stdev = 6.603
  CI (99.9%): [93.300, 130.333] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = debutanizer, solver = AUTO)

# Run progress: 56.94% complete, ETA 00:11:24
# Fork: 1 of 2
# Warmup Iteration   1: 145.558 ms/op
# Warmup Iteration   2: 28.580 ms/op
Iteration   1: 22.372 ms/op
Iteration   2: 21.402 ms/op
Iteration   3: 18.446 ms/op

# Run progress: 57.64% complete, ETA 00:11:12
# Fork: 2 of 2
# Warmup Iteration   1: 135.242 ms/op
# Warmup Iteration   2: 32.268 ms/op
Iteration   1: 26.379 ms/op
Iteration   2: 26.438 ms/op
Iteration   3: 19.926 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  22.494 ±(99.9%) 9.287 ms/op [Average]
  (min, avg, max) = (18.446, 22.494, 26.438), stdev = 3.312
  CI (99.9%): [13.207, 31.781] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = DIRECT_SUBSTITUTION)

# Run progress: 58.33% complete, ETA 00:11:01
# Fork: 1 of 2
# Warmup Iteration   1: 231.247 ms/op
# Warmup Iteration   2: 70.271 ms/op
Iteration   1: 56.049 ms/op
Iteration   2: 53.644 ms/op
Iteration   3: 54.996 ms/op

# Run progress: 59.03% complete, ETA 00:10:49
# Fork: 2 of 2
# Warmup Iteration   1: 338.804 ms/op
# Warmup Iteration   2: 76.514 ms/op
Iteration   1: 67.915 ms/op
Iteration   2: 58.901 ms/op
Iteration   3: 58.096 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  58.267 ±(99.9%) 14.326 ms/op [Average]
  (min, avg, max) = (53.644, 58.267, 67.915), stdev = 5.109
  CI (99.9%): [43.941, 72.593] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = INSIDE_OUT)

# Run progress: 59.72% complete, ETA 00:10:38
# Fork: 1 of 2
# Warmup Iteration   1: 503.956 ms/op
# Warmup Iteration   2: 143.433 ms/op
Iteration   1: 126.060 ms/op
Iteration   2: 126.932 ms/op
Iteration   3: 126.362 ms/op

# Run progress: 60.42% complete, ETA 00:10:27
# Fork: 2 of 2
# Warmup Iteration   1: 527.851 ms/op
# Warmup Iteration   2: 157.937 ms/op
Iteration   1: 134.505 ms/op
Iteration   2: 130.328 ms/op
Iteration   3: 128.103 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  128.715 ±(99.9%) 9.067 ms/op [Average]
  (min, avg, max) = (126.060, 128.715, 134.505), stdev = 3.233
  CI (99.9%): [119.648, 137.782] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = MATRIX_INSIDE_OUT)

# Run progress: 61.11% complete, ETA 00:10:15
# Fork: 1 of 2
# Warmup Iteration   1: 523.752 ms/op
# Warmup Iteration   2: 161.646 ms/op
Iteration   1: 126.183 ms/op
Iteration   2: 126.590 ms/op
Iteration   3: 129.348 ms/op

# Run progress: 61.81% complete, ETA 00:10:04
# Fork: 2 of 2
# Warmup Iteration   1: 556.306 ms/op
# Warmup Iteration   2: 151.132 ms/op
Iteration   1: 127.977 ms/op
Iteration   2: 118.915 ms/op
Iteration   3: 120.352 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  124.894 ±(99.9%) 11.915 ms/op [Average]
  (min, avg, max) = (118.915, 124.894, 129.348), stdev = 4.249
  CI (99.9%): [112.980, 136.809] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = NEWTON)

# Run progress: 62.50% complete, ETA 00:09:53
# Fork: 1 of 2
# Warmup Iteration   1: 410.045 ms/op
# Warmup Iteration   2: 118.042 ms/op
Iteration   1: 102.970 ms/op
Iteration   2: 100.816 ms/op
Iteration   3: 95.893 ms/op

# Run progress: 63.19% complete, ETA 00:09:42
# Fork: 2 of 2
# Warmup Iteration   1: 405.601 ms/op
# Warmup Iteration   2: 128.891 ms/op
Iteration   1: 104.034 ms/op
Iteration   2: 107.661 ms/op
Iteration   3: 103.294 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  102.444 ±(99.9%) 10.955 ms/op [Average]
  (min, avg, max) = (95.893, 102.444, 107.661), stdev = 3.907
  CI (99.9%): [91.489, 113.400] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = NAPHTALI_SANDHOLM)

# Run progress: 63.89% complete, ETA 00:09:30
# Fork: 1 of 2
# Warmup Iteration   1: 731.929 ms/op
# Warmup Iteration   2: 242.285 ms/op
Iteration   1: 183.903 ms/op
Iteration   2: 155.973 ms/op
Iteration   3: 153.630 ms/op

# Run progress: 64.58% complete, ETA 00:09:19
# Fork: 2 of 2
# Warmup Iteration   1: 765.812 ms/op
# Warmup Iteration   2: 235.094 ms/op
Iteration   1: 178.236 ms/op
Iteration   2: 177.559 ms/op
Iteration   3: 157.971 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  167.879 ±(99.9%) 37.636 ms/op [Average]
  (min, avg, max) = (153.630, 167.879, 183.903), stdev = 13.421
  CI (99.9%): [130.243, 205.514] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = MESH_RESIDUAL)

# Run progress: 65.28% complete, ETA 00:09:08
# Fork: 1 of 2
# Warmup Iteration   1: 543.470 ms/op
# Warmup Iteration   2: 153.947 ms/op
Iteration   1: 130.816 ms/op
Iteration   2: 123.827 ms/op
Iteration   3: 130.337 ms/op

# Run progress: 65.97% complete, ETA 00:08:57
# Fork: 2 of 2
# Warmup Iteration   1: 541.636 ms/op
# Warmup Iteration   2: 144.589 ms/op
Iteration   1: 131.592 ms/op
Iteration   2: 123.748 ms/op
Iteration   3: 125.854 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  127.696 ±(99.9%) 10.175 ms/op [Average]
  (min, avg, max) = (123.748, 127.696, 131.592), stdev = 3.629
  CI (99.9%): [117.520, 137.871] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn
# Parameters: (caseName = lean_demethanizer, solver = AUTO)

# Run progress: 66.67% complete, ETA 00:08:46
# Fork: 1 of 2
# Warmup Iteration   1: 509.035 ms/op
# Warmup Iteration   2: 125.316 ms/op
Iteration   1: 100.159 ms/op
Iteration   2: 100.121 ms/op
Iteration   3: 96.111 ms/op

# Run progress: 67.36% complete, ETA 00:08:35
# Fork: 2 of 2
# Warmup Iteration   1: 424.257 ms/op
# Warmup Iteration   2: 119.193 ms/op
Iteration   1: 101.452 ms/op
Iteration   2: 94.270 ms/op
Iteration   3: 96.790 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  98.150 ±(99.9%) 7.920 ms/op [Average]
  (min, avg, max) = (94.270, 98.150, 101.452), stdev = 2.824
  CI (99.9%): [90.230, 106.071] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel

# Run progress: 68.06% complete, ETA 00:08:24
# Fork: 1 of 2
# Warmup Iteration   1: 18.605 ms/op
# Warmup Iteration   2: 7.916 ms/op
Iteration   1: 6.995 ms/op
Iteration   2: 7.193 ms/op
Iteration   3: 7.677 ms/op

# Run progress: 68.75% complete, ETA 00:08:13
# Fork: 2 of 2
# Warmup Iteration   1: 16.072 ms/op
# Warmup Iteration   2: 7.433 ms/op
Iteration   1: 7.072 ms/op
Iteration   2: 7.594 ms/op
Iteration   3: 7.263 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  7.299 ±(99.9%) 0.780 ms/op [Average]
  (min, avg, max) = (6.995, 7.299, 7.677), stdev = 0.278
  CI (99.9%): [6.519, 8.079] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial

# Run progress: 69.44% complete, ETA 00:08:03
# Fork: 1 of 2
# Warmup Iteration   1: 22.567 ms/op
# Warmup Iteration   2: 15.117 ms/op
Iteration   1: 13.925 ms/op
Iteration   2: 14.009 ms/op
Iteration   3: 14.261 ms/op

# Run progress: 70.14% complete, ETA 00:07:53
# Fork: 2 of 2
# Warmup Iteration   1: 19.354 ms/op
# Warmup Iteration   2: 14.474 ms/op
Iteration   1: 14.109 ms/op
Iteration   2: 14.589 ms/op
Iteration   3: 15.321 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  14.369 ±(99.9%) 1.463 ms/op [Average]
  (min, avg, max) = (13.925, 14.369, 15.321), stdev = 0.522
  CI (99.9%): [12.906, 15.832] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = false, trainCount = 1)

# Run progress: 70.83% complete, ETA 00:07:42
# Fork: 1 of 2
# Warmup Iteration   1: 7.654 ms/op
# Warmup Iteration   2: 4.279 ms/op
Iteration   1: 3.345 ms/op
Iteration   2: 3.236 ms/op
Iteration   3: 3.088 ms/op

# Run progress: 71.53% complete, ETA 00:07:31
# Fork: 2 of 2
# Warmup Iteration   1: 8.360 ms/op
# Warmup Iteration   2: 3.953 ms/op
Iteration   1: 3.358 ms/op
Iteration   2: 3.161 ms/op
Iteration   3: 3.088 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  3.213 ±(99.9%) 0.338 ms/op [Average]
  (min, avg, max) = (3.088, 3.213, 3.358), stdev = 0.121
  CI (99.9%): [2.874, 3.551] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = false, trainCount = 4)

# Run progress: 72.22% complete, ETA 00:07:20
# Fork: 1 of 2
# Warmup Iteration   1: 22.017 ms/op
# Warmup Iteration   2: 15.054 ms/op
Iteration   1: 13.219 ms/op
Iteration   2: 12.501 ms/op
Iteration   3: 12.454 ms/op

# Run progress: 72.92% complete, ETA 00:07:10
# Fork: 2 of 2
# Warmup Iteration   1: 29.482 ms/op
# Warmup Iteration   2: 15.679 ms/op
Iteration   1: 12.967 ms/op
Iteration   2: 13.082 ms/op
Iteration   3: 12.290 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  12.752 ±(99.9%) 1.077 ms/op [Average]
  (min, avg, max) = (12.290, 12.752, 13.219), stdev = 0.384
  CI (99.9%): [11.675, 13.829] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = false, trainCount = 8)

# Run progress: 73.61% complete, ETA 00:06:59
# Fork: 1 of 2
# Warmup Iteration   1: 57.616 ms/op
# Warmup Iteration   2: 34.020 ms/op
Iteration   1: 25.476 ms/op
Iteration   2: 24.719 ms/op
Iteration   3: 25.041 ms/op

# Run progress: 74.31% complete, ETA 00:06:48
# Fork: 2 of 2
# Warmup Iteration   1: 45.635 ms/op
# Warmup Iteration   2: 28.991 ms/op
Iteration   1: 27.156 ms/op
Iteration   2: 25.984 ms/op
Iteration   3: 25.039 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  25.569 ±(99.9%) 2.502 ms/op [Average]
  (min, avg, max) = (24.719, 25.569, 27.156), stdev = 0.892
  CI (99.9%): [23.067, 28.071] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = true, trainCount = 1)

# Run progress: 75.00% complete, ETA 00:06:38
# Fork: 1 of 2
# Warmup Iteration   1: 0.065 ms/op
# Warmup Iteration   2: 0.049 ms/op
Iteration   1: 0.047 ms/op
Iteration   2: 0.048 ms/op
Iteration   3: 0.047 ms/op

# Run progress: 75.69% complete, ETA 00:06:27
# Fork: 2 of 2
# Warmup Iteration   1: 0.066 ms/op
# Warmup Iteration   2: 0.048 ms/op
Iteration   1: 0.050 ms/op
Iteration   2: 0.048 ms/op
Iteration   3: 0.046 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.048 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.046, 0.048, 0.050), stdev = 0.001
  CI (99.9%): [0.044, 0.051] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = true, trainCount = 4)

# Run progress: 76.39% complete, ETA 00:06:16
# Fork: 1 of 2
# Warmup Iteration   1: 0.292 ms/op
# Warmup Iteration   2: 0.188 ms/op
Iteration   1: 0.220 ms/op
Iteration   2: 0.183 ms/op
Iteration   3: 0.207 ms/op

# Run progress: 77.08% complete, ETA 00:06:05
# Fork: 2 of 2
# Warmup Iteration   1: 0.444 ms/op
# Warmup Iteration   2: 0.349 ms/op
Iteration   1: 0.236 ms/op
Iteration   2: 0.274 ms/op
Iteration   3: 0.265 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.231 ±(99.9%) 0.097 ms/op [Average]
  (min, avg, max) = (0.183, 0.231, 0.274), stdev = 0.035
  CI (99.9%): [0.134, 0.328] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework
# Parameters: (optimized = true, trainCount = 8)

# Run progress: 77.78% complete, ETA 00:05:54
# Fork: 1 of 2
# Warmup Iteration   1: 0.478 ms/op
# Warmup Iteration   2: 0.371 ms/op
Iteration   1: 0.386 ms/op
Iteration   2: 0.458 ms/op
Iteration   3: 0.392 ms/op

# Run progress: 78.47% complete, ETA 00:05:43
# Fork: 2 of 2
# Warmup Iteration   1: 0.514 ms/op
# Warmup Iteration   2: 0.385 ms/op
Iteration   1: 0.378 ms/op
Iteration   2: 0.354 ms/op
Iteration   3: 0.381 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.391 ±(99.9%) 0.098 ms/op [Average]
  (min, avg, max) = (0.354, 0.391, 0.458), stdev = 0.035
  CI (99.9%): [0.294, 0.489] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = false, trainCount = 1)

# Run progress: 79.17% complete, ETA 00:05:33
# Fork: 1 of 2
# Warmup Iteration   1: 7.138 ms/op
# Warmup Iteration   2: 4.535 ms/op
Iteration   1: 3.378 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     593.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994401370.000 #

Iteration   2: 3.179 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     630.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996345285.000 #

Iteration   3: 3.121 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     641.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1992179551.000 #


# Run progress: 79.86% complete, ETA 00:05:22
# Fork: 2 of 2
# Warmup Iteration   1: 4.996 ms/op
# Warmup Iteration   2: 3.452 ms/op
Iteration   1: 3.380 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     592.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1993302680.000 #

Iteration   2: 3.230 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     620.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995215324.000 #

Iteration   3: 3.262 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     614.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994719698.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  3.258 ±(99.9%) 0.294 ms/op [Average]
  (min, avg, max) = (3.121, 3.258, 3.380), stdev = 0.105
  CI (99.9%): [2.964, 3.553] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  3690.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (592.000, 615.000, 641.000), stdev = 19.698
  CI (99.9%): [3690.000, 3690.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11966163908.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1992179551.000, 1994360651.333, 1996345285.000), stdev = 1461253.618
  CI (99.9%): [11966163908.000, 11966163908.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = false, trainCount = 4)

# Run progress: 80.56% complete, ETA 00:05:11
# Fork: 1 of 2
# Warmup Iteration   1: 23.108 ms/op
# Warmup Iteration   2: 14.052 ms/op
Iteration   1: 13.341 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     150.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1993576936.000 #

Iteration   2: 13.115 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     153.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2000587485.000 #

Iteration   3: 13.061 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     154.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2006359792.000 #


# Run progress: 81.25% complete, ETA 00:05:00
# Fork: 2 of 2
# Warmup Iteration   1: 26.040 ms/op
# Warmup Iteration   2: 16.610 ms/op
Iteration   1: 13.265 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     151.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996073012.000 #

Iteration   2: 12.831 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     157.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2008764291.000 #

Iteration   3: 12.307 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     163.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2002496579.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  12.986 ±(99.9%) 1.057 ms/op [Average]
  (min, avg, max) = (12.307, 12.986, 13.341), stdev = 0.377
  CI (99.9%): [11.929, 14.044] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  928.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (150.000, 154.667, 163.000), stdev = 4.761
  CI (99.9%): [928.000, 928.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  12007858095.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1993576936.000, 2001309682.500, 2008764291.000), stdev = 5834778.020
  CI (99.9%): [12007858095.000, 12007858095.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = false, trainCount = 8)

# Run progress: 81.94% complete, ETA 00:04:49
# Fork: 1 of 2
# Warmup Iteration   1: 41.904 ms/op
# Warmup Iteration   2: 28.876 ms/op
Iteration   1: 25.592 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     79.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2016695807.000 #

Iteration   2: 25.385 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     79.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999837544.000 #

Iteration   3: 27.265 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     74.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2011796005.000 #


# Run progress: 82.64% complete, ETA 00:04:38
# Fork: 2 of 2
# Warmup Iteration   1: 44.878 ms/op
# Warmup Iteration   2: 27.531 ms/op
Iteration   1: 25.793 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     78.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2006001786.000 #

Iteration   2: 25.837 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     78.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2010012615.000 #

Iteration   3: 26.864 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     75.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2010312292.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  26.123 ±(99.9%) 2.124 ms/op [Average]
  (min, avg, max) = (25.385, 26.123, 27.265), stdev = 0.758
  CI (99.9%): [23.998, 28.247] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  463.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (74.000, 77.167, 79.000), stdev = 2.137
  CI (99.9%): [463.000, 463.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  12054656049.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1999837544.000, 2009109341.500, 2016695807.000), stdev = 5703660.974
  CI (99.9%): [12054656049.000, 12054656049.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = true, trainCount = 1)

# Run progress: 83.33% complete, ETA 00:04:27
# Fork: 1 of 2
# Warmup Iteration   1: 0.058 ms/op
# Warmup Iteration   2: 0.048 ms/op
Iteration   1: 0.049 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     40552.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1948639663.000 #

Iteration   2: 0.046 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     43189.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1949782232.000 #

Iteration   3: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41670.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1950174025.000 #


# Run progress: 84.03% complete, ETA 00:04:16
# Fork: 2 of 2
# Warmup Iteration   1: 0.062 ms/op
# Warmup Iteration   2: 0.049 ms/op
Iteration   1: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41705.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1946016604.000 #

Iteration   2: 0.045 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     44447.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1944262574.000 #

Iteration   3: 0.043 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     46760.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1947634957.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.047 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.043, 0.047, 0.049), stdev = 0.002
  CI (99.9%): [0.040, 0.053] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  258323.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (40552.000, 43053.833, 46760.000), stdev = 2266.644
  CI (99.9%): [258323.000, 258323.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11686510055.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1944262574.000, 1947751675.833, 1950174025.000), stdev = 2279358.866
  CI (99.9%): [11686510055.000, 11686510055.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = true, trainCount = 4)

# Run progress: 84.72% complete, ETA 00:04:05
# Fork: 1 of 2
# Warmup Iteration   1: 0.320 ms/op
# Warmup Iteration   2: 0.317 ms/op
Iteration   1: 0.204 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9806.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1927074103.000 #

Iteration   2: 0.241 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     8283.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1937971229.000 #

Iteration   3: 0.237 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     8449.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1938008606.000 #


# Run progress: 85.42% complete, ETA 00:03:54
# Fork: 2 of 2
# Warmup Iteration   1: 0.326 ms/op
# Warmup Iteration   2: 0.291 ms/op
Iteration   1: 0.297 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6778.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1952106897.000 #

Iteration   2: 0.224 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     8938.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1934274291.000 #

Iteration   3: 0.227 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     8805.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1935521402.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.238 ±(99.9%) 0.089 ms/op [Average]
  (min, avg, max) = (0.204, 0.238, 0.297), stdev = 0.032
  CI (99.9%): [0.150, 0.327] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  51059.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (6778.000, 8509.833, 9806.000), stdev = 1000.490
  CI (99.9%): [51059.000, 51059.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11624956528.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1927074103.000, 1937492754.667, 1952106897.000), stdev = 8208059.925
  CI (99.9%): [11624956528.000, 11624956528.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework
# Parameters: (optimized = true, trainCount = 8)

# Run progress: 86.11% complete, ETA 00:03:43
# Fork: 1 of 2
# Warmup Iteration   1: 0.628 ms/op
# Warmup Iteration   2: 0.400 ms/op
Iteration   1: 0.467 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     4290.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1939737078.000 #

Iteration   2: 0.426 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     4699.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1928786697.000 #

Iteration   3: 0.424 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     4723.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1935422906.000 #


# Run progress: 86.81% complete, ETA 00:03:32
# Fork: 2 of 2
# Warmup Iteration   1: 0.635 ms/op
# Warmup Iteration   2: 0.410 ms/op
Iteration   1: 0.332 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6031.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922397142.000 #

Iteration   2: 0.408 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     4916.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1940989242.000 #

Iteration   3: 0.455 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     4417.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1939609422.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.419 ±(99.9%) 0.134 ms/op [Average]
  (min, avg, max) = (0.332, 0.419, 0.467), stdev = 0.048
  CI (99.9%): [0.285, 0.552] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:runs":
  29076.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (4290.000, 4846.000, 6031.000), stdev = 622.742
  CI (99.9%): [29076.000, 29076.000] (assumes normal distribution)

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:streamNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitCalls":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:unitNanos":
  ≈ 0 #

Secondary result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework:wallNanos":
  11606942487.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1922397142.000, 1934490414.500, 1940989242.000), stdev = 7424495.242
  CI (99.9%): [11606942487.000, 11606942487.000] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport

# Run progress: 87.50% complete, ETA 00:03:21
# Fork: 1 of 2
# Warmup Iteration   1: 7229.609 ms/op
# Warmup Iteration   2: 4694.608 ms/op
Iteration   1: 4573.849 ms/op
Iteration   2: 4631.226 ms/op
Iteration   3: 4719.984 ms/op

# Run progress: 88.19% complete, ETA 00:03:12
# Fork: 2 of 2
# Warmup Iteration   1: 6854.355 ms/op
# Warmup Iteration   2: 4936.928 ms/op
Iteration   1: 4646.788 ms/op
Iteration   2: 4597.475 ms/op
Iteration   3: 4682.555 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  4641.979 ±(99.9%) 150.970 ms/op [Average]
  (min, avg, max) = (4573.849, 4641.979, 4719.984), stdev = 53.837
  CI (99.9%): [4491.010, 4792.949] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange

# Run progress: 88.89% complete, ETA 00:03:03
# Fork: 1 of 2
# Warmup Iteration   1: 848.554 ms/op
# Warmup Iteration   2: 618.855 ms/op
Iteration   1: 585.787 ms/op
Iteration   2: 621.979 ms/op
Iteration   3: 607.151 ms/op

# Run progress: 89.58% complete, ETA 00:02:55
# Fork: 2 of 2
# Warmup Iteration   1: 801.855 ms/op
# Warmup Iteration   2: 597.467 ms/op
Iteration   1: 589.609 ms/op
Iteration   2: 589.785 ms/op
Iteration   3: 591.284 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  597.599 ±(99.9%) 39.457 ms/op [Average]
  (min, avg, max) = (585.787, 597.599, 621.979), stdev = 14.071
  CI (99.9%): [558.142, 637.056] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess

# Run progress: 90.28% complete, ETA 00:02:46
# Fork: 1 of 2
# Warmup Iteration   1: 3036.534 ms/op
# Warmup Iteration   2: 1436.836 ms/op
Iteration   1: 1147.797 ms/op
Iteration   2: 1088.570 ms/op
Iteration   3: 1105.083 ms/op

# Run progress: 90.97% complete, ETA 00:02:34
# Fork: 2 of 2
# Warmup Iteration   1: 3140.201 ms/op
# Warmup Iteration   2: 1351.097 ms/op
Iteration   1: 1163.977 ms/op
Iteration   2: 1260.830 ms/op
Iteration   3: 1101.993 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1144.708 ±(99.9%) 179.167 ms/op [Average]
  (min, avg, max) = (1088.570, 1144.708, 1260.830), stdev = 63.893
  CI (99.9%): [965.541, 1323.875] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension
# Parameters: (model = Full Gradient Theory)

# Run progress: 91.67% complete, ETA 00:02:22
# Fork: 1 of 2
# Warmup Iteration   1: Dec 03, 2026 3:48:08 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 3:48:08 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.392 ms/op
# Warmup Iteration   2: 2.176 ms/op
Iteration   1: 2.185 ms/op
Iteration   2: 2.219 ms/op
Iteration   3: 2.094 ms/op

# Run progress: 92.36% complete, ETA 00:02:10
# Fork: 2 of 2
# Warmup Iteration   1: Dec 03, 2026 3:48:19 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 3:48:19 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.124 ms/op
# Warmup Iteration   2: 2.097 ms/op
Iteration   1: 2.144 ms/op
Iteration   2: 2.184 ms/op
Iteration   3: 2.220 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  2.174 ±(99.9%) 0.136 ms/op [Average]
  (min, avg, max) = (2.094, 2.174, 2.220), stdev = 0.048
  CI (99.9%): [2.038, 2.310] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension
# Parameters: (model = Simple Gradient Theory)

# Run progress: 93.06% complete, ETA 00:01:58
# Fork: 1 of 2
# Warmup Iteration   1: 12.558 ms/op
# Warmup Iteration   2: 11.405 ms/op
Iteration   1: 11.210 ms/op
Iteration   2: 10.938 ms/op
Iteration   3: 10.872 ms/op

# Run progress: 93.75% complete, ETA 00:01:46
# Fork: 2 of 2
# Warmup Iteration   1: 13.185 ms/op
# Warmup Iteration   2: 11.106 ms/op
Iteration   1: 11.176 ms/op
Iteration   2: 10.741 ms/op
Iteration   3: 10.730 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  10.944 ±(99.9%) 0.584 ms/op [Average]
  (min, avg, max) = (10.730, 10.944, 11.210), stdev = 0.208
  CI (99.9%): [10.361, 11.528] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension
# Parameters: (model = Parachor)

# Run progress: 94.44% complete, ETA 00:01:35
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻³ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op

# Run progress: 95.14% complete, ETA 00:01:23
# Fork: 2 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  ≈ 10⁻³ ms/op


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate

# Run progress: 95.83% complete, ETA 00:01:11
# Fork: 1 of 2
# Warmup Iteration   1: 46.254 ms/op
# Warmup Iteration   2: 37.893 ms/op
Iteration   1: 37.129 ms/op
Iteration   2: 35.970 ms/op
Iteration   3: 36.568 ms/op

# Run progress: 96.53% complete, ETA 00:00:59
# Fork: 2 of 2
# Warmup Iteration   1: 45.571 ms/op
# Warmup Iteration   2: 37.141 ms/op
Iteration   1: 37.357 ms/op
Iteration   2: 38.671 ms/op
Iteration   3: 36.247 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  36.990 ±(99.9%) 2.734 ms/op [Average]
  (min, avg, max) = (35.970, 36.990, 38.671), stdev = 0.975
  CI (99.9%): [34.257, 39.724] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid

# Run progress: 97.22% complete, ETA 00:00:47
# Fork: 1 of 2
# Warmup Iteration   1: 7.739 ms/op
# Warmup Iteration   2: 6.462 ms/op
Iteration   1: 6.195 ms/op
Iteration   2: 6.311 ms/op
Iteration   3: 6.397 ms/op

# Run progress: 97.92% complete, ETA 00:00:35
# Fork: 2 of 2
# Warmup Iteration   1: 8.482 ms/op
# Warmup Iteration   2: 6.245 ms/op
Iteration   1: 6.102 ms/op
Iteration   2: 5.985 ms/op
Iteration   3: 6.194 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  6.197 ±(99.9%) 0.410 ms/op [Average]
  (min, avg, max) = (5.985, 6.197, 6.397), stdev = 0.146
  CI (99.9%): [5.787, 6.608] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 2 iterations, 2 s each
# Measurement: 3 iterations, 2 s each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid

# Run progress: 98.61% complete, ETA 00:00:23
# Fork: 1 of 2
# Warmup Iteration   1: 17.022 ms/op
# Warmup Iteration   2: 14.633 ms/op
Iteration   1: 14.176 ms/op
Iteration   2: 14.196 ms/op
Iteration   3: 14.677 ms/op

# Run progress: 99.31% complete, ETA 00:00:11
# Fork: 2 of 2
# Warmup Iteration   1: 16.095 ms/op
# Warmup Iteration   2: 14.393 ms/op
Iteration   1: 14.666 ms/op
Iteration   2: 15.823 ms/op
Iteration   3: 14.180 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  14.620 ±(99.9%) 1.783 ms/op [Average]
  (min, avg, max) = (14.176, 14.620, 15.823), stdev = 0.636
  CI (99.9%): [12.836, 16.403] (assumes normal distribution)


# Run complete. Total time: 00:28:25

REMEMBER: The numbers below are just data. To gain reusable insights, you need to follow up on
why the numbers are the way they are. Use profilers (see -prof, -lprof), design factorial
experiments, perform baseline and negative tests that provide experimental control, make sure
the benchmarking environment is safe on JVM/OS/HW level, ask for reviews from the domain experts.
Do not assume the numbers tell you what you want them to tell.

NOTE: Current JVM experimentally supports Compiler Blackholes, and they are in use. Please exercise
extra caution when trusting the results, look into the generated code to check the benchmark still
works, and factor in a small probability of new VM bugs. Additionally, while comparisons between
different JVMs are already problematic, the performance difference caused by different Blackhole
modes can be very significant. Please make sure you use the consistent Blackhole mode for comparisons.

Benchmark                                                                                     (caseName)                 (model)  (nodes)  (optimized)             (solver)  (trainCount)  Mode  Cnt            Score     Error  Units
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           11.515 ±   0.920  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.696 ±   0.036  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            4.836 ±   0.557  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            4.962 ±   0.370  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.974 ±   0.335  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          261.351 ±  27.452  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          529.964 ±  59.710  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          299.227 ±  21.790  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          693.988 ±  75.555  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.066 ±   0.007  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            4.738 ±   0.421  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.363 ±   0.016  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.953 ±   0.041  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           13.002 ±   3.087  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          155.101 ±  25.721  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          268.094 ±  26.348  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          264.574 ±  37.442  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          222.738 ±  18.481  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          385.658 ±  84.716  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          274.990 ±  36.112  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          209.559 ±  14.366  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          526.913 ±  75.730  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          673.350 ± 100.961  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          666.335 ±  99.902  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          599.615 ±  47.022  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          744.600 ± 195.515  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          671.690 ± 105.240  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          580.908 ±  71.442  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           57.369 ±   7.809  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          195.542 ±  24.940  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          196.295 ±  14.032  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6           95.454 ±   6.236  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           18.916 ±   9.213  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           30.941 ±   5.503  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           16.898 ±  10.698  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          177.476 ±  19.814  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          281.983 ±  21.690  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          287.878 ±  47.718  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          267.429 ±  28.323  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           21.847 ±   6.326  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          111.816 ±  18.517  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           22.494 ±   9.287  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           58.267 ±  14.326  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          128.715 ±   9.067  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          124.894 ±  11.915  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          102.444 ±  10.955  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          167.879 ±  37.636  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          127.696 ±  10.175  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           98.150 ±   7.920  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.299 ±   0.780  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           14.369 ±   1.463  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            3.213 ±   0.338  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           12.752 ±   1.077  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           25.569 ±   2.502  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.048 ±   0.004  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.231 ±   0.097  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.391 ±   0.098  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            3.258 ±   0.294  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         3690.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11966163908.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           12.986 ±   1.057  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          928.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  12007858095.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           26.123 ±   2.124  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          463.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12054656049.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.047 ±   0.007  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       258323.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11686510055.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.238 ±   0.089  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6        51059.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11624956528.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.419 ±   0.134  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        29076.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11606942487.000                #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         4641.979 ± 150.970  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          597.599 ±  39.457  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1144.708 ± 179.167  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            2.174 ±   0.136  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           10.944 ±   0.584  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻³            ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           36.990 ±   2.734  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            6.197 ±   0.410  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           14.620 ±   1.783  ms/op

Benchmark result is saved to /home/runner/work/_temp/current-regular-benchmarks.json
# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient

# Run progress: 0.00% complete, ETA 00:00:00
# Fork: 1 of 1
# Warmup Iteration   1: 71777.027 ms/op
Iteration   1: 68513.210 ms/op
Iteration   2: 67802.748 ms/op
Iteration   3: 66838.285 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  67718.081 ±(99.9%) 15336.876 ms/op [Average]
  (min, avg, max) = (66838.285, 67718.081, 68513.210), stdev = 840.666
  CI (99.9%): [52381.205, 83054.957] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset

# Run progress: 14.29% complete, ETA 00:27:31
# Fork: 1 of 1
# Warmup Iteration   1: 117165.723 ms/op
Iteration   1: 112105.198 ms/op
Iteration   2: 112173.861 ms/op
Iteration   3: 107923.579 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  110734.213 ±(99.9%) 44411.103 ms/op [Average]
  (min, avg, max) = (107923.579, 110734.213, 112173.861), stdev = 2434.322
  CI (99.9%): [66323.110, 155145.316] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep
# Parameters: (eos = SRK)

# Run progress: 28.57% complete, ETA 00:30:12
# Fork: 1 of 1
# Warmup Iteration   1: 11816.450 ms/op
Iteration   1: 9880.829 ms/op
Iteration   2: 9884.245 ms/op
Iteration   3: 9585.340 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  9783.471 ±(99.9%) 3130.529 ms/op [Average]
  (min, avg, max) = (9585.340, 9783.471, 9884.245), stdev = 171.595
  CI (99.9%): [6652.942, 12914.001] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep
# Parameters: (eos = PR)

# Run progress: 42.86% complete, ETA 00:17:03
# Fork: 1 of 1
# Warmup Iteration   1: 12591.039 ms/op
Iteration   1: 9863.574 ms/op
Iteration   2: 9820.782 ms/op
Iteration   3: 9993.271 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  9892.542 ±(99.9%) 1638.631 ms/op [Average]
  (min, avg, max) = (9820.782, 9892.542, 9993.271), stdev = 89.819
  CI (99.9%): [8253.911, 11531.173] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable

# Run progress: 57.14% complete, ETA 00:10:08
# Fork: 1 of 1
# Warmup Iteration   1: 13899.880 ms/op
Iteration   1: 11493.142 ms/op
Iteration   2: 10935.689 ms/op
Iteration   3: 10840.484 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  11089.772 ±(99.9%) 6431.960 ms/op [Average]
  (min, avg, max) = (10840.484, 11089.772, 11493.142), stdev = 352.557
  CI (99.9%): [4657.812, 17521.731] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid

# Run progress: 71.43% complete, ETA 00:05:43
# Fork: 1 of 1
# Warmup Iteration   1: 18764.468 ms/op
Iteration   1: 15710.519 ms/op
Iteration   2: 15724.856 ms/op
Iteration   3: 15877.412 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  15770.929 ±(99.9%) 1687.459 ms/op [Average]
  (min, avg, max) = (15710.519, 15770.929, 15877.412), stdev = 92.495
  CI (99.9%): [14083.470, 17458.388] (assumes normal distribution)


# JMH version: 1.37
# VM version: JDK 21.0.13.1, OpenJDK 64-Bit Server VM, 21.0.13.1+2-LTS
# VM invoker: /usr/lib/jvm/temurin-21-jdk-amd64/bin/java
# VM options: <none>
# Blackhole mode: compiler (auto-detected, use -Djmh.blackhole.autoDetect=false to disable)
# Warmup: 1 iterations, 1 ms each
# Measurement: 3 iterations, 1 ms each
# Timeout: 10 min per iteration
# Threads: 1 thread, will synchronize iterations
# Benchmark mode: Average time, time/op
# Benchmark: com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp

# Run progress: 85.71% complete, ETA 00:02:34
# Fork: 1 of 1
# Warmup Iteration   1: 25194.088 ms/op
Iteration   1: 23307.255 ms/op
Iteration   2: 23744.480 ms/op
Iteration   3: 23556.094 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  23535.943 ±(99.9%) 4000.995 ms/op [Average]
  (min, avg, max) = (23307.255, 23535.943, 23744.480), stdev = 219.308
  CI (99.9%): [19534.948, 27536.938] (assumes normal distribution)


# Run complete. Total time: 00:17:00

REMEMBER: The numbers below are just data. To gain reusable insights, you need to follow up on
why the numbers are the way they are. Use profilers (see -prof, -lprof), design factorial
experiments, perform baseline and negative tests that provide experimental control, make sure
the benchmarking environment is safe on JVM/OS/HW level, ask for reviews from the domain experts.
Do not assume the numbers tell you what you want them to tell.

NOTE: Current JVM experimentally supports Compiler Blackholes, and they are in use. Please exercise
extra caution when trusting the results, look into the generated code to check the benchmark still
works, and factor in a small probability of new VM bugs. Additionally, while comparisons between
different JVMs are already problematic, the performance difference caused by different Blackhole
modes can be very significant. Please make sure you use the consistent Blackhole mode for comparisons.

Benchmark                                               (eos)  Mode  Cnt       Score       Error  Units
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   67718.081 ± 15336.876  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  110734.213 ± 44411.103  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3    9783.471 ±  3130.529  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3    9892.542 ±  1638.631  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   11089.772 ±  6431.960  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   15770.929 ±  1687.459  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   23535.943 ±  4000.995  ms/op

Benchmark result is saved to /home/runner/work/_temp/current-long-running-benchmarks.json

```


## baseline-tests-exit-code.txt

```text
1

```


## baseline-test-failures.txt

```text
com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[22] [error] debutanizer/DIRECT_SUBSTITUTION: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: DIRECT_SUBSTITUTION Last solver used: DIRECT_SUBSTITUTION Solve status: FALLBACK_PRODUCTS Solve

```


## baseline-tests.log

```text
$ mvn surefire:test -Dneqsim.version=3.29.0
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------< com.equinor.neqsim:neqsim-benchmark >-----------------
[INFO] Building JMH benchmark sample: Java 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- surefire:3.5.2:test (default-cli) @ neqsim-benchmark ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.810 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 2639 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=1.9984014e-14, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.649 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 261433 ms
=== ProcessModel Convergence Summary ===
Converged: YES
Iterations: 59 / 150
Boundary streams tracked: 26
Boundary values converged: YES
All process areas solved: YES

Final Errors (relative):
  Flow rate:    9.78e-04 (tolerance: 1.00e-03) OK [worst: expander process B::NGL pre flash separator -> gasOutStream]
  Temperature:  2.13e-05 (tolerance: 1.00e-03) OK [worst: compressor process B::TEE-104 -> Split Stream_0]
  Pressure:     1.08e-04 (tolerance: 1.00e-03) OK [worst: compressor process B::TEE-104 -> Split Stream_0]
  Flow filters: absolute tolerance 36.9 kg/hr, boundary floor 36.9 kg/hr
  Auto-tuning:  auto-tuned to a plant feed rate of 3.693e+07 kg/hr: boundary floor 36.9 kg/hr, absolute flow tolerance 36.9 kg/hr, low-flow bypass 36.9 kg/hr on 131 unit(s), recycle flow tolerance on 6 loop(s), adaptive acceleration on 6 loop(s)
  Auto-accuracy: no tolerance given - using the engineering default 1.0e-03 relative on flow, temperature and pressure
  Mass closure:  recycle tear mass closure 0.00 of feed (tolerance 0.00100) - every active recycle tear closes Unit-level closure 1.99e-05 of feed is within the same tolerance.

Process Status:
  well and manifold process     : SOLVED
  separation train A            : SOLVED
  separation train B            : SOLVED
  expander process A            : SOLVED
  expander process B            : SOLVED
  compressor process A          : SOLVED
  compressor process B          : SOLVED
  export and utilities          : SOLVED (3 unit(s) bypassed on low flow)

feed 5489240.1, gas 264558.9 + 377858.7, oil 1995395.0 + 2850659.6, water 0.0 kg/hr
1st stage gas A 5.309 MSm3/d, export gas 19.437 MSm3/d, KA27841 A 100.3 bara, pipeline outlet 78.9 bara
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 261.4 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[ERROR] Tests run: 36, Failures: 0, Errors: 1, Skipped: 0, Time elapsed: 414.1 s <<< FAILURE! -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[ERROR] com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[22] -- Time elapsed: 15.60 s <<< ERROR!
java.lang.IllegalStateException: 
debutanizer/DIRECT_SUBSTITUTION: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: DIRECT_SUBSTITUTION
  Last solver used: DIRECT_SUBSTITUTION
  Solve status: FALLBACK_PRODUCTS
  Solve status reason: Public products were generated from guarded fallback flash products
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 15.579523658 s
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual -0.5307361845834218 
    temperature: 0.9025744356735643 K (tolerance 0.1)
    applied temperature step: 0.4512872178367857 K
    internal flow change per sweep: 3.159142063578031 of total feed (tolerance 0.0125, growth 0.10885741388755449, growth ratio Infinity, accumulating=true)
    mass: 2.895692360120301E-16 (tolerance 0.2)
    energy: 3.815374989605379E-9 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.5307361845834218 (tolerance 1.0, enforced=false)
      material: 0.3856477788156848, equilibrium: 1.0998535415691091E-11, summation: 2.220446049250313E-16, energy: 1.907687498441961E-9, product draw: 0.0, specification: 0.5307361845834218
      per-tray material imbalance: 0.21914732975296478 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (3.16 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.21914732975296478, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
    - Inspect the residual above the tolerance: temperature usually points to tray/specification oscillation, while mass residual points to stream wiring or divergent internal L/V traffic.

	at com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.runColumn(DistillationSolverBenchmark.java:159)
	at com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(DistillationSolverBenchmarkTest.java:33)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:179)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.Spliterators$ArraySpliterator.forEachRemaining(Spliterators.java:1024)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:596)
	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:276)
	at java.base/java.util.Spliterators$ArraySpliterator.forEachRemaining(Spliterators.java:1024)
	at java.base/java.util.stream.Streams$ConcatSpliterator.forEachRemaining(Streams.java:735)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:596)
	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:276)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.Spliterators$ArraySpliterator.forEachRemaining(Spliterators.java:1024)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:596)
	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:276)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1708)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:596)
	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:276)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1708)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:596)
	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:276)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1708)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:596)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)

[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.024 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (180 ms)
tpPropertyGrid[small]                                          103.077  (104 ms)
separationControlTransient[small]                              158.784  (748 ms)
processSimulationSweep[SRK, small]                             380.828  (680 ms)
processSimulationSweep[PR, small]                              382.559  (670 ms)
processSurrogateDataset[small]                                 1419.23  (1597 ms)
twoFluidTransient[small]                                       688.187  (254 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 5.131 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (2 ms)
tpFlashWellFluidSrk                                            83.6406  (13 ms)
tpFlashWellFluidPr                                             83.6541  (12 ms)
tpFlashWellFluidWithProperties                                 5445.37  (17 ms)
phAndPsFlashWellFluid                                          2459.22  (25 ms)
Dec 03, 2026 1:39:54 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 1:39:54 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (181 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (56 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (117 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (20 ms)
saturationPointsWellFluid                                      1601.32  (89 ms)
singlePhaseGasPipelineSteadyState                              121.629  (441 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (844 ms)
levenbergMarquardtAntoine                                      1837.31  (6 ms)
levenbergMarquardtDoubleExponential                            5.57177  (3 ms)
dataReconciliation[20]                                         7.89841  (0 ms)
dataReconciliation[100]                                        37.0132  (6 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.262 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.610 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Errors: 
[ERROR]   DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass:33 » IllegalState debutanizer/DIRECT_SUBSTITUTION: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: DIRECT_SUBSTITUTION
  Last solver used: DIRECT_SUBSTITUTION
  Solve status: FALLBACK_PRODUCTS
  Solve status reason: Public products were generated from guarded fallback flash products
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 15.579523658 s
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual -0.5307361845834218 
    temperature: 0.9025744356735643 K (tolerance 0.1)
    applied temperature step: 0.4512872178367857 K
    internal flow change per sweep: 3.159142063578031 of total feed (tolerance 0.0125, growth 0.10885741388755449, growth ratio Infinity, accumulating=true)
    mass: 2.895692360120301E-16 (tolerance 0.2)
    energy: 3.815374989605379E-9 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.5307361845834218 (tolerance 1.0, enforced=false)
      material: 0.3856477788156848, equilibrium: 1.0998535415691091E-11, summation: 2.220446049250313E-16, energy: 1.907687498441961E-9, product draw: 0.0, specification: 0.5307361845834218
      per-tray material imbalance: 0.21914732975296478 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (3.16 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.21914732975296478, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
    - Inspect the residual above the tolerance: temperature usually points to tray/specification oscillation, while mass residual points to stream wiring or divergent internal L/V traffic.

[INFO] 
[ERROR] Tests run: 54, Failures: 0, Errors: 1, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  11:31 min
[INFO] Finished at: 2026-12-03T13:39:56Z
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-cli) on project neqsim-benchmark: 
[ERROR] 
[ERROR] See /home/runner/work/_temp/benchmark-project/target/surefire-reports for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException

```


## current-tests-exit-code.txt

```text
0

```


## current-test-failures.txt

```text

```


## current-tests.log

```text
$ mvn surefire:test -Dneqsim.version=3.30.0
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------< com.equinor.neqsim:neqsim-benchmark >-----------------
[INFO] Building JMH benchmark sample: Java 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- surefire:3.5.2:test (default-cli) @ neqsim-benchmark ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.017 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 2147 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=0.0000000, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.151 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 38770 ms
=== ProcessModel Convergence Summary ===
Converged: YES
Iterations: 59 / 150
Boundary streams tracked: 26
Boundary values converged: YES
All process areas solved: YES

Final Errors (relative):
  Flow rate:    9.78e-04 (tolerance: 1.00e-03) OK [worst: expander process B::NGL pre flash separator -> gasOutStream]
  Temperature:  2.13e-05 (tolerance: 1.00e-03) OK [worst: compressor process B::TEE-104 -> Split Stream_0]
  Pressure:     1.08e-04 (tolerance: 1.00e-03) OK [worst: compressor process B::TEE-104 -> Split Stream_0]
  Flow filters: absolute tolerance 36.9 kg/hr, boundary floor 36.9 kg/hr
  Auto-tuning:  auto-tuned to a plant feed rate of 3.693e+07 kg/hr: boundary floor 36.9 kg/hr, absolute flow tolerance 36.9 kg/hr, low-flow bypass 36.9 kg/hr on 131 unit(s), recycle flow tolerance on 6 loop(s), adaptive acceleration on 6 loop(s)
  Auto-accuracy: no tolerance given - using the engineering default 1.0e-03 relative on flow, temperature and pressure
  Mass closure:  recycle tear mass closure 0.00 of feed (tolerance 0.00100) - every active recycle tear closes Unit-level closure 1.99e-05 of feed is within the same tolerance.

Process Status:
  well and manifold process     : SOLVED
  separation train A            : SOLVED
  separation train B            : SOLVED
  expander process A            : SOLVED
  expander process B            : SOLVED
  compressor process A          : SOLVED
  compressor process B          : SOLVED
  export and utilities          : SOLVED (3 unit(s) bypassed on low flow)

feed 5489240.1, gas 264558.9 + 377858.7, oil 1995395.1 + 2850659.7, water 0.0 kg/hr
1st stage gas A 5.309 MSm3/d, export gas 19.437 MSm3/d, KA27841 A 100.3 bara, pipeline outlet 78.9 bara
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 38.78 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 13.51 s -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.032 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (282 ms)
tpPropertyGrid[small]                                          103.077  (169 ms)
separationControlTransient[small]                              158.826  (1555 ms)
processSimulationSweep[SRK, small]                             380.828  (922 ms)
processSimulationSweep[PR, small]                              382.559  (1001 ms)
processSurrogateDataset[small]                                 1419.23  (2337 ms)
twoFluidTransient[small]                                       685.784  (263 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 7.590 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (1 ms)
tpFlashWellFluidSrk                                            83.6406  (14 ms)
tpFlashWellFluidPr                                             83.6541  (16 ms)
tpFlashWellFluidWithProperties                                 5445.37  (20 ms)
phAndPsFlashWellFluid                                          2459.22  (31 ms)
Dec 03, 2026 3:21:52 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 3:21:52 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (138 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (58 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (175 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (32 ms)
saturationPointsWellFluid                                      1601.32  (126 ms)
singlePhaseGasPipelineSteadyState                              121.599  (478 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (892 ms)
levenbergMarquardtAntoine                                      1837.31  (6 ms)
levenbergMarquardtDoubleExponential                            5.57177  (3 ms)
dataReconciliation[20]                                         7.89841  (0 ms)
dataReconciliation[100]                                        37.0132  (6 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.444 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.673 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 54, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:09 min
[INFO] Finished at: 2026-12-03T15:21:55Z
[INFO] ------------------------------------------------------------------------

```


## benchmark-timing-summary.md

```text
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

Largest changes (up to 10). Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| longrun.DynamicProcessBenchmark.separationControlTransient | 29346.4 | 67718.1 | +130.75% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 91011.1 | 22.4939 | -99.98% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 44061 | 111.816 | -99.75% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NEWTON) | 49305.6 | 267.429 | -99.46% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MATRIX_INSIDE_OUT) | 49208 | 287.878 | -99.41% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=INSIDE_OUT) | 47421.6 | 281.983 | -99.41% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 1369.06 | 16.898 | -98.77% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 454.548 | 21.8467 | -95.19% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 1152.27 | 57.3689 | -95.02% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 1680.02 | 95.4543 | -94.32% | Separate CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

**Incomplete comparison: some benchmarks did not produce results.**
1 benchmark/parameter cases could not be matched across versions.
**Incomplete comparison: JMH reported individual benchmark failures. See the run logs.**
Benchmark comparison failed or is incomplete. See the build and JMH logs for details.

```
