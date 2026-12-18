# NeqSim 3.31.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.30.0 |
| Current | 3.31.0 |
| Source commit | `4875b78670b7be8d6a5f0d9c221e21057f92a980` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/50255787455) |
| Status | complete |


## benchmark-revision.json

```text
{
  "number": 20,
  "label": "B20-89e933a40a69",
  "fingerprint": "89e933a40a69eb3d27bec86557233fa124f224608dde7873c686bab5c638449f",
  "source_commit": "4875b78670b7be8d6a5f0d9c221e21057f92a980",
  "updated_at": "2026-12-14",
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
    "src/main/java/com/equinor/neqsim/benchmark/process/LargeProcessSteadyStateBenchmark.java": "472298182c68cc3fee95490e6683827584c425d7adfa897813bea71cb4e282e9",
    "src/main/java/com/equinor/neqsim/benchmark/process/OilGasPlatformModel.java": "0a0f4df4c9dd8a00bb43a6ead7a9d8edec2ee337e1e05c21672ed09a0eda7b78",
    "src/main/java/com/equinor/neqsim/benchmark/process/TEGprocess.java": "2e3be31a0adf16c5f7ae5c6854babfd8df641e2e9d241ef8467ff16e1de35602",
    "src/main/java/com/equinor/neqsim/benchmark/thermo/InterfacialTensionBenchmark.java": "8774baa0bf170ed6646a4f67b67cb9d9259b8b765202417a6f16bd0892b3d669",
    "src/main/java/com/equinor/neqsim/benchmark/thermo/PhaseEnvelopeBenchmark.java": "494158691668416716f2e14808f83f0e4bd8b250469c55b2c9d898eee1309564",
    "src/main/java/com/equinor/neqsim/benchmark/util/BenchmarkFluids.java": "87ea44ebc643643e5acffedeadb95d6bba553daaed4a026d076f38646c77fdb0",
    "src/main/resources/fluids/platform_feed.e300": "32f4eb0253f888fa2c96a36fe76d26e085dda3308d5a80b11ce9899993aceb7b"
  },
  "changes": {
    "added": [],
    "modified": [
      "src/main/java/com/equinor/neqsim/benchmark/thermo/PhaseEnvelopeBenchmark.java"
    ],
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
OS name: "linux", version: "7.0.0-1024-azure", arch: "amd64", family: "unix"
Linux runnervmee2he 7.0.0-1024-azure #25-Ubuntu SMP PREEMPT Wed Dec  2 14:21:04 UTC 2026 x86_64 GNU/Linux
Architecture:                            x86_64
CPU op-mode(s):                          32-bit, 64-bit
Address sizes:                           48 bits physical, 57 bits virtual
Byte Order:                              Little Endian
CPU(s):                                  4
On-line CPU(s) list:                     0-3
Vendor ID:                               GenuineIntel
Model name:                              INTEL(R) XEON(R) PLATINUM 8573C
CPU family:                              6
Model:                                   207
Thread(s) per core:                      2
Core(s) per socket:                      2
Socket(s):                               1
Stepping:                                2
CPU(s) scaling MHz:                      130%
CPU max MHz:                             2300.0000
CPU min MHz:                             800.0000
BogoMIPS:                                4600.00
Flags:                                   fpu vme de pse tsc msr pae mce cx8 apic sep mtrr pge mca cmov pat pse36 clflush mmx fxsr sse sse2 ss ht syscall nx pdpe1gb rdtscp lm constant_tsc rep_good nopl xtopology tsc_reliable nonstop_tsc cpuid aperfmperf tsc_known_freq pni pclmulqdq vmx ssse3 fma cx16 pcid sse4_1 sse4_2 x2apic movbe popcnt tsc_deadline_timer aes xsave avx f16c rdrand hypervisor lahf_lm abm 3dnowprefetch tpr_shadow ept vpid fsgsbase tsc_adjust bmi1 hle avx2 smep bmi2 erms invpcid rtm avx512f avx512dq rdseed adx smap avx512ifma clflushopt clwb avx512cd sha_ni avx512bw avx512vl xsaveopt xsavec xgetbv1 xsaves vnmi avx512vbmi umip avx512_vbmi2 gfni vaes vpclmulqdq avx512_vnni avx512_bitalg avx512_vpopcntdq la57 rdpid fsrm arch_capabilities
Virtualization:                          VT-x
Hypervisor vendor:                       Microsoft
Virtualization type:                     full
L1d cache:                               96 KiB (2 instances)
L1i cache:                               64 KiB (2 instances)
L2 cache:                                4 MiB (2 instances)
L3 cache:                                260 MiB (1 instance)
NUMA node(s):                            1
NUMA node0 CPU(s):                       0-3
Vulnerability Gather data sampling:      Not affected
Vulnerability Ghostwrite:                Not affected
Vulnerability Indirect target selection: Mitigation; Aligned branch/return thunks
Vulnerability Itlb multihit:             Not affected
Vulnerability L1tf:                      Not affected
Vulnerability Mds:                       Not affected
Vulnerability Meltdown:                  Not affected
Vulnerability Mmio stale data:           Not affected
Vulnerability Old microcode:             Not affected
Vulnerability Reg file data sampling:    Not affected
Vulnerability Retbleed:                  Vulnerable
Vulnerability Spec rstack overflow:      Not affected
Vulnerability Spec store bypass:         Vulnerable
Vulnerability Spectre v1:                Mitigation; usercopy/swapgs barriers and __user pointer sanitization
Vulnerability Spectre v2:                Mitigation; Retpolines; STIBP disabled; RSB filling; PBRSB-eIBRS Not affected; BHI Retpoline
Vulnerability Srbds:                     Not affected
Vulnerability Tsa:                       Not affected
Vulnerability Tsx async abort:           Vulnerable: Clear CPU buffers attempted, no microcode; SMT Host state unknown
Vulnerability Vmscape:                   Not affected

```


## benchmark-build-summary.md

```text
## Maven Build Results

| Variant | NeqSim | Maven build |
| --- | --- | --- |
| baseline | 3.30.0 | passed |
| current | 3.31.0 | passed |

```


## baseline-artifact.json

```text
{
  "requested_version": "3.30.0",
  "version": "3.30.0",
  "jar": "/home/runner/.m2/repository/com/equinor/neqsim/neqsim/3.30.0/neqsim-3.30.0.jar",
  "source": "embedded Maven pom.properties"
}

```


## current-artifact.json

```text
{
  "requested_version": "3.31.0",
  "version": "3.31.0",
  "jar": "/home/runner/.m2/repository/com/equinor/neqsim/neqsim/3.31.0/neqsim-3.31.0.jar",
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
[INFO] Total time:  10.008 s
[INFO] Finished at: 2026-12-18T08:20:26Z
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
[INFO] 
[INFO] --- resources:3.4.0:resources (default-resources) @ neqsim-benchmark ---
[INFO] Copying 1 resource from src/main/resources to target/classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ neqsim-benchmark ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 22 source files with javac [debug release 17] to target/classes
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
[INFO] Total time:  16.330 s
[INFO] Finished at: 2026-12-18T08:20:44Z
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
# Warmup Iteration   1: 23.974 ms/op
# Warmup Iteration   2: 17.650 ms/op
Iteration   1: 17.153 ms/op
Iteration   2: 16.833 ms/op
Iteration   3: 16.900 ms/op

# Run progress: 0.69% complete, ETA 00:28:33
# Fork: 2 of 2
# Warmup Iteration   1: 22.757 ms/op
# Warmup Iteration   2: 17.427 ms/op
Iteration   1: 17.279 ms/op
Iteration   2: 17.123 ms/op
Iteration   3: 16.995 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  17.047 ±(99.9%) 0.471 ms/op [Average]
  (min, avg, max) = (16.833, 17.047, 17.279), stdev = 0.168
  CI (99.9%): [16.576, 17.518] (assumes normal distribution)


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

# Run progress: 1.39% complete, ETA 00:28:13
# Fork: 1 of 2
# Warmup Iteration   1: 1.902 ms/op
# Warmup Iteration   2: 1.093 ms/op
Iteration   1: 1.084 ms/op
Iteration   2: 1.064 ms/op
Iteration   3: 1.083 ms/op

# Run progress: 2.08% complete, ETA 00:28:05
# Fork: 2 of 2
# Warmup Iteration   1: 1.714 ms/op
# Warmup Iteration   2: 1.101 ms/op
Iteration   1: 1.092 ms/op
Iteration   2: 1.076 ms/op
Iteration   3: 1.068 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  1.078 ±(99.9%) 0.030 ms/op [Average]
  (min, avg, max) = (1.064, 1.078, 1.092), stdev = 0.011
  CI (99.9%): [1.048, 1.107] (assumes normal distribution)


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

# Run progress: 2.78% complete, ETA 00:27:48
# Fork: 1 of 2
# Warmup Iteration   1: 12.365 ms/op
# Warmup Iteration   2: 7.802 ms/op
Iteration   1: 7.235 ms/op
Iteration   2: 7.138 ms/op
Iteration   3: 7.095 ms/op

# Run progress: 3.47% complete, ETA 00:27:39
# Fork: 2 of 2
# Warmup Iteration   1: 12.321 ms/op
# Warmup Iteration   2: 8.880 ms/op
Iteration   1: 7.202 ms/op
Iteration   2: 7.141 ms/op
Iteration   3: 7.115 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  7.154 ±(99.9%) 0.150 ms/op [Average]
  (min, avg, max) = (7.095, 7.154, 7.235), stdev = 0.054
  CI (99.9%): [7.004, 7.305] (assumes normal distribution)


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

# Run progress: 4.17% complete, ETA 00:27:28
# Fork: 1 of 2
# Warmup Iteration   1: 16.013 ms/op
# Warmup Iteration   2: 7.608 ms/op
Iteration   1: 7.476 ms/op
Iteration   2: 7.368 ms/op
Iteration   3: 7.333 ms/op

# Run progress: 4.86% complete, ETA 00:27:15
# Fork: 2 of 2
# Warmup Iteration   1: 15.781 ms/op
# Warmup Iteration   2: 7.727 ms/op
Iteration   1: 7.401 ms/op
Iteration   2: 7.307 ms/op
Iteration   3: 7.415 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  7.383 ±(99.9%) 0.170 ms/op [Average]
  (min, avg, max) = (7.307, 7.383, 7.476), stdev = 0.061
  CI (99.9%): [7.213, 7.553] (assumes normal distribution)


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

# Run progress: 5.56% complete, ETA 00:27:05
# Fork: 1 of 2
# Warmup Iteration   1: 26.759 ms/op
# Warmup Iteration   2: 12.717 ms/op
Iteration   1: 12.312 ms/op
Iteration   2: 12.106 ms/op
Iteration   3: 12.200 ms/op

# Run progress: 6.25% complete, ETA 00:26:54
# Fork: 2 of 2
# Warmup Iteration   1: 27.677 ms/op
# Warmup Iteration   2: 13.743 ms/op
Iteration   1: 12.640 ms/op
Iteration   2: 12.466 ms/op
Iteration   3: 12.408 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  12.355 ±(99.9%) 0.538 ms/op [Average]
  (min, avg, max) = (12.106, 12.355, 12.640), stdev = 0.192
  CI (99.9%): [11.817, 12.894] (assumes normal distribution)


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

# Run progress: 6.94% complete, ETA 00:26:43
# Fork: 1 of 2
# Warmup Iteration   1: 1269.588 ms/op
# Warmup Iteration   2: 458.442 ms/op
Iteration   1: 438.416 ms/op
Iteration   2: 395.358 ms/op
Iteration   3: 387.342 ms/op

# Run progress: 7.64% complete, ETA 00:26:31
# Fork: 2 of 2
# Warmup Iteration   1: 2028.014 ms/op
# Warmup Iteration   2: 534.142 ms/op
Iteration   1: 420.552 ms/op
Iteration   2: 407.490 ms/op
Iteration   3: 394.651 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  407.302 ±(99.9%) 53.863 ms/op [Average]
  (min, avg, max) = (387.342, 407.302, 438.416), stdev = 19.208
  CI (99.9%): [353.438, 461.165] (assumes normal distribution)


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

# Run progress: 8.33% complete, ETA 00:26:08
# Fork: 1 of 2
# Warmup Iteration   1: 2785.709 ms/op
# Warmup Iteration   2: 1040.421 ms/op
Iteration   1: 861.250 ms/op
Iteration   2: 839.585 ms/op
Iteration   3: 835.557 ms/op

# Run progress: 9.03% complete, ETA 00:26:04
# Fork: 2 of 2
# Warmup Iteration   1: 2636.877 ms/op
# Warmup Iteration   2: 969.098 ms/op
Iteration   1: 877.936 ms/op
Iteration   2: 842.841 ms/op
Iteration   3: 819.776 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  846.158 ±(99.9%) 57.472 ms/op [Average]
  (min, avg, max) = (819.776, 846.158, 877.936), stdev = 20.495
  CI (99.9%): [788.686, 903.629] (assumes normal distribution)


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

# Run progress: 9.72% complete, ETA 00:26:06
# Fork: 1 of 2
# Warmup Iteration   1: 1116.229 ms/op
# Warmup Iteration   2: 500.785 ms/op
Iteration   1: 482.097 ms/op
Iteration   2: 472.259 ms/op
Iteration   3: 474.315 ms/op

# Run progress: 10.42% complete, ETA 00:25:50
# Fork: 2 of 2
# Warmup Iteration   1: 1097.569 ms/op
# Warmup Iteration   2: 500.923 ms/op
Iteration   1: 480.305 ms/op
Iteration   2: 477.375 ms/op
Iteration   3: 473.743 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  476.682 ±(99.9%) 10.985 ms/op [Average]
  (min, avg, max) = (472.259, 476.682, 482.097), stdev = 3.917
  CI (99.9%): [465.697, 487.667] (assumes normal distribution)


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

# Run progress: 11.11% complete, ETA 00:25:35
# Fork: 1 of 2
# Warmup Iteration   1: 2411.657 ms/op
# Warmup Iteration   2: 1084.334 ms/op
Iteration   1: 1087.025 ms/op
Iteration   2: 1027.209 ms/op
Iteration   3: 1051.723 ms/op

# Run progress: 11.81% complete, ETA 00:25:17
# Fork: 2 of 2
# Warmup Iteration   1: 2299.728 ms/op
# Warmup Iteration   2: 1138.080 ms/op
Iteration   1: 1074.244 ms/op
Iteration   2: 1043.446 ms/op
Iteration   3: 1052.095 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  1055.957 ±(99.9%) 60.344 ms/op [Average]
  (min, avg, max) = (1027.209, 1055.957, 1087.025), stdev = 21.519
  CI (99.9%): [995.613, 1116.301] (assumes normal distribution)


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

# Run progress: 12.50% complete, ETA 00:24:59
# Fork: 1 of 2
# Warmup Iteration   1: 0.157 ms/op
# Warmup Iteration   2: 0.107 ms/op
Iteration   1: 0.107 ms/op
Iteration   2: 0.107 ms/op
Iteration   3: 0.106 ms/op

# Run progress: 13.19% complete, ETA 00:24:37
# Fork: 2 of 2
# Warmup Iteration   1: 0.163 ms/op
# Warmup Iteration   2: 0.107 ms/op
Iteration   1: 0.107 ms/op
Iteration   2: 0.107 ms/op
Iteration   3: 0.106 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.107 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.106, 0.107, 0.107), stdev = 0.001
  CI (99.9%): [0.106, 0.107] (assumes normal distribution)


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

# Run progress: 13.89% complete, ETA 00:24:15
# Fork: 1 of 2
# Warmup Iteration   1: 11.414 ms/op
# Warmup Iteration   2: 8.590 ms/op
Iteration   1: 8.544 ms/op
Iteration   2: 8.514 ms/op
Iteration   3: 8.511 ms/op

# Run progress: 14.58% complete, ETA 00:23:55
# Fork: 2 of 2
# Warmup Iteration   1: 11.265 ms/op
# Warmup Iteration   2: 8.563 ms/op
Iteration   1: 8.532 ms/op
Iteration   2: 8.528 ms/op
Iteration   3: 8.498 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  8.521 ±(99.9%) 0.047 ms/op [Average]
  (min, avg, max) = (8.498, 8.521, 8.544), stdev = 0.017
  CI (99.9%): [8.474, 8.568] (assumes normal distribution)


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

# Run progress: 15.28% complete, ETA 00:23:35
# Fork: 1 of 2
# Warmup Iteration   1: 1.054 ms/op
# Warmup Iteration   2: 0.775 ms/op
Iteration   1: 0.762 ms/op
Iteration   2: 0.758 ms/op
Iteration   3: 0.758 ms/op

# Run progress: 15.97% complete, ETA 00:23:17
# Fork: 2 of 2
# Warmup Iteration   1: 1.059 ms/op
# Warmup Iteration   2: 0.769 ms/op
Iteration   1: 0.759 ms/op
Iteration   2: 0.757 ms/op
Iteration   3: 0.786 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.763 ±(99.9%) 0.032 ms/op [Average]
  (min, avg, max) = (0.757, 0.763, 0.786), stdev = 0.011
  CI (99.9%): [0.731, 0.795] (assumes normal distribution)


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

# Run progress: 16.67% complete, ETA 00:22:59
# Fork: 1 of 2
# Warmup Iteration   1: 2.499 ms/op
# Warmup Iteration   2: 1.843 ms/op
Iteration   1: 1.833 ms/op
Iteration   2: 1.827 ms/op
Iteration   3: 1.824 ms/op

# Run progress: 17.36% complete, ETA 00:22:41
# Fork: 2 of 2
# Warmup Iteration   1: 2.475 ms/op
# Warmup Iteration   2: 1.866 ms/op
Iteration   1: 1.850 ms/op
Iteration   2: 1.857 ms/op
Iteration   3: 1.858 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  1.842 ±(99.9%) 0.043 ms/op [Average]
  (min, avg, max) = (1.824, 1.842, 1.858), stdev = 0.015
  CI (99.9%): [1.799, 1.884] (assumes normal distribution)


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

# Run progress: 18.06% complete, ETA 00:22:24
# Fork: 1 of 2
# Warmup Iteration   1: 168.862 ms/op
# Warmup Iteration   2: 41.693 ms/op
Iteration   1: 21.358 ms/op
Iteration   2: 19.437 ms/op
Iteration   3: 18.534 ms/op

# Run progress: 18.75% complete, ETA 00:22:08
# Fork: 2 of 2
# Warmup Iteration   1: 154.354 ms/op
# Warmup Iteration   2: 27.290 ms/op
Iteration   1: 24.641 ms/op
Iteration   2: 32.267 ms/op
Iteration   3: 20.794 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  22.839 ±(99.9%) 14.222 ms/op [Average]
  (min, avg, max) = (18.534, 22.839, 32.267), stdev = 5.072
  CI (99.9%): [8.616, 37.061] (assumes normal distribution)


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

# Run progress: 19.44% complete, ETA 00:21:53
# Fork: 1 of 2
# Warmup Iteration   1: 1184.727 ms/op
# Warmup Iteration   2: 308.578 ms/op
Iteration   1: 268.437 ms/op
Iteration   2: 236.911 ms/op
Iteration   3: 226.451 ms/op

# Run progress: 20.14% complete, ETA 00:21:40
# Fork: 2 of 2
# Warmup Iteration   1: 1220.208 ms/op
# Warmup Iteration   2: 318.840 ms/op
Iteration   1: 255.801 ms/op
Iteration   2: 231.283 ms/op
Iteration   3: 235.931 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  242.469 ±(99.9%) 45.345 ms/op [Average]
  (min, avg, max) = (226.451, 242.469, 268.437), stdev = 16.170
  CI (99.9%): [197.124, 287.814] (assumes normal distribution)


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

# Run progress: 20.83% complete, ETA 00:21:30
# Fork: 1 of 2
# Warmup Iteration   1: 2215.152 ms/op
# Warmup Iteration   2: 587.243 ms/op
Iteration   1: 419.437 ms/op
Iteration   2: 379.104 ms/op
Iteration   3: 380.560 ms/op

# Run progress: 21.53% complete, ETA 00:21:19
# Fork: 2 of 2
# Warmup Iteration   1: 2240.002 ms/op
# Warmup Iteration   2: 562.815 ms/op
Iteration   1: 424.639 ms/op
Iteration   2: 402.996 ms/op
Iteration   3: 377.512 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  397.375 ±(99.9%) 59.786 ms/op [Average]
  (min, avg, max) = (377.512, 397.375, 424.639), stdev = 21.320
  CI (99.9%): [337.589, 457.161] (assumes normal distribution)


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

# Run progress: 22.22% complete, ETA 00:21:07
# Fork: 1 of 2
# Warmup Iteration   1: 2070.648 ms/op
# Warmup Iteration   2: 557.438 ms/op
Iteration   1: 431.350 ms/op
Iteration   2: 383.099 ms/op
Iteration   3: 383.975 ms/op

# Run progress: 22.92% complete, ETA 00:20:56
# Fork: 2 of 2
# Warmup Iteration   1: 2285.030 ms/op
# Warmup Iteration   2: 601.214 ms/op
Iteration   1: 419.131 ms/op
Iteration   2: 389.821 ms/op
Iteration   3: 378.207 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  397.597 ±(99.9%) 61.885 ms/op [Average]
  (min, avg, max) = (378.207, 397.597, 431.350), stdev = 22.069
  CI (99.9%): [335.712, 459.483] (assumes normal distribution)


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

# Run progress: 23.61% complete, ETA 00:20:45
# Fork: 1 of 2
# Warmup Iteration   1: 2098.940 ms/op
# Warmup Iteration   2: 503.779 ms/op
Iteration   1: 357.975 ms/op
Iteration   2: 319.733 ms/op
Iteration   3: 335.316 ms/op

# Run progress: 24.31% complete, ETA 00:20:33
# Fork: 2 of 2
# Warmup Iteration   1: 2064.899 ms/op
# Warmup Iteration   2: 435.613 ms/op
Iteration   1: 334.231 ms/op
Iteration   2: 330.630 ms/op
Iteration   3: 320.125 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  333.001 ±(99.9%) 39.219 ms/op [Average]
  (min, avg, max) = (319.733, 333.001, 357.975), stdev = 13.986
  CI (99.9%): [293.782, 372.221] (assumes normal distribution)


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

# Run progress: 25.00% complete, ETA 00:20:21
# Fork: 1 of 2
# Warmup Iteration   1: 2697.973 ms/op
# Warmup Iteration   2: 798.765 ms/op
Iteration   1: 634.102 ms/op
Iteration   2: 554.824 ms/op
Iteration   3: 563.136 ms/op

# Run progress: 25.69% complete, ETA 00:20:13
# Fork: 2 of 2
# Warmup Iteration   1: 2486.236 ms/op
# Warmup Iteration   2: 792.058 ms/op
Iteration   1: 684.061 ms/op
Iteration   2: 588.046 ms/op
Iteration   3: 523.269 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  591.240 ±(99.9%) 164.466 ms/op [Average]
  (min, avg, max) = (523.269, 591.240, 684.061), stdev = 58.650
  CI (99.9%): [426.774, 755.706] (assumes normal distribution)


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

# Run progress: 26.39% complete, ETA 00:20:03
# Fork: 1 of 2
# Warmup Iteration   1: 2088.258 ms/op
# Warmup Iteration   2: 516.018 ms/op
Iteration   1: 405.498 ms/op
Iteration   2: 395.647 ms/op
Iteration   3: 389.223 ms/op

# Run progress: 27.08% complete, ETA 00:19:51
# Fork: 2 of 2
# Warmup Iteration   1: 2146.078 ms/op
# Warmup Iteration   2: 551.739 ms/op
Iteration   1: 432.038 ms/op
Iteration   2: 385.659 ms/op
Iteration   3: 380.814 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  398.146 ±(99.9%) 52.385 ms/op [Average]
  (min, avg, max) = (380.814, 398.146, 432.038), stdev = 18.681
  CI (99.9%): [345.761, 450.531] (assumes normal distribution)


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

# Run progress: 27.78% complete, ETA 00:19:39
# Fork: 1 of 2
# Warmup Iteration   1: 2258.489 ms/op
# Warmup Iteration   2: 451.835 ms/op
Iteration   1: 326.559 ms/op
Iteration   2: 304.530 ms/op
Iteration   3: 315.517 ms/op

# Run progress: 28.47% complete, ETA 00:19:28
# Fork: 2 of 2
# Warmup Iteration   1: 2151.704 ms/op
# Warmup Iteration   2: 506.633 ms/op
Iteration   1: 331.478 ms/op
Iteration   2: 310.644 ms/op
Iteration   3: 305.871 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  315.766 ±(99.9%) 31.070 ms/op [Average]
  (min, avg, max) = (304.530, 315.766, 331.478), stdev = 11.080
  CI (99.9%): [284.697, 346.836] (assumes normal distribution)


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

# Run progress: 29.17% complete, ETA 00:19:16
# Fork: 1 of 2
# Warmup Iteration   1: 2890.353 ms/op
# Warmup Iteration   2: 910.777 ms/op
Iteration   1: 771.137 ms/op
Iteration   2: 771.172 ms/op
Iteration   3: 735.624 ms/op

# Run progress: 29.86% complete, ETA 00:19:08
# Fork: 2 of 2
# Warmup Iteration   1: 2670.487 ms/op
# Warmup Iteration   2: 1120.523 ms/op
Iteration   1: 797.806 ms/op
Iteration   2: 753.181 ms/op
Iteration   3: 742.376 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  761.883 ±(99.9%) 64.045 ms/op [Average]
  (min, avg, max) = (735.624, 761.883, 797.806), stdev = 22.839
  CI (99.9%): [697.837, 825.928] (assumes normal distribution)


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

# Run progress: 30.56% complete, ETA 00:18:58
# Fork: 1 of 2
# Warmup Iteration   1: 3183.425 ms/op
# Warmup Iteration   2: 1119.529 ms/op
Iteration   1: 1035.746 ms/op
Iteration   2: 951.406 ms/op
Iteration   3: 936.195 ms/op

# Run progress: 31.25% complete, ETA 00:18:51
# Fork: 2 of 2
# Warmup Iteration   1: 2844.966 ms/op
# Warmup Iteration   2: 1138.155 ms/op
Iteration   1: 1019.895 ms/op
Iteration   2: 963.358 ms/op
Iteration   3: 929.634 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  972.706 ±(99.9%) 124.968 ms/op [Average]
  (min, avg, max) = (929.634, 972.706, 1035.746), stdev = 44.565
  CI (99.9%): [847.737, 1097.674] (assumes normal distribution)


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

# Run progress: 31.94% complete, ETA 00:18:44
# Fork: 1 of 2
# Warmup Iteration   1: 2770.253 ms/op
# Warmup Iteration   2: 1195.708 ms/op
Iteration   1: 1026.276 ms/op
Iteration   2: 963.969 ms/op
Iteration   3: 917.441 ms/op

# Run progress: 32.64% complete, ETA 00:18:36
# Fork: 2 of 2
# Warmup Iteration   1: 2981.982 ms/op
# Warmup Iteration   2: 1194.233 ms/op
Iteration   1: 1022.045 ms/op
Iteration   2: 958.185 ms/op
Iteration   3: 917.929 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  967.641 ±(99.9%) 134.438 ms/op [Average]
  (min, avg, max) = (917.441, 967.641, 1026.276), stdev = 47.942
  CI (99.9%): [833.203, 1102.079] (assumes normal distribution)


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

# Run progress: 33.33% complete, ETA 00:18:28
# Fork: 1 of 2
# Warmup Iteration   1: 2899.702 ms/op
# Warmup Iteration   2: 1053.697 ms/op
Iteration   1: 887.289 ms/op
Iteration   2: 853.528 ms/op
Iteration   3: 834.579 ms/op

# Run progress: 34.03% complete, ETA 00:18:19
# Fork: 2 of 2
# Warmup Iteration   1: 2897.539 ms/op
# Warmup Iteration   2: 1076.569 ms/op
Iteration   1: 885.360 ms/op
Iteration   2: 885.923 ms/op
Iteration   3: 835.823 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  863.750 ±(99.9%) 71.472 ms/op [Average]
  (min, avg, max) = (834.579, 863.750, 887.289), stdev = 25.488
  CI (99.9%): [792.278, 935.222] (assumes normal distribution)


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

# Run progress: 34.72% complete, ETA 00:18:10
# Fork: 1 of 2
# Warmup Iteration   1: 3477.790 ms/op
# Warmup Iteration   2: 1409.263 ms/op
Iteration   1: 1136.575 ms/op
Iteration   2: 1033.110 ms/op
Iteration   3: 991.216 ms/op

# Run progress: 35.42% complete, ETA 00:18:03
# Fork: 2 of 2
# Warmup Iteration   1: 3455.927 ms/op
# Warmup Iteration   2: 1364.030 ms/op
Iteration   1: 1142.225 ms/op
Iteration   2: 1067.497 ms/op
Iteration   3: 978.661 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1058.214 ±(99.9%) 197.220 ms/op [Average]
  (min, avg, max) = (978.661, 1058.214, 1142.225), stdev = 70.331
  CI (99.9%): [860.994, 1255.434] (assumes normal distribution)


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

# Run progress: 36.11% complete, ETA 00:17:55
# Fork: 1 of 2
# Warmup Iteration   1: 3102.789 ms/op
# Warmup Iteration   2: 1097.750 ms/op
Iteration   1: 1027.364 ms/op
Iteration   2: 950.103 ms/op
Iteration   3: 915.924 ms/op

# Run progress: 36.81% complete, ETA 00:17:46
# Fork: 2 of 2
# Warmup Iteration   1: 3137.261 ms/op
# Warmup Iteration   2: 1142.936 ms/op
Iteration   1: 1017.144 ms/op
Iteration   2: 959.368 ms/op
Iteration   3: 934.693 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  967.433 ±(99.9%) 126.365 ms/op [Average]
  (min, avg, max) = (915.924, 967.433, 1027.364), stdev = 45.063
  CI (99.9%): [841.068, 1093.797] (assumes normal distribution)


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

# Run progress: 37.50% complete, ETA 00:17:37
# Fork: 1 of 2
# Warmup Iteration   1: 2910.708 ms/op
# Warmup Iteration   2: 1026.194 ms/op
Iteration   1: 903.816 ms/op
Iteration   2: 870.375 ms/op
Iteration   3: 845.220 ms/op

# Run progress: 38.19% complete, ETA 00:17:27
# Fork: 2 of 2
# Warmup Iteration   1: 2791.821 ms/op
# Warmup Iteration   2: 1059.657 ms/op
Iteration   1: 925.276 ms/op
Iteration   2: 866.900 ms/op
Iteration   3: 850.829 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  877.069 ±(99.9%) 87.699 ms/op [Average]
  (min, avg, max) = (845.220, 877.069, 925.276), stdev = 31.274
  CI (99.9%): [789.371, 964.768] (assumes normal distribution)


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

# Run progress: 38.89% complete, ETA 00:17:18
# Fork: 1 of 2
# Warmup Iteration   1: 513.272 ms/op
# Warmup Iteration   2: 123.353 ms/op
Iteration   1: 90.068 ms/op
Iteration   2: 86.436 ms/op
Iteration   3: 79.753 ms/op

# Run progress: 39.58% complete, ETA 00:17:04
# Fork: 2 of 2
# Warmup Iteration   1: 675.793 ms/op
# Warmup Iteration   2: 115.885 ms/op
Iteration   1: 92.402 ms/op
Iteration   2: 86.327 ms/op
Iteration   3: 91.530 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  87.753 ±(99.9%) 13.093 ms/op [Average]
  (min, avg, max) = (79.753, 87.753, 92.402), stdev = 4.669
  CI (99.9%): [74.659, 100.846] (assumes normal distribution)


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

# Run progress: 40.28% complete, ETA 00:16:50
# Fork: 1 of 2
# Warmup Iteration   1: 2008.406 ms/op
# Warmup Iteration   2: 373.738 ms/op
Iteration   1: 307.727 ms/op
Iteration   2: 289.751 ms/op
Iteration   3: 287.156 ms/op

# Run progress: 40.97% complete, ETA 00:16:37
# Fork: 2 of 2
# Warmup Iteration   1: 2045.617 ms/op
# Warmup Iteration   2: 436.435 ms/op
Iteration   1: 304.553 ms/op
Iteration   2: 291.334 ms/op
Iteration   3: 282.250 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  293.795 ±(99.9%) 28.310 ms/op [Average]
  (min, avg, max) = (282.250, 293.795, 307.727), stdev = 10.096
  CI (99.9%): [265.485, 322.105] (assumes normal distribution)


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

# Run progress: 41.67% complete, ETA 00:16:24
# Fork: 1 of 2
# Warmup Iteration   1: 1178.077 ms/op
# Warmup Iteration   2: 351.912 ms/op
Iteration   1: 305.975 ms/op
Iteration   2: 289.844 ms/op
Iteration   3: 284.395 ms/op

# Run progress: 42.36% complete, ETA 00:16:12
# Fork: 2 of 2
# Warmup Iteration   1: 1289.701 ms/op
# Warmup Iteration   2: 366.756 ms/op
Iteration   1: 304.446 ms/op
Iteration   2: 290.857 ms/op
Iteration   3: 286.805 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  293.720 ±(99.9%) 25.800 ms/op [Average]
  (min, avg, max) = (284.395, 293.720, 305.975), stdev = 9.200
  CI (99.9%): [267.921, 319.520] (assumes normal distribution)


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

# Run progress: 43.06% complete, ETA 00:15:59
# Fork: 1 of 2
# Warmup Iteration   1: 727.553 ms/op
# Warmup Iteration   2: 206.531 ms/op
Iteration   1: 149.201 ms/op
Iteration   2: 137.753 ms/op
Iteration   3: 137.949 ms/op

# Run progress: 43.75% complete, ETA 00:15:47
# Fork: 2 of 2
# Warmup Iteration   1: 742.133 ms/op
# Warmup Iteration   2: 189.044 ms/op
Iteration   1: 148.358 ms/op
Iteration   2: 139.708 ms/op
Iteration   3: 137.848 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  141.803 ±(99.9%) 15.308 ms/op [Average]
  (min, avg, max) = (137.753, 141.803, 149.201), stdev = 5.459
  CI (99.9%): [126.495, 157.110] (assumes normal distribution)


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

# Run progress: 44.44% complete, ETA 00:15:34
# Fork: 1 of 2
# Warmup Iteration   1: 227.623 ms/op
# Warmup Iteration   2: 39.497 ms/op
Iteration   1: 25.521 ms/op
Iteration   2: 24.158 ms/op
Iteration   3: 20.922 ms/op

# Run progress: 45.14% complete, ETA 00:15:20
# Fork: 2 of 2
# Warmup Iteration   1: 204.991 ms/op
# Warmup Iteration   2: 47.326 ms/op
Iteration   1: 39.705 ms/op
Iteration   2: 34.888 ms/op
Iteration   3: 31.487 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  29.447 ±(99.9%) 20.028 ms/op [Average]
  (min, avg, max) = (20.922, 29.447, 39.705), stdev = 7.142
  CI (99.9%): [9.419, 49.475] (assumes normal distribution)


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

# Run progress: 45.83% complete, ETA 00:15:07
# Fork: 1 of 2
# Warmup Iteration   1: 405.849 ms/op
# Warmup Iteration   2: 66.941 ms/op
Iteration   1: 51.545 ms/op
Iteration   2: 51.359 ms/op
Iteration   3: 49.698 ms/op

# Run progress: 46.53% complete, ETA 00:14:54
# Fork: 2 of 2
# Warmup Iteration   1: 403.500 ms/op
# Warmup Iteration   2: 70.938 ms/op
Iteration   1: 60.756 ms/op
Iteration   2: 48.796 ms/op
Iteration   3: 50.545 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  52.116 ±(99.9%) 12.216 ms/op [Average]
  (min, avg, max) = (48.796, 52.116, 60.756), stdev = 4.356
  CI (99.9%): [39.900, 64.332] (assumes normal distribution)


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

# Run progress: 47.22% complete, ETA 00:14:41
# Fork: 1 of 2
# Warmup Iteration   1: 223.218 ms/op
# Warmup Iteration   2: 41.964 ms/op
Iteration   1: 35.235 ms/op
Iteration   2: 34.273 ms/op
Iteration   3: 27.574 ms/op

# Run progress: 47.92% complete, ETA 00:14:28
# Fork: 2 of 2
# Warmup Iteration   1: 227.980 ms/op
# Warmup Iteration   2: 37.396 ms/op
Iteration   1: 26.411 ms/op
Iteration   2: 23.427 ms/op
Iteration   3: 21.029 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  27.992 ±(99.9%) 16.055 ms/op [Average]
  (min, avg, max) = (21.029, 27.992, 35.235), stdev = 5.725
  CI (99.9%): [11.937, 44.047] (assumes normal distribution)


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

# Run progress: 48.61% complete, ETA 00:14:15
# Fork: 1 of 2
# Warmup Iteration   1: 1285.303 ms/op
# Warmup Iteration   2: 349.728 ms/op
Iteration   1: 278.521 ms/op
Iteration   2: 261.273 ms/op
Iteration   3: 257.827 ms/op

# Run progress: 49.31% complete, ETA 00:14:04
# Fork: 2 of 2
# Warmup Iteration   1: 1171.529 ms/op
# Warmup Iteration   2: 322.359 ms/op
Iteration   1: 269.142 ms/op
Iteration   2: 264.189 ms/op
Iteration   3: 257.280 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  264.705 ±(99.9%) 22.609 ms/op [Average]
  (min, avg, max) = (257.280, 264.705, 278.521), stdev = 8.063
  CI (99.9%): [242.096, 287.315] (assumes normal distribution)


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

# Run progress: 50.00% complete, ETA 00:13:52
# Fork: 1 of 2
# Warmup Iteration   1: 2258.348 ms/op
# Warmup Iteration   2: 550.733 ms/op
Iteration   1: 439.782 ms/op
Iteration   2: 424.327 ms/op
Iteration   3: 416.119 ms/op

# Run progress: 50.69% complete, ETA 00:13:40
# Fork: 2 of 2
# Warmup Iteration   1: 2216.871 ms/op
# Warmup Iteration   2: 554.005 ms/op
Iteration   1: 440.460 ms/op
Iteration   2: 423.220 ms/op
Iteration   3: 413.842 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  426.292 ±(99.9%) 32.083 ms/op [Average]
  (min, avg, max) = (413.842, 426.292, 440.460), stdev = 11.441
  CI (99.9%): [394.209, 458.375] (assumes normal distribution)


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

# Run progress: 51.39% complete, ETA 00:13:28
# Fork: 1 of 2
# Warmup Iteration   1: 2197.062 ms/op
# Warmup Iteration   2: 522.686 ms/op
Iteration   1: 442.238 ms/op
Iteration   2: 421.229 ms/op
Iteration   3: 419.479 ms/op

# Run progress: 52.08% complete, ETA 00:13:16
# Fork: 2 of 2
# Warmup Iteration   1: 2266.265 ms/op
# Warmup Iteration   2: 532.998 ms/op
Iteration   1: 445.798 ms/op
Iteration   2: 425.590 ms/op
Iteration   3: 420.519 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  429.142 ±(99.9%) 32.987 ms/op [Average]
  (min, avg, max) = (419.479, 429.142, 445.798), stdev = 11.763
  CI (99.9%): [396.155, 462.129] (assumes normal distribution)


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

# Run progress: 52.78% complete, ETA 00:13:04
# Fork: 1 of 2
# Warmup Iteration   1: 2106.657 ms/op
# Warmup Iteration   2: 534.604 ms/op
Iteration   1: 416.495 ms/op
Iteration   2: 395.701 ms/op
Iteration   3: 390.835 ms/op

# Run progress: 53.47% complete, ETA 00:12:52
# Fork: 2 of 2
# Warmup Iteration   1: 2102.802 ms/op
# Warmup Iteration   2: 539.019 ms/op
Iteration   1: 407.056 ms/op
Iteration   2: 396.091 ms/op
Iteration   3: 390.634 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  399.469 ±(99.9%) 28.753 ms/op [Average]
  (min, avg, max) = (390.634, 399.469, 416.495), stdev = 10.254
  CI (99.9%): [370.716, 428.222] (assumes normal distribution)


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

# Run progress: 54.17% complete, ETA 00:12:40
# Fork: 1 of 2
# Warmup Iteration   1: 295.731 ms/op
# Warmup Iteration   2: 64.680 ms/op
Iteration   1: 51.405 ms/op
Iteration   2: 44.543 ms/op
Iteration   3: 29.393 ms/op

# Run progress: 54.86% complete, ETA 00:12:28
# Fork: 2 of 2
# Warmup Iteration   1: 289.087 ms/op
# Warmup Iteration   2: 64.224 ms/op
Iteration   1: 43.021 ms/op
Iteration   2: 32.379 ms/op
Iteration   3: 30.281 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  38.504 ±(99.9%) 25.437 ms/op [Average]
  (min, avg, max) = (29.393, 38.504, 51.405), stdev = 9.071
  CI (99.9%): [13.066, 63.941] (assumes normal distribution)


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

# Run progress: 55.56% complete, ETA 00:12:15
# Fork: 1 of 2
# Warmup Iteration   1: 1066.837 ms/op
# Warmup Iteration   2: 301.991 ms/op
Iteration   1: 224.910 ms/op
Iteration   2: 169.665 ms/op
Iteration   3: 167.378 ms/op

# Run progress: 56.25% complete, ETA 00:12:03
# Fork: 2 of 2
# Warmup Iteration   1: 1082.805 ms/op
# Warmup Iteration   2: 282.865 ms/op
Iteration   1: 191.850 ms/op
Iteration   2: 170.890 ms/op
Iteration   3: 164.494 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  181.531 ±(99.9%) 65.558 ms/op [Average]
  (min, avg, max) = (164.494, 181.531, 224.910), stdev = 23.379
  CI (99.9%): [115.973, 247.089] (assumes normal distribution)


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

# Run progress: 56.94% complete, ETA 00:11:51
# Fork: 1 of 2
# Warmup Iteration   1: 291.138 ms/op
# Warmup Iteration   2: 65.007 ms/op
Iteration   1: 44.501 ms/op
Iteration   2: 32.046 ms/op
Iteration   3: 29.982 ms/op

# Run progress: 57.64% complete, ETA 00:11:39
# Fork: 2 of 2
# Warmup Iteration   1: 286.013 ms/op
# Warmup Iteration   2: 63.275 ms/op
Iteration   1: 51.073 ms/op
Iteration   2: 46.181 ms/op
Iteration   3: 43.061 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  41.141 ±(99.9%) 23.335 ms/op [Average]
  (min, avg, max) = (29.982, 41.141, 51.073), stdev = 8.322
  CI (99.9%): [17.805, 64.476] (assumes normal distribution)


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

# Run progress: 58.33% complete, ETA 00:11:27
# Fork: 1 of 2
# Warmup Iteration   1: 518.804 ms/op
# Warmup Iteration   2: 115.104 ms/op
Iteration   1: 96.822 ms/op
Iteration   2: 85.454 ms/op
Iteration   3: 87.464 ms/op

# Run progress: 59.03% complete, ETA 00:11:15
# Fork: 2 of 2
# Warmup Iteration   1: 539.809 ms/op
# Warmup Iteration   2: 129.538 ms/op
Iteration   1: 93.008 ms/op
Iteration   2: 87.055 ms/op
Iteration   3: 89.149 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  89.825 ±(99.9%) 12.022 ms/op [Average]
  (min, avg, max) = (85.454, 89.825, 96.822), stdev = 4.287
  CI (99.9%): [77.804, 101.847] (assumes normal distribution)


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

# Run progress: 59.72% complete, ETA 00:11:03
# Fork: 1 of 2
# Warmup Iteration   1: 1062.895 ms/op
# Warmup Iteration   2: 252.747 ms/op
Iteration   1: 195.366 ms/op
Iteration   2: 186.680 ms/op
Iteration   3: 184.986 ms/op

# Run progress: 60.42% complete, ETA 00:10:51
# Fork: 2 of 2
# Warmup Iteration   1: 1034.597 ms/op
# Warmup Iteration   2: 245.438 ms/op
Iteration   1: 203.683 ms/op
Iteration   2: 186.308 ms/op
Iteration   3: 184.139 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  190.194 ±(99.9%) 21.718 ms/op [Average]
  (min, avg, max) = (184.139, 190.194, 203.683), stdev = 7.745
  CI (99.9%): [168.475, 211.912] (assumes normal distribution)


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

# Run progress: 61.11% complete, ETA 00:10:39
# Fork: 1 of 2
# Warmup Iteration   1: 1060.461 ms/op
# Warmup Iteration   2: 272.792 ms/op
Iteration   1: 201.790 ms/op
Iteration   2: 187.067 ms/op
Iteration   3: 183.540 ms/op

# Run progress: 61.81% complete, ETA 00:10:27
# Fork: 2 of 2
# Warmup Iteration   1: 1080.575 ms/op
# Warmup Iteration   2: 260.302 ms/op
Iteration   1: 193.050 ms/op
Iteration   2: 182.946 ms/op
Iteration   3: 180.743 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  188.189 ±(99.9%) 22.237 ms/op [Average]
  (min, avg, max) = (180.743, 188.189, 201.790), stdev = 7.930
  CI (99.9%): [165.952, 210.427] (assumes normal distribution)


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

# Run progress: 62.50% complete, ETA 00:10:15
# Fork: 1 of 2
# Warmup Iteration   1: 1041.860 ms/op
# Warmup Iteration   2: 211.559 ms/op
Iteration   1: 161.816 ms/op
Iteration   2: 153.021 ms/op
Iteration   3: 150.782 ms/op

# Run progress: 63.19% complete, ETA 00:10:03
# Fork: 2 of 2
# Warmup Iteration   1: 757.338 ms/op
# Warmup Iteration   2: 205.910 ms/op
Iteration   1: 157.345 ms/op
Iteration   2: 154.380 ms/op
Iteration   3: 150.694 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  154.673 ±(99.9%) 12.026 ms/op [Average]
  (min, avg, max) = (150.694, 154.673, 161.816), stdev = 4.288
  CI (99.9%): [142.647, 166.699] (assumes normal distribution)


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

# Run progress: 63.89% complete, ETA 00:09:52
# Fork: 1 of 2
# Warmup Iteration   1: 1245.610 ms/op
# Warmup Iteration   2: 409.370 ms/op
Iteration   1: 278.332 ms/op
Iteration   2: 254.082 ms/op
Iteration   3: 248.026 ms/op

# Run progress: 64.58% complete, ETA 00:09:40
# Fork: 2 of 2
# Warmup Iteration   1: 1229.287 ms/op
# Warmup Iteration   2: 352.249 ms/op
Iteration   1: 326.255 ms/op
Iteration   2: 255.375 ms/op
Iteration   3: 238.470 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  266.757 ±(99.9%) 89.692 ms/op [Average]
  (min, avg, max) = (238.470, 266.757, 326.255), stdev = 31.985
  CI (99.9%): [177.065, 356.448] (assumes normal distribution)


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

# Run progress: 65.28% complete, ETA 00:09:29
# Fork: 1 of 2
# Warmup Iteration   1: 1107.515 ms/op
# Warmup Iteration   2: 263.306 ms/op
Iteration   1: 200.128 ms/op
Iteration   2: 188.573 ms/op
Iteration   3: 186.578 ms/op

# Run progress: 65.97% complete, ETA 00:09:17
# Fork: 2 of 2
# Warmup Iteration   1: 1060.648 ms/op
# Warmup Iteration   2: 231.839 ms/op
Iteration   1: 197.570 ms/op
Iteration   2: 188.405 ms/op
Iteration   3: 184.010 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  190.877 ±(99.9%) 18.062 ms/op [Average]
  (min, avg, max) = (184.010, 190.877, 200.128), stdev = 6.441
  CI (99.9%): [172.815, 208.939] (assumes normal distribution)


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

# Run progress: 66.67% complete, ETA 00:09:05
# Fork: 1 of 2
# Warmup Iteration   1: 1011.271 ms/op
# Warmup Iteration   2: 193.931 ms/op
Iteration   1: 156.807 ms/op
Iteration   2: 149.475 ms/op
Iteration   3: 142.922 ms/op

# Run progress: 67.36% complete, ETA 00:08:54
# Fork: 2 of 2
# Warmup Iteration   1: 1025.574 ms/op
# Warmup Iteration   2: 226.974 ms/op
Iteration   1: 158.200 ms/op
Iteration   2: 147.829 ms/op
Iteration   3: 141.515 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  149.458 ±(99.9%) 19.383 ms/op [Average]
  (min, avg, max) = (141.515, 149.458, 158.200), stdev = 6.912
  CI (99.9%): [130.075, 168.841] (assumes normal distribution)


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

# Run progress: 68.06% complete, ETA 00:08:42
# Fork: 1 of 2
# Warmup Iteration   1: 29.559 ms/op
# Warmup Iteration   2: 10.918 ms/op
Iteration   1: 9.109 ms/op
Iteration   2: 8.785 ms/op
Iteration   3: 8.830 ms/op

# Run progress: 68.75% complete, ETA 00:08:31
# Fork: 2 of 2
# Warmup Iteration   1: 26.053 ms/op
# Warmup Iteration   2: 10.438 ms/op
Iteration   1: 9.281 ms/op
Iteration   2: 8.898 ms/op
Iteration   3: 9.310 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  9.036 ±(99.9%) 0.645 ms/op [Average]
  (min, avg, max) = (8.785, 9.036, 9.310), stdev = 0.230
  CI (99.9%): [8.391, 9.680] (assumes normal distribution)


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

# Run progress: 69.44% complete, ETA 00:08:20
# Fork: 1 of 2
# Warmup Iteration   1: 28.423 ms/op
# Warmup Iteration   2: 20.463 ms/op
Iteration   1: 20.345 ms/op
Iteration   2: 20.378 ms/op
Iteration   3: 20.434 ms/op

# Run progress: 70.14% complete, ETA 00:08:09
# Fork: 2 of 2
# Warmup Iteration   1: 36.740 ms/op
# Warmup Iteration   2: 20.844 ms/op
Iteration   1: 20.367 ms/op
Iteration   2: 20.385 ms/op
Iteration   3: 20.342 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  20.375 ±(99.9%) 0.094 ms/op [Average]
  (min, avg, max) = (20.342, 20.375, 20.434), stdev = 0.033
  CI (99.9%): [20.282, 20.469] (assumes normal distribution)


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

# Run progress: 70.83% complete, ETA 00:07:59
# Fork: 1 of 2
# Warmup Iteration   1: 9.666 ms/op
# Warmup Iteration   2: 5.492 ms/op
Iteration   1: 4.637 ms/op
Iteration   2: 4.372 ms/op
Iteration   3: 4.308 ms/op

# Run progress: 71.53% complete, ETA 00:07:47
# Fork: 2 of 2
# Warmup Iteration   1: 13.210 ms/op
# Warmup Iteration   2: 6.009 ms/op
Iteration   1: 4.590 ms/op
Iteration   2: 4.470 ms/op
Iteration   3: 4.422 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  4.466 ±(99.9%) 0.356 ms/op [Average]
  (min, avg, max) = (4.308, 4.466, 4.637), stdev = 0.127
  CI (99.9%): [4.111, 4.822] (assumes normal distribution)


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

# Run progress: 72.22% complete, ETA 00:07:36
# Fork: 1 of 2
# Warmup Iteration   1: 32.841 ms/op
# Warmup Iteration   2: 20.711 ms/op
Iteration   1: 18.239 ms/op
Iteration   2: 17.885 ms/op
Iteration   3: 17.849 ms/op

# Run progress: 72.92% complete, ETA 00:07:25
# Fork: 2 of 2
# Warmup Iteration   1: 48.009 ms/op
# Warmup Iteration   2: 30.960 ms/op
Iteration   1: 18.647 ms/op
Iteration   2: 17.833 ms/op
Iteration   3: 17.538 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  17.998 ±(99.9%) 1.088 ms/op [Average]
  (min, avg, max) = (17.538, 17.998, 18.647), stdev = 0.388
  CI (99.9%): [16.910, 19.087] (assumes normal distribution)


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

# Run progress: 73.61% complete, ETA 00:07:14
# Fork: 1 of 2
# Warmup Iteration   1: 74.036 ms/op
# Warmup Iteration   2: 57.203 ms/op
Iteration   1: 38.541 ms/op
Iteration   2: 35.747 ms/op
Iteration   3: 35.451 ms/op

# Run progress: 74.31% complete, ETA 00:07:03
# Fork: 2 of 2
# Warmup Iteration   1: 88.849 ms/op
# Warmup Iteration   2: 49.139 ms/op
Iteration   1: 36.722 ms/op
Iteration   2: 35.611 ms/op
Iteration   3: 36.410 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  36.414 ±(99.9%) 3.231 ms/op [Average]
  (min, avg, max) = (35.451, 36.414, 38.541), stdev = 1.152
  CI (99.9%): [33.182, 39.645] (assumes normal distribution)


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

# Run progress: 75.00% complete, ETA 00:06:52
# Fork: 1 of 2
# Warmup Iteration   1: 0.089 ms/op
# Warmup Iteration   2: 0.066 ms/op
Iteration   1: 0.065 ms/op
Iteration   2: 0.065 ms/op
Iteration   3: 0.065 ms/op

# Run progress: 75.69% complete, ETA 00:06:40
# Fork: 2 of 2
# Warmup Iteration   1: 0.087 ms/op
# Warmup Iteration   2: 0.065 ms/op
Iteration   1: 0.066 ms/op
Iteration   2: 0.066 ms/op
Iteration   3: 0.065 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.065 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.065, 0.065, 0.066), stdev = 0.001
  CI (99.9%): [0.064, 0.066] (assumes normal distribution)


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

# Run progress: 76.39% complete, ETA 00:06:29
# Fork: 1 of 2
# Warmup Iteration   1: 0.338 ms/op
# Warmup Iteration   2: 0.182 ms/op
Iteration   1: 0.176 ms/op
Iteration   2: 0.175 ms/op
Iteration   3: 0.173 ms/op

# Run progress: 77.08% complete, ETA 00:06:18
# Fork: 2 of 2
# Warmup Iteration   1: 0.340 ms/op
# Warmup Iteration   2: 0.182 ms/op
Iteration   1: 0.175 ms/op
Iteration   2: 0.174 ms/op
Iteration   3: 0.178 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.175 ±(99.9%) 0.005 ms/op [Average]
  (min, avg, max) = (0.173, 0.175, 0.178), stdev = 0.002
  CI (99.9%): [0.170, 0.180] (assumes normal distribution)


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

# Run progress: 77.78% complete, ETA 00:06:06
# Fork: 1 of 2
# Warmup Iteration   1: 0.556 ms/op
# Warmup Iteration   2: 0.319 ms/op
Iteration   1: 0.306 ms/op
Iteration   2: 0.329 ms/op
Iteration   3: 0.302 ms/op

# Run progress: 78.47% complete, ETA 00:05:55
# Fork: 2 of 2
# Warmup Iteration   1: 0.557 ms/op
# Warmup Iteration   2: 0.318 ms/op
Iteration   1: 0.302 ms/op
Iteration   2: 0.296 ms/op
Iteration   3: 0.299 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.306 ±(99.9%) 0.034 ms/op [Average]
  (min, avg, max) = (0.296, 0.306, 0.329), stdev = 0.012
  CI (99.9%): [0.272, 0.340] (assumes normal distribution)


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

# Run progress: 79.17% complete, ETA 00:05:44
# Fork: 1 of 2
# Warmup Iteration   1: 9.528 ms/op
# Warmup Iteration   2: 5.275 ms/op
Iteration   1: 4.700 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     426.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994122364.000 #

Iteration   2: 4.471 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     448.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997278355.000 #

Iteration   3: 4.397 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     455.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995394787.000 #


# Run progress: 79.86% complete, ETA 00:05:33
# Fork: 2 of 2
# Warmup Iteration   1: 11.330 ms/op
# Warmup Iteration   2: 5.902 ms/op
Iteration   1: 4.606 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     435.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997342124.000 #

Iteration   2: 4.441 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     451.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997398859.000 #

Iteration   3: 4.436 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     452.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2000020993.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  4.509 ±(99.9%) 0.332 ms/op [Average]
  (min, avg, max) = (4.397, 4.509, 4.700), stdev = 0.118
  CI (99.9%): [4.177, 4.840] (assumes normal distribution)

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
  2667.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (426.000, 444.500, 455.000), stdev = 11.432
  CI (99.9%): [2667.000, 2667.000] (assumes normal distribution)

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
  11981557482.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1994122364.000, 1996926247.000, 2000020993.000), stdev = 2015186.256
  CI (99.9%): [11981557482.000, 11981557482.000] (assumes normal distribution)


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

# Run progress: 80.56% complete, ETA 00:05:21
# Fork: 1 of 2
# Warmup Iteration   1: 43.264 ms/op
# Warmup Iteration   2: 28.295 ms/op
Iteration   1: 19.833 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     101.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994990111.000 #

Iteration   2: 18.113 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     111.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2004070904.000 #

Iteration   3: 17.828 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     113.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2009332605.000 #


# Run progress: 81.25% complete, ETA 00:05:10
# Fork: 2 of 2
# Warmup Iteration   1: 43.552 ms/op
# Warmup Iteration   2: 22.097 ms/op
Iteration   1: 18.055 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     111.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998337508.000 #

Iteration   2: 18.789 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     107.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2005015773.000 #

Iteration   3: 17.600 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     114.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2002315181.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  18.370 ±(99.9%) 2.302 ms/op [Average]
  (min, avg, max) = (17.600, 18.370, 19.833), stdev = 0.821
  CI (99.9%): [16.068, 20.671] (assumes normal distribution)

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
  657.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (101.000, 109.500, 114.000), stdev = 4.806
  CI (99.9%): [657.000, 657.000] (assumes normal distribution)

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
  12014062082.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1994990111.000, 2002343680.333, 2009332605.000), stdev = 5081213.629
  CI (99.9%): [12014062082.000, 12014062082.000] (assumes normal distribution)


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

# Run progress: 81.94% complete, ETA 00:04:59
# Fork: 1 of 2
# Warmup Iteration   1: 57.411 ms/op
# Warmup Iteration   2: 41.716 ms/op
Iteration   1: 36.156 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     56.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2019357673.000 #

Iteration   2: 35.412 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     57.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2014122293.000 #

Iteration   3: 35.331 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     57.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2009314489.000 #


# Run progress: 82.64% complete, ETA 00:04:48
# Fork: 2 of 2
# Warmup Iteration   1: 77.278 ms/op
# Warmup Iteration   2: 44.225 ms/op
Iteration   1: 35.906 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     56.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2005381463.000 #

Iteration   2: 35.384 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     57.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2012527993.000 #

Iteration   3: 35.360 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     57.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2010933374.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  35.592 ±(99.9%) 0.984 ms/op [Average]
  (min, avg, max) = (35.331, 35.592, 36.156), stdev = 0.351
  CI (99.9%): [34.608, 36.575] (assumes normal distribution)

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
  340.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (56.000, 56.667, 57.000), stdev = 0.516
  CI (99.9%): [340.000, 340.000] (assumes normal distribution)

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
  12071637285.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (2005381463.000, 2011939547.500, 2019357673.000), stdev = 4712770.343
  CI (99.9%): [12071637285.000, 12071637285.000] (assumes normal distribution)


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

# Run progress: 83.33% complete, ETA 00:04:37
# Fork: 1 of 2
# Warmup Iteration   1: 0.085 ms/op
# Warmup Iteration   2: 0.067 ms/op
Iteration   1: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29725.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1954713440.000 #

Iteration   2: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29750.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1955206187.000 #

Iteration   3: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29861.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1956209334.000 #


# Run progress: 84.03% complete, ETA 00:04:25
# Fork: 2 of 2
# Warmup Iteration   1: 0.087 ms/op
# Warmup Iteration   2: 0.068 ms/op
Iteration   1: 0.068 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29548.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1953776834.000 #

Iteration   2: 0.068 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29517.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1954295720.000 #

Iteration   3: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29733.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1955309145.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.067 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.067, 0.067, 0.068), stdev = 0.001
  CI (99.9%): [0.067, 0.068] (assumes normal distribution)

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
  178134.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (29517.000, 29689.000, 29861.000), stdev = 131.150
  CI (99.9%): [178134.000, 178134.000] (assumes normal distribution)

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
  11729510660.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1953776834.000, 1954918443.333, 1956209334.000), stdev = 852634.213
  CI (99.9%): [11729510660.000, 11729510660.000] (assumes normal distribution)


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

# Run progress: 84.72% complete, ETA 00:04:14
# Fork: 1 of 2
# Warmup Iteration   1: 0.359 ms/op
# Warmup Iteration   2: 0.182 ms/op
Iteration   1: 0.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11426.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1887551319.000 #

Iteration   2: 0.174 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11485.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1887047602.000 #

Iteration   3: 0.176 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11381.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1887811304.000 #


# Run progress: 85.42% complete, ETA 00:04:02
# Fork: 2 of 2
# Warmup Iteration   1: 0.330 ms/op
# Warmup Iteration   2: 0.185 ms/op
Iteration   1: 0.177 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11273.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1892353278.000 #

Iteration   2: 0.176 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11360.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1893735234.000 #

Iteration   3: 0.177 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11335.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1894542973.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.176 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.174, 0.176, 0.177), stdev = 0.001
  CI (99.9%): [0.173, 0.179] (assumes normal distribution)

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
  68260.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (11273.000, 11376.667, 11485.000), stdev = 73.416
  CI (99.9%): [68260.000, 68260.000] (assumes normal distribution)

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
  11343041710.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1887047602.000, 1890506951.667, 1894542973.000), stdev = 3408506.326
  CI (99.9%): [11343041710.000, 11343041710.000] (assumes normal distribution)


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

# Run progress: 86.11% complete, ETA 00:03:51
# Fork: 1 of 2
# Warmup Iteration   1: 0.662 ms/op
# Warmup Iteration   2: 0.315 ms/op
Iteration   1: 0.308 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6504.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1884280429.000 #

Iteration   2: 0.302 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6622.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1882203428.000 #

Iteration   3: 0.297 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6737.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1880649007.000 #


# Run progress: 86.81% complete, ETA 00:03:40
# Fork: 2 of 2
# Warmup Iteration   1: 0.561 ms/op
# Warmup Iteration   2: 0.317 ms/op
Iteration   1: 0.295 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6770.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1877849987.000 #

Iteration   2: 0.297 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6735.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1879302033.000 #

Iteration   3: 0.296 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6759.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1877878711.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.299 ±(99.9%) 0.014 ms/op [Average]
  (min, avg, max) = (0.295, 0.299, 0.308), stdev = 0.005
  CI (99.9%): [0.285, 0.313] (assumes normal distribution)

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
  40127.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (6504.000, 6687.833, 6770.000), stdev = 104.486
  CI (99.9%): [40127.000, 40127.000] (assumes normal distribution)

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
  11282163595.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1877849987.000, 1880360599.167, 1884280429.000), stdev = 2546674.999
  CI (99.9%): [11282163595.000, 11282163595.000] (assumes normal distribution)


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

# Run progress: 87.50% complete, ETA 00:03:28
# Fork: 1 of 2
# Warmup Iteration   1: 10613.882 ms/op
# Warmup Iteration   2: 7265.877 ms/op
Iteration   1: 7004.789 ms/op
Iteration   2: 6938.772 ms/op
Iteration   3: 6897.656 ms/op

# Run progress: 88.19% complete, ETA 00:03:21
# Fork: 2 of 2
# Warmup Iteration   1: 10444.348 ms/op
# Warmup Iteration   2: 7166.500 ms/op
Iteration   1: 6886.877 ms/op
Iteration   2: 6889.334 ms/op
Iteration   3: 6897.101 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  6919.088 ±(99.9%) 129.101 ms/op [Average]
  (min, avg, max) = (6886.877, 6919.088, 7004.789), stdev = 46.039
  CI (99.9%): [6789.987, 7048.189] (assumes normal distribution)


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

# Run progress: 88.89% complete, ETA 00:03:12
# Fork: 1 of 2
# Warmup Iteration   1: 1136.493 ms/op
# Warmup Iteration   2: 1109.464 ms/op
Iteration   1: 868.719 ms/op
Iteration   2: 835.035 ms/op
Iteration   3: 874.678 ms/op

# Run progress: 89.58% complete, ETA 00:03:05
# Fork: 2 of 2
# Warmup Iteration   1: 1120.961 ms/op
# Warmup Iteration   2: 1081.147 ms/op
Iteration   1: 881.135 ms/op
Iteration   2: 866.433 ms/op
Iteration   3: 882.211 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  868.035 ±(99.9%) 48.711 ms/op [Average]
  (min, avg, max) = (835.035, 868.035, 882.211), stdev = 17.371
  CI (99.9%): [819.324, 916.746] (assumes normal distribution)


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

# Run progress: 90.28% complete, ETA 00:02:57
# Fork: 1 of 2
# Warmup Iteration   1: 4134.377 ms/op
# Warmup Iteration   2: 2303.202 ms/op
Iteration   1: 2074.272 ms/op
Iteration   2: 1829.023 ms/op
Iteration   3: 1761.679 ms/op

# Run progress: 90.97% complete, ETA 00:02:44
# Fork: 2 of 2
# Warmup Iteration   1: 4179.707 ms/op
# Warmup Iteration   2: 2210.038 ms/op
Iteration   1: 1900.675 ms/op
Iteration   2: 1782.514 ms/op
Iteration   3: 1742.781 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1848.491 ±(99.9%) 348.314 ms/op [Average]
  (min, avg, max) = (1742.781, 1848.491, 2074.272), stdev = 124.212
  CI (99.9%): [1500.177, 2196.805] (assumes normal distribution)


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

# Run progress: 91.67% complete, ETA 00:02:32
# Fork: 1 of 2
# Warmup Iteration   1: Dec 18, 2026 8:50:12 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 18, 2026 8:50:12 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
5.586 ms/op
# Warmup Iteration   2: 3.599 ms/op
Iteration   1: 3.581 ms/op
Iteration   2: 3.539 ms/op
Iteration   3: 3.532 ms/op

# Run progress: 92.36% complete, ETA 00:02:19
# Fork: 2 of 2
# Warmup Iteration   1: Dec 18, 2026 8:50:24 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 18, 2026 8:50:24 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
5.823 ms/op
# Warmup Iteration   2: 3.607 ms/op
Iteration   1: 3.555 ms/op
Iteration   2: 3.537 ms/op
Iteration   3: 3.532 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  3.546 ±(99.9%) 0.053 ms/op [Average]
  (min, avg, max) = (3.532, 3.546, 3.581), stdev = 0.019
  CI (99.9%): [3.493, 3.599] (assumes normal distribution)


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

# Run progress: 93.06% complete, ETA 00:02:06
# Fork: 1 of 2
# Warmup Iteration   1: 19.676 ms/op
# Warmup Iteration   2: 17.291 ms/op
Iteration   1: 17.056 ms/op
Iteration   2: 17.050 ms/op
Iteration   3: 16.844 ms/op

# Run progress: 93.75% complete, ETA 00:01:54
# Fork: 2 of 2
# Warmup Iteration   1: 19.317 ms/op
# Warmup Iteration   2: 16.350 ms/op
Iteration   1: 17.140 ms/op
Iteration   2: 17.018 ms/op
Iteration   3: 16.896 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  17.000 ±(99.9%) 0.309 ms/op [Average]
  (min, avg, max) = (16.844, 17.000, 17.140), stdev = 0.110
  CI (99.9%): [16.691, 17.309] (assumes normal distribution)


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

# Run progress: 94.44% complete, ETA 00:01:41
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻³ ms/op
# Warmup Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   1: ≈ 10⁻⁴ ms/op
Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   3: ≈ 10⁻⁴ ms/op

# Run progress: 95.14% complete, ETA 00:01:28
# Fork: 2 of 2
# Warmup Iteration   1: ≈ 10⁻³ ms/op
# Warmup Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   1: ≈ 10⁻⁴ ms/op
Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   3: ≈ 10⁻⁴ ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  ≈ 10⁻⁴ ms/op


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

# Run progress: 95.83% complete, ETA 00:01:15
# Fork: 1 of 2
# Warmup Iteration   1: 69.786 ms/op
# Warmup Iteration   2: 54.973 ms/op
Iteration   1: 54.379 ms/op
Iteration   2: 52.974 ms/op
Iteration   3: 52.878 ms/op

# Run progress: 96.53% complete, ETA 00:01:03
# Fork: 2 of 2
# Warmup Iteration   1: 72.494 ms/op
# Warmup Iteration   2: 55.199 ms/op
Iteration   1: 54.393 ms/op
Iteration   2: 53.177 ms/op
Iteration   3: 52.527 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  53.388 ±(99.9%) 2.247 ms/op [Average]
  (min, avg, max) = (52.527, 53.388, 54.393), stdev = 0.801
  CI (99.9%): [51.141, 55.635] (assumes normal distribution)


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

# Run progress: 97.22% complete, ETA 00:00:50
# Fork: 1 of 2
# Warmup Iteration   1: 12.525 ms/op
# Warmup Iteration   2: 9.078 ms/op
Iteration   1: 8.852 ms/op
Iteration   2: 8.674 ms/op
Iteration   3: 8.652 ms/op

# Run progress: 97.92% complete, ETA 00:00:37
# Fork: 2 of 2
# Warmup Iteration   1: 11.534 ms/op
# Warmup Iteration   2: 9.034 ms/op
Iteration   1: 8.961 ms/op
Iteration   2: 8.686 ms/op
Iteration   3: 8.723 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  8.758 ±(99.9%) 0.342 ms/op [Average]
  (min, avg, max) = (8.652, 8.758, 8.961), stdev = 0.122
  CI (99.9%): [8.416, 9.101] (assumes normal distribution)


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

# Run progress: 98.61% complete, ETA 00:00:25
# Fork: 1 of 2
# Warmup Iteration   1: 113.907 ms/op
# Warmup Iteration   2: 98.387 ms/op
Iteration   1: 97.868 ms/op
Iteration   2: 98.320 ms/op
Iteration   3: 97.748 ms/op

# Run progress: 99.31% complete, ETA 00:00:12
# Fork: 2 of 2
# Warmup Iteration   1: 108.519 ms/op
# Warmup Iteration   2: 96.646 ms/op
Iteration   1: 96.365 ms/op
Iteration   2: 96.235 ms/op
Iteration   3: 96.299 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  97.139 ±(99.9%) 2.636 ms/op [Average]
  (min, avg, max) = (96.235, 97.139, 98.320), stdev = 0.940
  CI (99.9%): [94.503, 99.775] (assumes normal distribution)


# Run complete. Total time: 00:30:17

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
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           17.047 ±   0.471  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.078 ±   0.030  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.154 ±   0.150  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.383 ±   0.170  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           12.355 ±   0.538  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          407.302 ±  53.863  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          846.158 ±  57.472  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          476.682 ±  10.985  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1055.957 ±  60.344  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.107 ±   0.001  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            8.521 ±   0.047  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.763 ±   0.032  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.842 ±   0.043  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           22.839 ±  14.222  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          242.469 ±  45.345  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          397.375 ±  59.786  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          397.597 ±  61.885  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          333.001 ±  39.219  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          591.240 ± 164.466  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          398.146 ±  52.385  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          315.766 ±  31.070  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          761.883 ±  64.045  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          972.706 ± 124.968  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          967.641 ± 134.438  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          863.750 ±  71.472  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6         1058.214 ± 197.220  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          967.433 ± 126.365  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          877.069 ±  87.699  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           87.753 ±  13.093  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          293.795 ±  28.310  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          293.720 ±  25.800  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          141.803 ±  15.308  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           29.447 ±  20.028  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           52.116 ±  12.216  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           27.992 ±  16.055  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          264.705 ±  22.609  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          426.292 ±  32.083  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          429.142 ±  32.987  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          399.469 ±  28.753  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           38.504 ±  25.437  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          181.531 ±  65.558  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           41.141 ±  23.335  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           89.825 ±  12.022  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          190.194 ±  21.718  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          188.189 ±  22.237  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          154.673 ±  12.026  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          266.757 ±  89.692  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          190.877 ±  18.062  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          149.458 ±  19.383  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            9.036 ±   0.645  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           20.375 ±   0.094  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            4.466 ±   0.356  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           17.998 ±   1.088  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           36.414 ±   3.231  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.065 ±   0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.175 ±   0.005  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.306 ±   0.034  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            4.509 ±   0.332  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         2667.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11981557482.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           18.370 ±   2.302  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          657.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  12014062082.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           35.592 ±   0.984  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          340.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12071637285.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.067 ±   0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       178134.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11729510660.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.176 ±   0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6        68260.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11343041710.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.299 ±   0.014  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        40127.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11282163595.000                #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         6919.088 ± 129.101  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          868.035 ±  48.711  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1848.491 ± 348.314  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            3.546 ±   0.053  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           17.000 ±   0.309  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻⁴            ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           53.388 ±   2.247  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            8.758 ±   0.342  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           97.139 ±   2.636  ms/op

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
# Warmup Iteration   1: 104823.475 ms/op
Iteration   1: 101283.494 ms/op
Iteration   2: 100677.844 ms/op
Iteration   3: 100871.414 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  100944.251 ±(99.9%) 5643.237 ms/op [Average]
  (min, avg, max) = (100677.844, 100944.251, 101283.494), stdev = 309.325
  CI (99.9%): [95301.014, 106587.488] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:40:47
# Fork: 1 of 1
# Warmup Iteration   1: 165962.410 ms/op
Iteration   1: 160027.008 ms/op
Iteration   2: 160223.088 ms/op
Iteration   3: 160538.824 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  160262.974 ±(99.9%) 4711.049 ms/op [Average]
  (min, avg, max) = (160027.008, 160262.974, 160538.824), stdev = 258.229
  CI (99.9%): [155551.924, 164974.023] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:43:57
# Fork: 1 of 1
# Warmup Iteration   1: 19285.728 ms/op
Iteration   1: 14278.668 ms/op
Iteration   2: 14147.731 ms/op
Iteration   3: 14065.501 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  14163.966 ±(99.9%) 1961.326 ms/op [Average]
  (min, avg, max) = (14065.501, 14163.966, 14278.668), stdev = 107.507
  CI (99.9%): [12202.640, 16125.293] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:24:51
# Fork: 1 of 1
# Warmup Iteration   1: 19710.120 ms/op
Iteration   1: 14891.746 ms/op
Iteration   2: 14806.889 ms/op
Iteration   3: 14801.113 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  14833.249 ±(99.9%) 925.717 ms/op [Average]
  (min, avg, max) = (14801.113, 14833.249, 14891.746), stdev = 50.742
  CI (99.9%): [13907.532, 15758.967] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:14:47
# Fork: 1 of 1
# Warmup Iteration   1: 20545.833 ms/op
Iteration   1: 17141.194 ms/op
Iteration   2: 16526.784 ms/op
Iteration   3: 16476.566 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  16714.848 ±(99.9%) 6751.625 ms/op [Average]
  (min, avg, max) = (16476.566, 16714.848, 17141.194), stdev = 370.079
  CI (99.9%): [9963.224, 23466.473] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:08:21
# Fork: 1 of 1
# Warmup Iteration   1: 29062.762 ms/op
Iteration   1: 23482.143 ms/op
Iteration   2: 23309.916 ms/op
Iteration   3: 23247.311 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  23346.457 ±(99.9%) 2218.540 ms/op [Average]
  (min, avg, max) = (23247.311, 23346.457, 23482.143), stdev = 121.606
  CI (99.9%): [21127.916, 25564.997] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:03:45
# Fork: 1 of 1
# Warmup Iteration   1: 37846.041 ms/op
Iteration   1: 36002.441 ms/op
Iteration   2: 35785.905 ms/op
Iteration   3: 35695.448 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  35827.931 ±(99.9%) 2877.997 ms/op [Average]
  (min, avg, max) = (35695.448, 35827.931, 36002.441), stdev = 157.753
  CI (99.9%): [32949.934, 38705.928] (assumes normal distribution)


# Run complete. Total time: 00:24:59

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

Benchmark                                               (eos)  Mode  Cnt       Score      Error  Units
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3  100944.251 ± 5643.237  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  160262.974 ± 4711.049  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3   14163.966 ± 1961.326  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   14833.249 ±  925.717  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   16714.848 ± 6751.625  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   23346.457 ± 2218.540  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   35827.931 ± 2877.997  ms/op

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
[INFO] Total time:  3.151 s
[INFO] Finished at: 2026-12-18T09:17:34Z
[INFO] ------------------------------------------------------------------------
NeqSim JAR version: 3.31.0 (neqsim-3.31.0.jar); requested: 3.31.0
$ mvn clean package -DskipTests -Dneqsim.version=3.31.0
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
[INFO] Compiling 22 source files with javac [debug release 17] to target/classes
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
[INFO] Including com.equinor.neqsim:neqsim:jar:3.31.0 in the shaded jar.
[INFO] Including org.openjdk.jmh:jmh-core:jar:1.37 in the shaded jar.
[INFO] Including net.sf.jopt-simple:jopt-simple:jar:5.0.4 in the shaded jar.
[INFO] Including org.apache.commons:commons-math3:jar:3.6.1 in the shaded jar.
[WARNING] commons-math3-3.6.1.jar, neqsim-3.31.0.jar define 1301 overlapping classes: 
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
[INFO] Total time:  11.697 s
[INFO] Finished at: 2026-12-18T09:17:47Z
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
# Warmup Iteration   1: 17.767 ms/op
# Warmup Iteration   2: 12.691 ms/op
Iteration   1: 12.477 ms/op
Iteration   2: 12.474 ms/op
Iteration   3: 12.353 ms/op

# Run progress: 0.69% complete, ETA 00:28:32
# Fork: 2 of 2
# Warmup Iteration   1: 19.187 ms/op
# Warmup Iteration   2: 13.073 ms/op
Iteration   1: 12.700 ms/op
Iteration   2: 12.440 ms/op
Iteration   3: 12.436 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  12.480 ±(99.9%) 0.328 ms/op [Average]
  (min, avg, max) = (12.353, 12.480, 12.700), stdev = 0.117
  CI (99.9%): [12.152, 12.808] (assumes normal distribution)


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

# Run progress: 1.39% complete, ETA 00:28:26
# Fork: 1 of 2
# Warmup Iteration   1: 1.654 ms/op
# Warmup Iteration   2: 1.104 ms/op
Iteration   1: 1.082 ms/op
Iteration   2: 1.060 ms/op
Iteration   3: 1.058 ms/op

# Run progress: 2.08% complete, ETA 00:28:17
# Fork: 2 of 2
# Warmup Iteration   1: 1.917 ms/op
# Warmup Iteration   2: 1.089 ms/op
Iteration   1: 1.084 ms/op
Iteration   2: 1.065 ms/op
Iteration   3: 1.062 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  1.069 ±(99.9%) 0.033 ms/op [Average]
  (min, avg, max) = (1.058, 1.069, 1.084), stdev = 0.012
  CI (99.9%): [1.036, 1.101] (assumes normal distribution)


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

# Run progress: 2.78% complete, ETA 00:28:03
# Fork: 1 of 2
# Warmup Iteration   1: 15.407 ms/op
# Warmup Iteration   2: 7.310 ms/op
Iteration   1: 7.182 ms/op
Iteration   2: 7.132 ms/op
Iteration   3: 7.094 ms/op

# Run progress: 3.47% complete, ETA 00:27:51
# Fork: 2 of 2
# Warmup Iteration   1: 15.183 ms/op
# Warmup Iteration   2: 7.372 ms/op
Iteration   1: 7.147 ms/op
Iteration   2: 7.108 ms/op
Iteration   3: 7.045 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  7.118 ±(99.9%) 0.132 ms/op [Average]
  (min, avg, max) = (7.045, 7.118, 7.182), stdev = 0.047
  CI (99.9%): [6.986, 7.251] (assumes normal distribution)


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

# Run progress: 4.17% complete, ETA 00:27:35
# Fork: 1 of 2
# Warmup Iteration   1: 11.037 ms/op
# Warmup Iteration   2: 7.787 ms/op
Iteration   1: 7.404 ms/op
Iteration   2: 7.394 ms/op
Iteration   3: 7.359 ms/op

# Run progress: 4.86% complete, ETA 00:27:20
# Fork: 2 of 2
# Warmup Iteration   1: 10.933 ms/op
# Warmup Iteration   2: 7.945 ms/op
Iteration   1: 7.413 ms/op
Iteration   2: 7.443 ms/op
Iteration   3: 7.335 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  7.391 ±(99.9%) 0.109 ms/op [Average]
  (min, avg, max) = (7.335, 7.391, 7.443), stdev = 0.039
  CI (99.9%): [7.283, 7.500] (assumes normal distribution)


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

# Run progress: 5.56% complete, ETA 00:27:09
# Fork: 1 of 2
# Warmup Iteration   1: 19.344 ms/op
# Warmup Iteration   2: 13.007 ms/op
Iteration   1: 12.235 ms/op
Iteration   2: 12.117 ms/op
Iteration   3: 12.080 ms/op

# Run progress: 6.25% complete, ETA 00:26:57
# Fork: 2 of 2
# Warmup Iteration   1: 28.586 ms/op
# Warmup Iteration   2: 13.674 ms/op
Iteration   1: 12.261 ms/op
Iteration   2: 12.129 ms/op
Iteration   3: 12.174 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  12.166 ±(99.9%) 0.198 ms/op [Average]
  (min, avg, max) = (12.080, 12.166, 12.261), stdev = 0.070
  CI (99.9%): [11.969, 12.364] (assumes normal distribution)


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

# Run progress: 6.94% complete, ETA 00:26:46
# Fork: 1 of 2
# Warmup Iteration   1: 1353.406 ms/op
# Warmup Iteration   2: 472.447 ms/op
Iteration   1: 432.408 ms/op
Iteration   2: 408.251 ms/op
Iteration   3: 396.310 ms/op

# Run progress: 7.64% complete, ETA 00:26:33
# Fork: 2 of 2
# Warmup Iteration   1: 2121.258 ms/op
# Warmup Iteration   2: 552.403 ms/op
Iteration   1: 419.334 ms/op
Iteration   2: 406.308 ms/op
Iteration   3: 397.607 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  410.036 ±(99.9%) 38.591 ms/op [Average]
  (min, avg, max) = (396.310, 410.036, 432.408), stdev = 13.762
  CI (99.9%): [371.446, 448.627] (assumes normal distribution)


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

# Run progress: 8.33% complete, ETA 00:26:11
# Fork: 1 of 2
# Warmup Iteration   1: 2763.266 ms/op
# Warmup Iteration   2: 1086.310 ms/op
Iteration   1: 815.140 ms/op
Iteration   2: 809.947 ms/op
Iteration   3: 779.847 ms/op

# Run progress: 9.03% complete, ETA 00:26:05
# Fork: 2 of 2
# Warmup Iteration   1: 2560.815 ms/op
# Warmup Iteration   2: 1021.464 ms/op
Iteration   1: 835.202 ms/op
Iteration   2: 803.419 ms/op
Iteration   3: 773.132 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  802.781 ±(99.9%) 64.686 ms/op [Average]
  (min, avg, max) = (773.132, 802.781, 835.202), stdev = 23.068
  CI (99.9%): [738.095, 867.467] (assumes normal distribution)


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

# Run progress: 9.72% complete, ETA 00:25:54
# Fork: 1 of 2
# Warmup Iteration   1: 1091.817 ms/op
# Warmup Iteration   2: 500.343 ms/op
Iteration   1: 480.092 ms/op
Iteration   2: 471.079 ms/op
Iteration   3: 465.805 ms/op

# Run progress: 10.42% complete, ETA 00:25:38
# Fork: 2 of 2
# Warmup Iteration   1: 1100.065 ms/op
# Warmup Iteration   2: 501.121 ms/op
Iteration   1: 477.213 ms/op
Iteration   2: 476.795 ms/op
Iteration   3: 465.369 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  472.726 ±(99.9%) 17.543 ms/op [Average]
  (min, avg, max) = (465.369, 472.726, 480.092), stdev = 6.256
  CI (99.9%): [455.183, 490.268] (assumes normal distribution)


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

# Run progress: 11.11% complete, ETA 00:25:23
# Fork: 1 of 2
# Warmup Iteration   1: 2320.777 ms/op
# Warmup Iteration   2: 1113.870 ms/op
Iteration   1: 1104.305 ms/op
Iteration   2: 1079.504 ms/op
Iteration   3: 1059.899 ms/op

# Run progress: 11.81% complete, ETA 00:25:07
# Fork: 2 of 2
# Warmup Iteration   1: 2440.936 ms/op
# Warmup Iteration   2: 1158.150 ms/op
Iteration   1: 1116.394 ms/op
Iteration   2: 1081.035 ms/op
Iteration   3: 1065.619 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  1084.459 ±(99.9%) 61.541 ms/op [Average]
  (min, avg, max) = (1059.899, 1084.459, 1116.394), stdev = 21.946
  CI (99.9%): [1022.918, 1146.000] (assumes normal distribution)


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

# Run progress: 12.50% complete, ETA 00:24:52
# Fork: 1 of 2
# Warmup Iteration   1: 0.076 ms/op
# Warmup Iteration   2: 0.047 ms/op
Iteration   1: 0.047 ms/op
Iteration   2: 0.047 ms/op
Iteration   3: 0.047 ms/op

# Run progress: 13.19% complete, ETA 00:24:30
# Fork: 2 of 2
# Warmup Iteration   1: 0.074 ms/op
# Warmup Iteration   2: 0.047 ms/op
Iteration   1: 0.047 ms/op
Iteration   2: 0.047 ms/op
Iteration   3: 0.047 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.047 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.047, 0.047, 0.047), stdev = 0.001
  CI (99.9%): [0.046, 0.047] (assumes normal distribution)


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

# Run progress: 13.89% complete, ETA 00:24:09
# Fork: 1 of 2
# Warmup Iteration   1: 3.791 ms/op
# Warmup Iteration   2: 2.683 ms/op
Iteration   1: 2.683 ms/op
Iteration   2: 2.671 ms/op
Iteration   3: 2.668 ms/op

# Run progress: 14.58% complete, ETA 00:23:49
# Fork: 2 of 2
# Warmup Iteration   1: 3.678 ms/op
# Warmup Iteration   2: 2.678 ms/op
Iteration   1: 2.682 ms/op
Iteration   2: 2.665 ms/op
Iteration   3: 2.678 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  2.675 ±(99.9%) 0.022 ms/op [Average]
  (min, avg, max) = (2.665, 2.675, 2.683), stdev = 0.008
  CI (99.9%): [2.653, 2.696] (assumes normal distribution)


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

# Run progress: 15.28% complete, ETA 00:23:30
# Fork: 1 of 2
# Warmup Iteration   1: 1.023 ms/op
# Warmup Iteration   2: 0.761 ms/op
Iteration   1: 0.750 ms/op
Iteration   2: 0.749 ms/op
Iteration   3: 0.751 ms/op

# Run progress: 15.97% complete, ETA 00:23:11
# Fork: 2 of 2
# Warmup Iteration   1: 0.998 ms/op
# Warmup Iteration   2: 0.761 ms/op
Iteration   1: 0.749 ms/op
Iteration   2: 0.748 ms/op
Iteration   3: 0.760 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.751 ±(99.9%) 0.013 ms/op [Average]
  (min, avg, max) = (0.748, 0.751, 0.760), stdev = 0.004
  CI (99.9%): [0.738, 0.764] (assumes normal distribution)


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

# Run progress: 16.67% complete, ETA 00:22:54
# Fork: 1 of 2
# Warmup Iteration   1: 2.423 ms/op
# Warmup Iteration   2: 1.860 ms/op
Iteration   1: 1.834 ms/op
Iteration   2: 1.828 ms/op
Iteration   3: 1.827 ms/op

# Run progress: 17.36% complete, ETA 00:22:36
# Fork: 2 of 2
# Warmup Iteration   1: 2.492 ms/op
# Warmup Iteration   2: 1.861 ms/op
Iteration   1: 1.843 ms/op
Iteration   2: 1.830 ms/op
Iteration   3: 1.825 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  1.831 ±(99.9%) 0.018 ms/op [Average]
  (min, avg, max) = (1.825, 1.831, 1.843), stdev = 0.006
  CI (99.9%): [1.813, 1.849] (assumes normal distribution)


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

# Run progress: 18.06% complete, ETA 00:22:20
# Fork: 1 of 2
# Warmup Iteration   1: 170.788 ms/op
# Warmup Iteration   2: 34.790 ms/op
Iteration   1: 20.973 ms/op
Iteration   2: 19.443 ms/op
Iteration   3: 19.498 ms/op

# Run progress: 18.75% complete, ETA 00:22:04
# Fork: 2 of 2
# Warmup Iteration   1: 157.165 ms/op
# Warmup Iteration   2: 46.367 ms/op
Iteration   1: 36.973 ms/op
Iteration   2: 19.917 ms/op
Iteration   3: 18.218 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  22.504 ±(99.9%) 20.032 ms/op [Average]
  (min, avg, max) = (18.218, 22.504, 36.973), stdev = 7.144
  CI (99.9%): [2.472, 42.536] (assumes normal distribution)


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

# Run progress: 19.44% complete, ETA 00:21:49
# Fork: 1 of 2
# Warmup Iteration   1: 1180.857 ms/op
# Warmup Iteration   2: 329.787 ms/op
Iteration   1: 256.646 ms/op
Iteration   2: 237.128 ms/op
Iteration   3: 229.450 ms/op

# Run progress: 20.14% complete, ETA 00:21:37
# Fork: 2 of 2
# Warmup Iteration   1: 1183.424 ms/op
# Warmup Iteration   2: 315.403 ms/op
Iteration   1: 252.727 ms/op
Iteration   2: 260.024 ms/op
Iteration   3: 235.651 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  245.271 ±(99.9%) 35.731 ms/op [Average]
  (min, avg, max) = (229.450, 245.271, 260.024), stdev = 12.742
  CI (99.9%): [209.540, 281.002] (assumes normal distribution)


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

# Run progress: 20.83% complete, ETA 00:21:25
# Fork: 1 of 2
# Warmup Iteration   1: 2129.832 ms/op
# Warmup Iteration   2: 526.975 ms/op
Iteration   1: 421.804 ms/op
Iteration   2: 399.178 ms/op
Iteration   3: 400.233 ms/op

# Run progress: 21.53% complete, ETA 00:21:13
# Fork: 2 of 2
# Warmup Iteration   1: 2146.137 ms/op
# Warmup Iteration   2: 552.883 ms/op
Iteration   1: 418.072 ms/op
Iteration   2: 403.274 ms/op
Iteration   3: 379.529 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  403.682 ±(99.9%) 42.550 ms/op [Average]
  (min, avg, max) = (379.529, 403.682, 421.804), stdev = 15.174
  CI (99.9%): [361.132, 446.231] (assumes normal distribution)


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

# Run progress: 22.22% complete, ETA 00:21:01
# Fork: 1 of 2
# Warmup Iteration   1: 2206.888 ms/op
# Warmup Iteration   2: 598.772 ms/op
Iteration   1: 421.301 ms/op
Iteration   2: 380.198 ms/op
Iteration   3: 405.366 ms/op

# Run progress: 22.92% complete, ETA 00:20:50
# Fork: 2 of 2
# Warmup Iteration   1: 2122.996 ms/op
# Warmup Iteration   2: 523.633 ms/op
Iteration   1: 406.276 ms/op
Iteration   2: 386.240 ms/op
Iteration   3: 382.943 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  397.054 ±(99.9%) 45.944 ms/op [Average]
  (min, avg, max) = (380.198, 397.054, 421.301), stdev = 16.384
  CI (99.9%): [351.110, 442.998] (assumes normal distribution)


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

# Run progress: 23.61% complete, ETA 00:20:38
# Fork: 1 of 2
# Warmup Iteration   1: 2065.114 ms/op
# Warmup Iteration   2: 567.087 ms/op
Iteration   1: 345.543 ms/op
Iteration   2: 335.586 ms/op
Iteration   3: 318.700 ms/op

# Run progress: 24.31% complete, ETA 00:20:26
# Fork: 2 of 2
# Warmup Iteration   1: 2119.291 ms/op
# Warmup Iteration   2: 509.508 ms/op
Iteration   1: 358.097 ms/op
Iteration   2: 337.646 ms/op
Iteration   3: 320.656 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  336.038 ±(99.9%) 41.912 ms/op [Average]
  (min, avg, max) = (318.700, 336.038, 358.097), stdev = 14.946
  CI (99.9%): [294.126, 377.950] (assumes normal distribution)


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

# Run progress: 25.00% complete, ETA 00:20:13
# Fork: 1 of 2
# Warmup Iteration   1: 2612.619 ms/op
# Warmup Iteration   2: 782.457 ms/op
Iteration   1: 678.817 ms/op
Iteration   2: 528.194 ms/op
Iteration   3: 501.848 ms/op

# Run progress: 25.69% complete, ETA 00:20:02
# Fork: 2 of 2
# Warmup Iteration   1: 2568.992 ms/op
# Warmup Iteration   2: 720.266 ms/op
Iteration   1: 700.139 ms/op
Iteration   2: 616.393 ms/op
Iteration   3: 518.279 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  590.612 ±(99.9%) 242.681 ms/op [Average]
  (min, avg, max) = (501.848, 590.612, 700.139), stdev = 86.543
  CI (99.9%): [347.930, 833.293] (assumes normal distribution)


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

# Run progress: 26.39% complete, ETA 00:19:52
# Fork: 1 of 2
# Warmup Iteration   1: 2172.926 ms/op
# Warmup Iteration   2: 529.935 ms/op
Iteration   1: 429.427 ms/op
Iteration   2: 389.146 ms/op
Iteration   3: 391.824 ms/op

# Run progress: 27.08% complete, ETA 00:19:41
# Fork: 2 of 2
# Warmup Iteration   1: 2254.541 ms/op
# Warmup Iteration   2: 592.913 ms/op
Iteration   1: 413.220 ms/op
Iteration   2: 383.543 ms/op
Iteration   3: 383.671 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  398.472 ±(99.9%) 52.444 ms/op [Average]
  (min, avg, max) = (383.543, 398.472, 429.427), stdev = 18.702
  CI (99.9%): [346.028, 450.915] (assumes normal distribution)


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

# Run progress: 27.78% complete, ETA 00:19:31
# Fork: 1 of 2
# Warmup Iteration   1: 2064.820 ms/op
# Warmup Iteration   2: 456.032 ms/op
Iteration   1: 345.329 ms/op
Iteration   2: 313.783 ms/op
Iteration   3: 301.317 ms/op

# Run progress: 28.47% complete, ETA 00:19:19
# Fork: 2 of 2
# Warmup Iteration   1: 2021.342 ms/op
# Warmup Iteration   2: 467.954 ms/op
Iteration   1: 318.372 ms/op
Iteration   2: 304.033 ms/op
Iteration   3: 307.395 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  315.038 ±(99.9%) 45.182 ms/op [Average]
  (min, avg, max) = (301.317, 315.038, 345.329), stdev = 16.112
  CI (99.9%): [269.856, 360.220] (assumes normal distribution)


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

# Run progress: 29.17% complete, ETA 00:19:07
# Fork: 1 of 2
# Warmup Iteration   1: 2683.923 ms/op
# Warmup Iteration   2: 1010.374 ms/op
Iteration   1: 791.192 ms/op
Iteration   2: 772.441 ms/op
Iteration   3: 738.482 ms/op

# Run progress: 29.86% complete, ETA 00:18:58
# Fork: 2 of 2
# Warmup Iteration   1: 2861.404 ms/op
# Warmup Iteration   2: 1066.821 ms/op
Iteration   1: 793.117 ms/op
Iteration   2: 734.641 ms/op
Iteration   3: 744.299 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  762.362 ±(99.9%) 74.653 ms/op [Average]
  (min, avg, max) = (734.641, 762.362, 793.117), stdev = 26.622
  CI (99.9%): [687.710, 837.015] (assumes normal distribution)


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

# Run progress: 30.56% complete, ETA 00:18:48
# Fork: 1 of 2
# Warmup Iteration   1: 2841.514 ms/op
# Warmup Iteration   2: 1117.207 ms/op
Iteration   1: 1045.590 ms/op
Iteration   2: 959.256 ms/op
Iteration   3: 935.830 ms/op

# Run progress: 31.25% complete, ETA 00:18:41
# Fork: 2 of 2
# Warmup Iteration   1: 2833.967 ms/op
# Warmup Iteration   2: 1095.724 ms/op
Iteration   1: 1051.741 ms/op
Iteration   2: 1016.439 ms/op
Iteration   3: 933.517 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  990.395 ±(99.9%) 151.894 ms/op [Average]
  (min, avg, max) = (933.517, 990.395, 1051.741), stdev = 54.167
  CI (99.9%): [838.502, 1142.289] (assumes normal distribution)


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

# Run progress: 31.94% complete, ETA 00:18:32
# Fork: 1 of 2
# Warmup Iteration   1: 3203.202 ms/op
# Warmup Iteration   2: 1126.516 ms/op
Iteration   1: 1027.734 ms/op
Iteration   2: 939.980 ms/op
Iteration   3: 921.081 ms/op

# Run progress: 32.64% complete, ETA 00:18:24
# Fork: 2 of 2
# Warmup Iteration   1: 2976.228 ms/op
# Warmup Iteration   2: 1131.783 ms/op
Iteration   1: 1066.661 ms/op
Iteration   2: 941.193 ms/op
Iteration   3: 921.848 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  969.750 ±(99.9%) 173.402 ms/op [Average]
  (min, avg, max) = (921.081, 969.750, 1066.661), stdev = 61.837
  CI (99.9%): [796.347, 1143.152] (assumes normal distribution)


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

# Run progress: 33.33% complete, ETA 00:18:17
# Fork: 1 of 2
# Warmup Iteration   1: 2729.485 ms/op
# Warmup Iteration   2: 1034.387 ms/op
Iteration   1: 884.418 ms/op
Iteration   2: 851.873 ms/op
Iteration   3: 829.563 ms/op

# Run progress: 34.03% complete, ETA 00:18:08
# Fork: 2 of 2
# Warmup Iteration   1: 2999.861 ms/op
# Warmup Iteration   2: 956.950 ms/op
Iteration   1: 887.465 ms/op
Iteration   2: 846.005 ms/op
Iteration   3: 824.967 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  854.049 ±(99.9%) 74.758 ms/op [Average]
  (min, avg, max) = (824.967, 854.049, 887.465), stdev = 26.659
  CI (99.9%): [779.290, 928.807] (assumes normal distribution)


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

# Run progress: 34.72% complete, ETA 00:18:01
# Fork: 1 of 2
# Warmup Iteration   1: 3492.319 ms/op
# Warmup Iteration   2: 1398.352 ms/op
Iteration   1: 1082.839 ms/op
Iteration   2: 1101.268 ms/op
Iteration   3: 1000.794 ms/op

# Run progress: 35.42% complete, ETA 00:17:52
# Fork: 2 of 2
# Warmup Iteration   1: 3158.286 ms/op
# Warmup Iteration   2: 1222.702 ms/op
Iteration   1: 1184.834 ms/op
Iteration   2: 1103.098 ms/op
Iteration   3: 1091.500 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1094.055 ±(99.9%) 164.491 ms/op [Average]
  (min, avg, max) = (1000.794, 1094.055, 1184.834), stdev = 58.659
  CI (99.9%): [929.564, 1258.547] (assumes normal distribution)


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

# Run progress: 36.11% complete, ETA 00:17:42
# Fork: 1 of 2
# Warmup Iteration   1: 2819.952 ms/op
# Warmup Iteration   2: 1136.952 ms/op
Iteration   1: 966.824 ms/op
Iteration   2: 934.523 ms/op
Iteration   3: 911.806 ms/op

# Run progress: 36.81% complete, ETA 00:17:35
# Fork: 2 of 2
# Warmup Iteration   1: 2805.023 ms/op
# Warmup Iteration   2: 1099.043 ms/op
Iteration   1: 1019.635 ms/op
Iteration   2: 946.171 ms/op
Iteration   3: 916.589 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  949.258 ±(99.9%) 111.874 ms/op [Average]
  (min, avg, max) = (911.806, 949.258, 1019.635), stdev = 39.895
  CI (99.9%): [837.384, 1061.132] (assumes normal distribution)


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

# Run progress: 37.50% complete, ETA 00:17:25
# Fork: 1 of 2
# Warmup Iteration   1: 2742.931 ms/op
# Warmup Iteration   2: 1144.348 ms/op
Iteration   1: 933.596 ms/op
Iteration   2: 880.872 ms/op
Iteration   3: 851.662 ms/op

# Run progress: 38.19% complete, ETA 00:17:16
# Fork: 2 of 2
# Warmup Iteration   1: 2766.148 ms/op
# Warmup Iteration   2: 1057.519 ms/op
Iteration   1: 916.255 ms/op
Iteration   2: 875.763 ms/op
Iteration   3: 847.988 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  884.356 ±(99.9%) 96.487 ms/op [Average]
  (min, avg, max) = (847.988, 884.356, 933.596), stdev = 34.408
  CI (99.9%): [787.869, 980.843] (assumes normal distribution)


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

# Run progress: 38.89% complete, ETA 00:17:07
# Fork: 1 of 2
# Warmup Iteration   1: 698.786 ms/op
# Warmup Iteration   2: 121.059 ms/op
Iteration   1: 89.923 ms/op
Iteration   2: 78.699 ms/op
Iteration   3: 74.921 ms/op

# Run progress: 39.58% complete, ETA 00:16:53
# Fork: 2 of 2
# Warmup Iteration   1: 669.796 ms/op
# Warmup Iteration   2: 109.467 ms/op
Iteration   1: 84.096 ms/op
Iteration   2: 82.513 ms/op
Iteration   3: 75.915 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  81.011 ±(99.9%) 15.843 ms/op [Average]
  (min, avg, max) = (74.921, 81.011, 89.923), stdev = 5.650
  CI (99.9%): [65.168, 96.854] (assumes normal distribution)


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

# Run progress: 40.28% complete, ETA 00:16:40
# Fork: 1 of 2
# Warmup Iteration   1: 1160.917 ms/op
# Warmup Iteration   2: 336.726 ms/op
Iteration   1: 271.474 ms/op
Iteration   2: 261.148 ms/op
Iteration   3: 252.652 ms/op

# Run progress: 40.97% complete, ETA 00:16:27
# Fork: 2 of 2
# Warmup Iteration   1: 2015.097 ms/op
# Warmup Iteration   2: 407.866 ms/op
Iteration   1: 277.352 ms/op
Iteration   2: 256.875 ms/op
Iteration   3: 250.229 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  261.621 ±(99.9%) 30.137 ms/op [Average]
  (min, avg, max) = (250.229, 261.621, 277.352), stdev = 10.747
  CI (99.9%): [231.484, 291.759] (assumes normal distribution)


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

# Run progress: 41.67% complete, ETA 00:16:14
# Fork: 1 of 2
# Warmup Iteration   1: 2072.771 ms/op
# Warmup Iteration   2: 367.694 ms/op
Iteration   1: 269.716 ms/op
Iteration   2: 255.304 ms/op
Iteration   3: 247.700 ms/op

# Run progress: 42.36% complete, ETA 00:16:02
# Fork: 2 of 2
# Warmup Iteration   1: 2040.826 ms/op
# Warmup Iteration   2: 404.607 ms/op
Iteration   1: 270.515 ms/op
Iteration   2: 262.381 ms/op
Iteration   3: 250.368 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  259.331 ±(99.9%) 27.304 ms/op [Average]
  (min, avg, max) = (247.700, 259.331, 270.515), stdev = 9.737
  CI (99.9%): [232.026, 286.635] (assumes normal distribution)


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

# Run progress: 43.06% complete, ETA 00:15:49
# Fork: 1 of 2
# Warmup Iteration   1: 1004.598 ms/op
# Warmup Iteration   2: 170.371 ms/op
Iteration   1: 131.697 ms/op
Iteration   2: 123.217 ms/op
Iteration   3: 121.535 ms/op

# Run progress: 43.75% complete, ETA 00:15:36
# Fork: 2 of 2
# Warmup Iteration   1: 728.274 ms/op
# Warmup Iteration   2: 172.885 ms/op
Iteration   1: 129.172 ms/op
Iteration   2: 120.827 ms/op
Iteration   3: 120.368 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  124.469 ±(99.9%) 13.426 ms/op [Average]
  (min, avg, max) = (120.368, 124.469, 131.697), stdev = 4.788
  CI (99.9%): [111.043, 137.896] (assumes normal distribution)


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

# Run progress: 44.44% complete, ETA 00:15:23
# Fork: 1 of 2
# Warmup Iteration   1: 252.328 ms/op
# Warmup Iteration   2: 47.963 ms/op
Iteration   1: 36.961 ms/op
Iteration   2: 32.184 ms/op
Iteration   3: 31.999 ms/op

# Run progress: 45.14% complete, ETA 00:15:10
# Fork: 2 of 2
# Warmup Iteration   1: 253.338 ms/op
# Warmup Iteration   2: 47.994 ms/op
Iteration   1: 31.389 ms/op
Iteration   2: 25.128 ms/op
Iteration   3: 20.814 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  29.746 ±(99.9%) 16.201 ms/op [Average]
  (min, avg, max) = (20.814, 29.746, 36.961), stdev = 5.777
  CI (99.9%): [13.545, 45.947] (assumes normal distribution)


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

# Run progress: 45.83% complete, ETA 00:14:58
# Fork: 1 of 2
# Warmup Iteration   1: 504.553 ms/op
# Warmup Iteration   2: 73.257 ms/op
Iteration   1: 61.940 ms/op
Iteration   2: 48.287 ms/op
Iteration   3: 41.236 ms/op

# Run progress: 46.53% complete, ETA 00:14:45
# Fork: 2 of 2
# Warmup Iteration   1: 419.459 ms/op
# Warmup Iteration   2: 70.580 ms/op
Iteration   1: 49.880 ms/op
Iteration   2: 49.450 ms/op
Iteration   3: 43.337 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  49.022 ±(99.9%) 20.271 ms/op [Average]
  (min, avg, max) = (41.236, 49.022, 61.940), stdev = 7.229
  CI (99.9%): [28.751, 69.292] (assumes normal distribution)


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

# Run progress: 47.22% complete, ETA 00:14:32
# Fork: 1 of 2
# Warmup Iteration   1: 257.198 ms/op
# Warmup Iteration   2: 48.547 ms/op
Iteration   1: 39.455 ms/op
Iteration   2: 29.022 ms/op
Iteration   3: 28.399 ms/op

# Run progress: 47.92% complete, ETA 00:14:20
# Fork: 2 of 2
# Warmup Iteration   1: 206.110 ms/op
# Warmup Iteration   2: 47.295 ms/op
Iteration   1: 38.562 ms/op
Iteration   2: 28.318 ms/op
Iteration   3: 23.365 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  31.187 ±(99.9%) 17.940 ms/op [Average]
  (min, avg, max) = (23.365, 31.187, 39.455), stdev = 6.397
  CI (99.9%): [13.247, 49.127] (assumes normal distribution)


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

# Run progress: 48.61% complete, ETA 00:14:07
# Fork: 1 of 2
# Warmup Iteration   1: 1240.750 ms/op
# Warmup Iteration   2: 311.149 ms/op
Iteration   1: 233.953 ms/op
Iteration   2: 228.370 ms/op
Iteration   3: 219.324 ms/op

# Run progress: 49.31% complete, ETA 00:13:55
# Fork: 2 of 2
# Warmup Iteration   1: 1232.380 ms/op
# Warmup Iteration   2: 312.016 ms/op
Iteration   1: 245.077 ms/op
Iteration   2: 222.945 ms/op
Iteration   3: 220.943 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  228.436 ±(99.9%) 27.380 ms/op [Average]
  (min, avg, max) = (219.324, 228.436, 245.077), stdev = 9.764
  CI (99.9%): [201.055, 255.816] (assumes normal distribution)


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

# Run progress: 50.00% complete, ETA 00:13:44
# Fork: 1 of 2
# Warmup Iteration   1: 2143.611 ms/op
# Warmup Iteration   2: 545.646 ms/op
Iteration   1: 391.327 ms/op
Iteration   2: 363.273 ms/op
Iteration   3: 359.174 ms/op

# Run progress: 50.69% complete, ETA 00:13:32
# Fork: 2 of 2
# Warmup Iteration   1: 2124.801 ms/op
# Warmup Iteration   2: 529.339 ms/op
Iteration   1: 383.981 ms/op
Iteration   2: 369.493 ms/op
Iteration   3: 359.520 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  371.128 ±(99.9%) 37.939 ms/op [Average]
  (min, avg, max) = (359.174, 371.128, 391.327), stdev = 13.529
  CI (99.9%): [333.190, 409.067] (assumes normal distribution)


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

# Run progress: 51.39% complete, ETA 00:13:20
# Fork: 1 of 2
# Warmup Iteration   1: 2150.162 ms/op
# Warmup Iteration   2: 586.930 ms/op
Iteration   1: 378.642 ms/op
Iteration   2: 373.883 ms/op
Iteration   3: 363.161 ms/op

# Run progress: 52.08% complete, ETA 00:13:09
# Fork: 2 of 2
# Warmup Iteration   1: 2088.919 ms/op
# Warmup Iteration   2: 528.548 ms/op
Iteration   1: 382.761 ms/op
Iteration   2: 367.574 ms/op
Iteration   3: 363.491 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  371.585 ±(99.9%) 22.869 ms/op [Average]
  (min, avg, max) = (363.161, 371.585, 382.761), stdev = 8.155
  CI (99.9%): [348.717, 394.454] (assumes normal distribution)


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

# Run progress: 52.78% complete, ETA 00:12:57
# Fork: 1 of 2
# Warmup Iteration   1: 2101.839 ms/op
# Warmup Iteration   2: 512.219 ms/op
Iteration   1: 372.527 ms/op
Iteration   2: 344.322 ms/op
Iteration   3: 338.437 ms/op

# Run progress: 53.47% complete, ETA 00:12:45
# Fork: 2 of 2
# Warmup Iteration   1: 2117.805 ms/op
# Warmup Iteration   2: 440.729 ms/op
Iteration   1: 361.676 ms/op
Iteration   2: 340.029 ms/op
Iteration   3: 335.130 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  348.687 ±(99.9%) 41.968 ms/op [Average]
  (min, avg, max) = (335.130, 348.687, 372.527), stdev = 14.966
  CI (99.9%): [306.719, 390.655] (assumes normal distribution)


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

# Run progress: 54.17% complete, ETA 00:12:33
# Fork: 1 of 2
# Warmup Iteration   1: 255.316 ms/op
# Warmup Iteration   2: 53.493 ms/op
Iteration   1: 37.160 ms/op
Iteration   2: 31.586 ms/op
Iteration   3: 30.257 ms/op

# Run progress: 54.86% complete, ETA 00:12:21
# Fork: 2 of 2
# Warmup Iteration   1: 335.264 ms/op
# Warmup Iteration   2: 57.819 ms/op
Iteration   1: 43.977 ms/op
Iteration   2: 37.960 ms/op
Iteration   3: 40.263 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  36.867 ±(99.9%) 14.568 ms/op [Average]
  (min, avg, max) = (30.257, 36.867, 43.977), stdev = 5.195
  CI (99.9%): [22.299, 51.435] (assumes normal distribution)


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

# Run progress: 55.56% complete, ETA 00:12:09
# Fork: 1 of 2
# Warmup Iteration   1: 1109.899 ms/op
# Warmup Iteration   2: 216.154 ms/op
Iteration   1: 174.069 ms/op
Iteration   2: 150.052 ms/op
Iteration   3: 154.796 ms/op

# Run progress: 56.25% complete, ETA 00:11:57
# Fork: 2 of 2
# Warmup Iteration   1: 1080.468 ms/op
# Warmup Iteration   2: 269.187 ms/op
Iteration   1: 179.282 ms/op
Iteration   2: 155.830 ms/op
Iteration   3: 149.042 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  160.512 ±(99.9%) 36.166 ms/op [Average]
  (min, avg, max) = (149.042, 160.512, 179.282), stdev = 12.897
  CI (99.9%): [124.346, 196.678] (assumes normal distribution)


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

# Run progress: 56.94% complete, ETA 00:11:45
# Fork: 1 of 2
# Warmup Iteration   1: 256.246 ms/op
# Warmup Iteration   2: 54.810 ms/op
Iteration   1: 44.152 ms/op
Iteration   2: 32.859 ms/op
Iteration   3: 43.152 ms/op

# Run progress: 57.64% complete, ETA 00:11:33
# Fork: 2 of 2
# Warmup Iteration   1: 336.202 ms/op
# Warmup Iteration   2: 52.176 ms/op
Iteration   1: 46.309 ms/op
Iteration   2: 47.123 ms/op
Iteration   3: 43.028 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  42.771 ±(99.9%) 14.399 ms/op [Average]
  (min, avg, max) = (32.859, 42.771, 47.123), stdev = 5.135
  CI (99.9%): [28.372, 57.169] (assumes normal distribution)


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

# Run progress: 58.33% complete, ETA 00:11:21
# Fork: 1 of 2
# Warmup Iteration   1: 520.234 ms/op
# Warmup Iteration   2: 124.302 ms/op
Iteration   1: 96.850 ms/op
Iteration   2: 86.304 ms/op
Iteration   3: 81.936 ms/op

# Run progress: 59.03% complete, ETA 00:11:09
# Fork: 2 of 2
# Warmup Iteration   1: 671.128 ms/op
# Warmup Iteration   2: 119.111 ms/op
Iteration   1: 92.784 ms/op
Iteration   2: 93.299 ms/op
Iteration   3: 85.280 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  89.409 ±(99.9%) 16.081 ms/op [Average]
  (min, avg, max) = (81.936, 89.409, 96.850), stdev = 5.735
  CI (99.9%): [73.327, 105.490] (assumes normal distribution)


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

# Run progress: 59.72% complete, ETA 00:10:57
# Fork: 1 of 2
# Warmup Iteration   1: 1070.254 ms/op
# Warmup Iteration   2: 261.748 ms/op
Iteration   1: 197.104 ms/op
Iteration   2: 186.428 ms/op
Iteration   3: 184.630 ms/op

# Run progress: 60.42% complete, ETA 00:10:46
# Fork: 2 of 2
# Warmup Iteration   1: 1089.578 ms/op
# Warmup Iteration   2: 258.802 ms/op
Iteration   1: 207.301 ms/op
Iteration   2: 185.386 ms/op
Iteration   3: 185.640 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  191.081 ±(99.9%) 25.843 ms/op [Average]
  (min, avg, max) = (184.630, 191.081, 207.301), stdev = 9.216
  CI (99.9%): [165.238, 216.924] (assumes normal distribution)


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

# Run progress: 61.11% complete, ETA 00:10:34
# Fork: 1 of 2
# Warmup Iteration   1: 1125.067 ms/op
# Warmup Iteration   2: 252.782 ms/op
Iteration   1: 200.766 ms/op
Iteration   2: 188.612 ms/op
Iteration   3: 187.486 ms/op

# Run progress: 61.81% complete, ETA 00:10:22
# Fork: 2 of 2
# Warmup Iteration   1: 1103.540 ms/op
# Warmup Iteration   2: 270.346 ms/op
Iteration   1: 197.346 ms/op
Iteration   2: 186.956 ms/op
Iteration   3: 183.558 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  190.787 ±(99.9%) 18.818 ms/op [Average]
  (min, avg, max) = (183.558, 190.787, 200.766), stdev = 6.711
  CI (99.9%): [171.969, 209.606] (assumes normal distribution)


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

# Run progress: 62.50% complete, ETA 00:10:10
# Fork: 1 of 2
# Warmup Iteration   1: 1035.079 ms/op
# Warmup Iteration   2: 223.794 ms/op
Iteration   1: 163.191 ms/op
Iteration   2: 152.457 ms/op
Iteration   3: 150.404 ms/op

# Run progress: 63.19% complete, ETA 00:09:59
# Fork: 2 of 2
# Warmup Iteration   1: 1025.335 ms/op
# Warmup Iteration   2: 209.463 ms/op
Iteration   1: 160.572 ms/op
Iteration   2: 156.183 ms/op
Iteration   3: 149.863 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  155.445 ±(99.9%) 15.478 ms/op [Average]
  (min, avg, max) = (149.863, 155.445, 163.191), stdev = 5.520
  CI (99.9%): [139.967, 170.923] (assumes normal distribution)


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

# Run progress: 63.89% complete, ETA 00:09:47
# Fork: 1 of 2
# Warmup Iteration   1: 1185.096 ms/op
# Warmup Iteration   2: 414.331 ms/op
Iteration   1: 332.862 ms/op
Iteration   2: 257.186 ms/op
Iteration   3: 236.859 ms/op

# Run progress: 64.58% complete, ETA 00:09:36
# Fork: 2 of 2
# Warmup Iteration   1: 1187.855 ms/op
# Warmup Iteration   2: 311.101 ms/op
Iteration   1: 269.749 ms/op
Iteration   2: 265.046 ms/op
Iteration   3: 250.310 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  268.669 ±(99.9%) 93.979 ms/op [Average]
  (min, avg, max) = (236.859, 268.669, 332.862), stdev = 33.514
  CI (99.9%): [174.690, 362.647] (assumes normal distribution)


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

# Run progress: 65.28% complete, ETA 00:09:24
# Fork: 1 of 2
# Warmup Iteration   1: 1012.195 ms/op
# Warmup Iteration   2: 267.606 ms/op
Iteration   1: 204.013 ms/op
Iteration   2: 187.292 ms/op
Iteration   3: 184.208 ms/op

# Run progress: 65.97% complete, ETA 00:09:13
# Fork: 2 of 2
# Warmup Iteration   1: 784.645 ms/op
# Warmup Iteration   2: 236.148 ms/op
Iteration   1: 192.161 ms/op
Iteration   2: 184.053 ms/op
Iteration   3: 182.248 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  188.996 ±(99.9%) 22.827 ms/op [Average]
  (min, avg, max) = (182.248, 188.996, 204.013), stdev = 8.140
  CI (99.9%): [166.169, 211.823] (assumes normal distribution)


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

# Run progress: 66.67% complete, ETA 00:09:01
# Fork: 1 of 2
# Warmup Iteration   1: 1029.731 ms/op
# Warmup Iteration   2: 218.441 ms/op
Iteration   1: 154.747 ms/op
Iteration   2: 143.466 ms/op
Iteration   3: 141.672 ms/op

# Run progress: 67.36% complete, ETA 00:08:50
# Fork: 2 of 2
# Warmup Iteration   1: 1024.825 ms/op
# Warmup Iteration   2: 213.989 ms/op
Iteration   1: 154.378 ms/op
Iteration   2: 143.303 ms/op
Iteration   3: 141.657 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  146.537 ±(99.9%) 17.568 ms/op [Average]
  (min, avg, max) = (141.657, 146.537, 154.747), stdev = 6.265
  CI (99.9%): [128.969, 164.105] (assumes normal distribution)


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

# Run progress: 68.06% complete, ETA 00:08:38
# Fork: 1 of 2
# Warmup Iteration   1: 29.479 ms/op
# Warmup Iteration   2: 10.310 ms/op
Iteration   1: 9.251 ms/op
Iteration   2: 8.841 ms/op
Iteration   3: 9.291 ms/op

# Run progress: 68.75% complete, ETA 00:08:27
# Fork: 2 of 2
# Warmup Iteration   1: 31.295 ms/op
# Warmup Iteration   2: 10.914 ms/op
Iteration   1: 9.187 ms/op
Iteration   2: 8.947 ms/op
Iteration   3: 9.038 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  9.093 ±(99.9%) 0.503 ms/op [Average]
  (min, avg, max) = (8.841, 9.093, 9.291), stdev = 0.179
  CI (99.9%): [8.590, 9.596] (assumes normal distribution)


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

# Run progress: 69.44% complete, ETA 00:08:17
# Fork: 1 of 2
# Warmup Iteration   1: 40.345 ms/op
# Warmup Iteration   2: 21.473 ms/op
Iteration   1: 20.416 ms/op
Iteration   2: 20.636 ms/op
Iteration   3: 20.218 ms/op

# Run progress: 70.14% complete, ETA 00:08:06
# Fork: 2 of 2
# Warmup Iteration   1: 28.111 ms/op
# Warmup Iteration   2: 21.009 ms/op
Iteration   1: 20.486 ms/op
Iteration   2: 20.345 ms/op
Iteration   3: 20.383 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  20.414 ±(99.9%) 0.394 ms/op [Average]
  (min, avg, max) = (20.218, 20.414, 20.636), stdev = 0.141
  CI (99.9%): [20.020, 20.808] (assumes normal distribution)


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

# Run progress: 70.83% complete, ETA 00:07:55
# Fork: 1 of 2
# Warmup Iteration   1: 11.943 ms/op
# Warmup Iteration   2: 5.344 ms/op
Iteration   1: 4.696 ms/op
Iteration   2: 4.530 ms/op
Iteration   3: 4.469 ms/op

# Run progress: 71.53% complete, ETA 00:07:44
# Fork: 2 of 2
# Warmup Iteration   1: 10.513 ms/op
# Warmup Iteration   2: 6.001 ms/op
Iteration   1: 4.727 ms/op
Iteration   2: 4.496 ms/op
Iteration   3: 4.491 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  4.568 ±(99.9%) 0.317 ms/op [Average]
  (min, avg, max) = (4.469, 4.568, 4.727), stdev = 0.113
  CI (99.9%): [4.252, 4.885] (assumes normal distribution)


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

# Run progress: 72.22% complete, ETA 00:07:33
# Fork: 1 of 2
# Warmup Iteration   1: 33.494 ms/op
# Warmup Iteration   2: 21.616 ms/op
Iteration   1: 19.250 ms/op
Iteration   2: 18.090 ms/op
Iteration   3: 17.879 ms/op

# Run progress: 72.92% complete, ETA 00:07:22
# Fork: 2 of 2
# Warmup Iteration   1: 33.703 ms/op
# Warmup Iteration   2: 29.149 ms/op
Iteration   1: 19.068 ms/op
Iteration   2: 18.388 ms/op
Iteration   3: 18.340 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  18.503 ±(99.9%) 1.525 ms/op [Average]
  (min, avg, max) = (17.879, 18.503, 19.250), stdev = 0.544
  CI (99.9%): [16.978, 20.027] (assumes normal distribution)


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

# Run progress: 73.61% complete, ETA 00:07:11
# Fork: 1 of 2
# Warmup Iteration   1: 91.208 ms/op
# Warmup Iteration   2: 52.957 ms/op
Iteration   1: 38.758 ms/op
Iteration   2: 36.503 ms/op
Iteration   3: 36.045 ms/op

# Run progress: 74.31% complete, ETA 00:07:00
# Fork: 2 of 2
# Warmup Iteration   1: 88.110 ms/op
# Warmup Iteration   2: 39.536 ms/op
Iteration   1: 36.769 ms/op
Iteration   2: 35.849 ms/op
Iteration   3: 35.627 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  36.592 ±(99.9%) 3.201 ms/op [Average]
  (min, avg, max) = (35.627, 36.592, 38.758), stdev = 1.141
  CI (99.9%): [33.391, 39.792] (assumes normal distribution)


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

# Run progress: 75.00% complete, ETA 00:06:49
# Fork: 1 of 2
# Warmup Iteration   1: 0.088 ms/op
# Warmup Iteration   2: 0.068 ms/op
Iteration   1: 0.066 ms/op
Iteration   2: 0.068 ms/op
Iteration   3: 0.066 ms/op

# Run progress: 75.69% complete, ETA 00:06:38
# Fork: 2 of 2
# Warmup Iteration   1: 0.085 ms/op
# Warmup Iteration   2: 0.068 ms/op
Iteration   1: 0.066 ms/op
Iteration   2: 0.066 ms/op
Iteration   3: 0.066 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.066 ±(99.9%) 0.002 ms/op [Average]
  (min, avg, max) = (0.066, 0.066, 0.068), stdev = 0.001
  CI (99.9%): [0.064, 0.068] (assumes normal distribution)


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

# Run progress: 76.39% complete, ETA 00:06:26
# Fork: 1 of 2
# Warmup Iteration   1: 0.316 ms/op
# Warmup Iteration   2: 0.182 ms/op
Iteration   1: 0.179 ms/op
Iteration   2: 0.178 ms/op
Iteration   3: 0.177 ms/op

# Run progress: 77.08% complete, ETA 00:06:15
# Fork: 2 of 2
# Warmup Iteration   1: 0.326 ms/op
# Warmup Iteration   2: 0.184 ms/op
Iteration   1: 0.178 ms/op
Iteration   2: 0.177 ms/op
Iteration   3: 0.176 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.178 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.176, 0.178, 0.179), stdev = 0.001
  CI (99.9%): [0.175, 0.180] (assumes normal distribution)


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

# Run progress: 77.78% complete, ETA 00:06:04
# Fork: 1 of 2
# Warmup Iteration   1: 0.535 ms/op
# Warmup Iteration   2: 0.312 ms/op
Iteration   1: 0.301 ms/op
Iteration   2: 0.303 ms/op
Iteration   3: 0.300 ms/op

# Run progress: 78.47% complete, ETA 00:05:53
# Fork: 2 of 2
# Warmup Iteration   1: 0.595 ms/op
# Warmup Iteration   2: 0.325 ms/op
Iteration   1: 0.317 ms/op
Iteration   2: 0.300 ms/op
Iteration   3: 0.302 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.304 ±(99.9%) 0.019 ms/op [Average]
  (min, avg, max) = (0.300, 0.304, 0.317), stdev = 0.007
  CI (99.9%): [0.285, 0.323] (assumes normal distribution)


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

# Run progress: 79.17% complete, ETA 00:05:42
# Fork: 1 of 2
# Warmup Iteration   1: 12.677 ms/op
# Warmup Iteration   2: 6.716 ms/op
Iteration   1: 4.661 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     430.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996524874.000 #

Iteration   2: 4.541 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     441.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996024297.000 #

Iteration   3: 4.544 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     441.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998145206.000 #


# Run progress: 79.86% complete, ETA 00:05:31
# Fork: 2 of 2
# Warmup Iteration   1: 8.978 ms/op
# Warmup Iteration   2: 5.518 ms/op
Iteration   1: 5.006 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     400.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995002699.000 #

Iteration   2: 4.547 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     440.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994862140.000 #

Iteration   3: 4.530 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     442.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997067629.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  4.638 ±(99.9%) 0.523 ms/op [Average]
  (min, avg, max) = (4.530, 4.638, 5.006), stdev = 0.186
  CI (99.9%): [4.115, 5.161] (assumes normal distribution)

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
  2594.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (400.000, 432.333, 442.000), stdev = 16.452
  CI (99.9%): [2594.000, 2594.000] (assumes normal distribution)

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
  11977626845.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1994862140.000, 1996271140.833, 1998145206.000), stdev = 1254277.009
  CI (99.9%): [11977626845.000, 11977626845.000] (assumes normal distribution)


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

# Run progress: 80.56% complete, ETA 00:05:19
# Fork: 1 of 2
# Warmup Iteration   1: 28.368 ms/op
# Warmup Iteration   2: 33.935 ms/op
Iteration   1: 21.002 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     96.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2007911483.000 #

Iteration   2: 18.581 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     108.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999522255.000 #

Iteration   3: 18.510 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     109.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2011264615.000 #


# Run progress: 81.25% complete, ETA 00:05:08
# Fork: 2 of 2
# Warmup Iteration   1: 43.291 ms/op
# Warmup Iteration   2: 22.858 ms/op
Iteration   1: 18.501 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     109.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2008143795.000 #

Iteration   2: 18.403 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     109.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998170633.000 #

Iteration   3: 18.235 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     110.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2000517597.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  18.872 ±(99.9%) 2.946 ms/op [Average]
  (min, avg, max) = (18.235, 18.872, 21.002), stdev = 1.050
  CI (99.9%): [15.926, 21.818] (assumes normal distribution)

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
  641.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (96.000, 106.833, 110.000), stdev = 5.345
  CI (99.9%): [641.000, 641.000] (assumes normal distribution)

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
  12025530378.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1998170633.000, 2004255063.000, 2011264615.000), stdev = 5495705.143
  CI (99.9%): [12025530378.000, 12025530378.000] (assumes normal distribution)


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

# Run progress: 81.94% complete, ETA 00:04:57
# Fork: 1 of 2
# Warmup Iteration   1: 54.496 ms/op
# Warmup Iteration   2: 52.892 ms/op
Iteration   1: 40.725 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     50.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2031081067.000 #

Iteration   2: 36.581 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     55.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2007689754.000 #

Iteration   3: 36.010 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     56.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2012006721.000 #


# Run progress: 82.64% complete, ETA 00:04:46
# Fork: 2 of 2
# Warmup Iteration   1: 85.533 ms/op
# Warmup Iteration   2: 50.650 ms/op
Iteration   1: 37.136 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     54.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999811520.000 #

Iteration   2: 36.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     56.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2021388676.000 #

Iteration   3: 35.874 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     56.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2004608541.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  37.084 ±(99.9%) 5.164 ms/op [Average]
  (min, avg, max) = (35.874, 37.084, 40.725), stdev = 1.841
  CI (99.9%): [31.920, 42.247] (assumes normal distribution)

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
  327.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (50.000, 54.500, 56.000), stdev = 2.345
  CI (99.9%): [327.000, 327.000] (assumes normal distribution)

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
  12076586279.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1999811520.000, 2012764379.833, 2031081067.000), stdev = 11580152.610
  CI (99.9%): [12076586279.000, 12076586279.000] (assumes normal distribution)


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

# Run progress: 83.33% complete, ETA 00:04:35
# Fork: 1 of 2
# Warmup Iteration   1: 0.087 ms/op
# Warmup Iteration   2: 0.066 ms/op
Iteration   1: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     30036.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1953959991.000 #

Iteration   2: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29905.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1954288679.000 #

Iteration   3: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29708.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1955864750.000 #


# Run progress: 84.03% complete, ETA 00:04:24
# Fork: 2 of 2
# Warmup Iteration   1: 0.084 ms/op
# Warmup Iteration   2: 0.067 ms/op
Iteration   1: 0.066 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     30187.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1954893038.000 #

Iteration   2: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     30050.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1953910683.000 #

Iteration   3: 0.067 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     29996.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1954835961.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.067 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.066, 0.067, 0.067), stdev = 0.001
  CI (99.9%): [0.066, 0.068] (assumes normal distribution)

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
  179882.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (29708.000, 29980.333, 30187.000), stdev = 161.709
  CI (99.9%): [179882.000, 179882.000] (assumes normal distribution)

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
  11727753102.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1953910683.000, 1954625517.000, 1955864750.000), stdev = 737417.783
  CI (99.9%): [11727753102.000, 11727753102.000] (assumes normal distribution)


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

# Run progress: 84.72% complete, ETA 00:04:12
# Fork: 1 of 2
# Warmup Iteration   1: 0.314 ms/op
# Warmup Iteration   2: 0.187 ms/op
Iteration   1: 0.179 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11164.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1888338888.000 #

Iteration   2: 0.177 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11322.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1889120712.000 #

Iteration   3: 0.178 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11252.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1889675717.000 #


# Run progress: 85.42% complete, ETA 00:04:01
# Fork: 2 of 2
# Warmup Iteration   1: 0.320 ms/op
# Warmup Iteration   2: 0.176 ms/op
Iteration   1: 0.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11432.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1888881987.000 #

Iteration   2: 0.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11423.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1888075214.000 #

Iteration   3: 0.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11417.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1887724389.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.176 ±(99.9%) 0.005 ms/op [Average]
  (min, avg, max) = (0.175, 0.176, 0.179), stdev = 0.002
  CI (99.9%): [0.172, 0.181] (assumes normal distribution)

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
  68010.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (11164.000, 11335.000, 11432.000), stdev = 109.705
  CI (99.9%): [68010.000, 68010.000] (assumes normal distribution)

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
  11331816907.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1887724389.000, 1888636151.167, 1889675717.000), stdev = 722531.345
  CI (99.9%): [11331816907.000, 11331816907.000] (assumes normal distribution)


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

# Run progress: 86.11% complete, ETA 00:03:50
# Fork: 1 of 2
# Warmup Iteration   1: 0.770 ms/op
# Warmup Iteration   2: 0.328 ms/op
Iteration   1: 0.300 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6671.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1878274138.000 #

Iteration   2: 0.300 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6675.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1876382914.000 #

Iteration   3: 0.301 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6644.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1877265834.000 #


# Run progress: 86.81% complete, ETA 00:03:38
# Fork: 2 of 2
# Warmup Iteration   1: 0.558 ms/op
# Warmup Iteration   2: 0.322 ms/op
Iteration   1: 0.300 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6660.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1880431961.000 #

Iteration   2: 0.298 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6708.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1877954025.000 #

Iteration   3: 0.299 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6687.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1878961792.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.300 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.298, 0.300, 0.301), stdev = 0.001
  CI (99.9%): [0.297, 0.302] (assumes normal distribution)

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
  40045.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (6644.000, 6674.167, 6708.000), stdev = 22.049
  CI (99.9%): [40045.000, 40045.000] (assumes normal distribution)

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
  11269270664.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1876382914.000, 1878211777.333, 1880431961.000), stdev = 1400115.175
  CI (99.9%): [11269270664.000, 11269270664.000] (assumes normal distribution)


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

# Run progress: 87.50% complete, ETA 00:03:27
# Fork: 1 of 2
# Warmup Iteration   1: 10105.095 ms/op
# Warmup Iteration   2: 6281.184 ms/op
Iteration   1: 6214.934 ms/op
Iteration   2: 6106.883 ms/op
Iteration   3: 6039.949 ms/op

# Run progress: 88.19% complete, ETA 00:03:19
# Fork: 2 of 2
# Warmup Iteration   1: 9100.434 ms/op
# Warmup Iteration   2: 6304.297 ms/op
Iteration   1: 6188.163 ms/op
Iteration   2: 6155.861 ms/op
Iteration   3: 6076.498 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  6130.381 ±(99.9%) 189.239 ms/op [Average]
  (min, avg, max) = (6039.949, 6130.381, 6214.934), stdev = 67.484
  CI (99.9%): [5941.143, 6319.620] (assumes normal distribution)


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

# Run progress: 88.89% complete, ETA 00:03:10
# Fork: 1 of 2
# Warmup Iteration   1: 1014.916 ms/op
# Warmup Iteration   2: 736.254 ms/op
Iteration   1: 735.487 ms/op
Iteration   2: 727.822 ms/op
Iteration   3: 742.187 ms/op

# Run progress: 89.58% complete, ETA 00:03:02
# Fork: 2 of 2
# Warmup Iteration   1: 1024.251 ms/op
# Warmup Iteration   2: 744.462 ms/op
Iteration   1: 745.864 ms/op
Iteration   2: 758.761 ms/op
Iteration   3: 765.301 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  745.904 ±(99.9%) 39.474 ms/op [Average]
  (min, avg, max) = (727.822, 745.904, 765.301), stdev = 14.077
  CI (99.9%): [706.429, 785.378] (assumes normal distribution)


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

# Run progress: 90.28% complete, ETA 00:02:54
# Fork: 1 of 2
# Warmup Iteration   1: 4380.119 ms/op
# Warmup Iteration   2: 2104.005 ms/op
Iteration   1: 2123.614 ms/op
Iteration   2: 1835.718 ms/op
Iteration   3: 1714.455 ms/op

# Run progress: 90.97% complete, ETA 00:02:42
# Fork: 2 of 2
# Warmup Iteration   1: 4099.443 ms/op
# Warmup Iteration   2: 2253.374 ms/op
Iteration   1: 1870.886 ms/op
Iteration   2: 1728.706 ms/op
Iteration   3: 1713.930 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1831.218 ±(99.9%) 443.360 ms/op [Average]
  (min, avg, max) = (1713.930, 1831.218, 2123.614), stdev = 158.106
  CI (99.9%): [1387.859, 2274.578] (assumes normal distribution)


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

# Run progress: 91.67% complete, ETA 00:02:30
# Fork: 1 of 2
# Warmup Iteration   1: Dec 18, 2026 9:46:42 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 18, 2026 9:46:42 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
5.718 ms/op
# Warmup Iteration   2: 3.632 ms/op
Iteration   1: 3.554 ms/op
Iteration   2: 3.538 ms/op
Iteration   3: 3.531 ms/op

# Run progress: 92.36% complete, ETA 00:02:17
# Fork: 2 of 2
# Warmup Iteration   1: Dec 18, 2026 9:46:54 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 18, 2026 9:46:54 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
5.486 ms/op
# Warmup Iteration   2: 3.649 ms/op
Iteration   1: 3.546 ms/op
Iteration   2: 3.574 ms/op
Iteration   3: 3.532 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  3.546 ±(99.9%) 0.046 ms/op [Average]
  (min, avg, max) = (3.531, 3.546, 3.574), stdev = 0.017
  CI (99.9%): [3.500, 3.592] (assumes normal distribution)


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

# Run progress: 93.06% complete, ETA 00:02:04
# Fork: 1 of 2
# Warmup Iteration   1: 18.334 ms/op
# Warmup Iteration   2: 17.599 ms/op
Iteration   1: 17.373 ms/op
Iteration   2: 17.316 ms/op
Iteration   3: 17.107 ms/op

# Run progress: 93.75% complete, ETA 00:01:52
# Fork: 2 of 2
# Warmup Iteration   1: 19.210 ms/op
# Warmup Iteration   2: 17.670 ms/op
Iteration   1: 17.377 ms/op
Iteration   2: 17.267 ms/op
Iteration   3: 17.120 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  17.260 ±(99.9%) 0.339 ms/op [Average]
  (min, avg, max) = (17.107, 17.260, 17.377), stdev = 0.121
  CI (99.9%): [16.921, 17.599] (assumes normal distribution)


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

# Run progress: 94.44% complete, ETA 00:01:39
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻³ ms/op
# Warmup Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   1: ≈ 10⁻⁴ ms/op
Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   3: ≈ 10⁻⁴ ms/op

# Run progress: 95.14% complete, ETA 00:01:27
# Fork: 2 of 2
# Warmup Iteration   1: ≈ 10⁻³ ms/op
# Warmup Iteration   2: 0.001 ms/op
Iteration   1: 0.001 ms/op
Iteration   2: 0.001 ms/op
Iteration   3: 0.001 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  0.001 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (≈ 10⁻⁴, 0.001, 0.001), stdev = 0.001
  CI (99.9%): [≈ 0, 0.001] (assumes normal distribution)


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

# Run progress: 95.83% complete, ETA 00:01:14
# Fork: 1 of 2
# Warmup Iteration   1: 82.044 ms/op
# Warmup Iteration   2: 63.870 ms/op
Iteration   1: 63.569 ms/op
Iteration   2: 62.177 ms/op
Iteration   3: 61.400 ms/op

# Run progress: 96.53% complete, ETA 00:01:02
# Fork: 2 of 2
# Warmup Iteration   1: 81.074 ms/op
# Warmup Iteration   2: 63.733 ms/op
Iteration   1: 63.873 ms/op
Iteration   2: 62.162 ms/op
Iteration   3: 61.842 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  62.504 ±(99.9%) 2.773 ms/op [Average]
  (min, avg, max) = (61.400, 62.504, 63.873), stdev = 0.989
  CI (99.9%): [59.731, 65.277] (assumes normal distribution)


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

# Run progress: 97.22% complete, ETA 00:00:49
# Fork: 1 of 2
# Warmup Iteration   1: 8.995 ms/op
# Warmup Iteration   2: 6.714 ms/op
Iteration   1: 6.525 ms/op
Iteration   2: 6.360 ms/op
Iteration   3: 6.340 ms/op

# Run progress: 97.92% complete, ETA 00:00:37
# Fork: 2 of 2
# Warmup Iteration   1: 8.755 ms/op
# Warmup Iteration   2: 6.750 ms/op
Iteration   1: 6.446 ms/op
Iteration   2: 6.289 ms/op
Iteration   3: 6.352 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  6.385 ±(99.9%) 0.239 ms/op [Average]
  (min, avg, max) = (6.289, 6.385, 6.525), stdev = 0.085
  CI (99.9%): [6.146, 6.624] (assumes normal distribution)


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

# Run progress: 98.61% complete, ETA 00:00:24
# Fork: 1 of 2
# Warmup Iteration   1: 27.522 ms/op
# Warmup Iteration   2: 24.695 ms/op
Iteration   1: 24.662 ms/op
Iteration   2: 24.253 ms/op
Iteration   3: 24.807 ms/op

# Run progress: 99.31% complete, ETA 00:00:12
# Fork: 2 of 2
# Warmup Iteration   1: 26.861 ms/op
# Warmup Iteration   2: 24.125 ms/op
Iteration   1: 24.129 ms/op
Iteration   2: 23.988 ms/op
Iteration   3: 24.103 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  24.324 ±(99.9%) 0.932 ms/op [Average]
  (min, avg, max) = (23.988, 24.324, 24.807), stdev = 0.332
  CI (99.9%): [23.392, 25.256] (assumes normal distribution)


# Run complete. Total time: 00:29:49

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
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           12.480 ±   0.328  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.069 ±   0.033  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.118 ±   0.132  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.391 ±   0.109  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           12.166 ±   0.198  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          410.036 ±  38.591  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          802.781 ±  64.686  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          472.726 ±  17.543  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1084.459 ±  61.541  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.047 ±   0.001  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            2.675 ±   0.022  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.751 ±   0.013  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.831 ±   0.018  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           22.504 ±  20.032  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          245.271 ±  35.731  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          403.682 ±  42.550  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          397.054 ±  45.944  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          336.038 ±  41.912  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          590.612 ± 242.681  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          398.472 ±  52.444  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          315.038 ±  45.182  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          762.362 ±  74.653  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          990.395 ± 151.894  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          969.750 ± 173.402  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          854.049 ±  74.758  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6         1094.055 ± 164.491  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          949.258 ± 111.874  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          884.356 ±  96.487  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           81.011 ±  15.843  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          261.621 ±  30.137  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          259.331 ±  27.304  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          124.469 ±  13.426  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           29.746 ±  16.201  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           49.022 ±  20.271  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           31.187 ±  17.940  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          228.436 ±  27.380  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          371.128 ±  37.939  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          371.585 ±  22.869  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          348.687 ±  41.968  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           36.867 ±  14.568  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          160.512 ±  36.166  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           42.771 ±  14.399  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           89.409 ±  16.081  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          191.081 ±  25.843  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          190.787 ±  18.818  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          155.445 ±  15.478  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          268.669 ±  93.979  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          188.996 ±  22.827  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          146.537 ±  17.568  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            9.093 ±   0.503  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           20.414 ±   0.394  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            4.568 ±   0.317  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           18.503 ±   1.525  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           36.592 ±   3.201  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.066 ±   0.002  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.178 ±   0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.304 ±   0.019  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            4.638 ±   0.523  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         2594.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11977626845.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           18.872 ±   2.946  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          641.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  12025530378.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           37.084 ±   5.164  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          327.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12076586279.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.067 ±   0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       179882.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11727753102.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.176 ±   0.005  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6        68010.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11331816907.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.300 ±   0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        40045.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11269270664.000                #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         6130.381 ± 189.239  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          745.904 ±  39.474  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1831.218 ± 443.360  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            3.546 ±   0.046  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           17.260 ±   0.339  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6            0.001 ±   0.001  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           62.504 ±   2.773  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            6.385 ±   0.239  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           24.324 ±   0.932  ms/op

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
# Warmup Iteration   1: 96821.912 ms/op
Iteration   1: 93046.751 ms/op
Iteration   2: 93207.629 ms/op
Iteration   3: 93364.408 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  93206.262 ±(99.9%) 2897.702 ms/op [Average]
  (min, avg, max) = (93046.751, 93206.262, 93364.408), stdev = 158.833
  CI (99.9%): [90308.560, 96103.965] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:37:40
# Fork: 1 of 1
# Warmup Iteration   1: 168184.234 ms/op
Iteration   1: 162558.734 ms/op
Iteration   2: 161964.539 ms/op
Iteration   3: 161245.656 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  161922.977 ±(99.9%) 11995.700 ms/op [Average]
  (min, avg, max) = (161245.656, 161922.977, 162558.734), stdev = 657.525
  CI (99.9%): [149927.277, 173918.676] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:42:57
# Fork: 1 of 1
# Warmup Iteration   1: 18514.065 ms/op
Iteration   1: 14331.465 ms/op
Iteration   2: 14275.671 ms/op
Iteration   3: 14125.382 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  14244.173 ±(99.9%) 1944.623 ms/op [Average]
  (min, avg, max) = (14125.382, 14244.173, 14331.465), stdev = 106.591
  CI (99.9%): [12299.549, 16188.796] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:24:18
# Fork: 1 of 1
# Warmup Iteration   1: 18040.683 ms/op
Iteration   1: 14934.135 ms/op
Iteration   2: 14825.421 ms/op
Iteration   3: 14797.807 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  14852.454 ±(99.9%) 1314.868 ms/op [Average]
  (min, avg, max) = (14797.807, 14852.454, 14934.135), stdev = 72.072
  CI (99.9%): [13537.586, 16167.322] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:14:28
# Fork: 1 of 1
# Warmup Iteration   1: 19622.700 ms/op
Iteration   1: 16763.588 ms/op
Iteration   2: 16610.744 ms/op
Iteration   3: 16490.823 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  16621.719 ±(99.9%) 2494.152 ms/op [Average]
  (min, avg, max) = (16490.823, 16621.719, 16763.588), stdev = 136.713
  CI (99.9%): [14127.566, 19115.871] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:08:11
# Fork: 1 of 1
# Warmup Iteration   1: 29897.581 ms/op
Iteration   1: 23444.702 ms/op
Iteration   2: 23093.446 ms/op
Iteration   3: 23001.223 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  23179.790 ±(99.9%) 4269.185 ms/op [Average]
  (min, avg, max) = (23001.223, 23179.790, 23444.702), stdev = 234.008
  CI (99.9%): [18910.605, 27448.976] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:03:41
# Fork: 1 of 1
# Warmup Iteration   1: 37554.210 ms/op
Iteration   1: 35930.893 ms/op
Iteration   2: 35882.176 ms/op
Iteration   3: 35800.327 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  35871.132 ±(99.9%) 1203.719 ms/op [Average]
  (min, avg, max) = (35800.327, 35871.132, 35930.893), stdev = 65.980
  CI (99.9%): [34667.412, 37074.851] (assumes normal distribution)


# Run complete. Total time: 00:24:32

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   93206.262 ±  2897.702  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  161922.977 ± 11995.700  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3   14244.173 ±  1944.623  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   14852.454 ±  1314.868  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   16621.719 ±  2494.152  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   23179.790 ±  4269.185  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   35871.132 ±  1203.719  ms/op

Benchmark result is saved to /home/runner/work/_temp/current-long-running-benchmarks.json

```


## baseline-tests-exit-code.txt

```text
0

```


## baseline-test-failures.txt

```text

```


## baseline-tests.log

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
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (34 ms)
tpFlashWellFluidSrk                                            83.6406  (85 ms)
tpFlashWellFluidPr                                             83.6541  (58 ms)
tpFlashWellFluidWithProperties                                 5445.37  (101 ms)
phAndPsFlashWellFluid                                          2459.22  (125 ms)
Dec 18, 2026 8:20:50 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 18, 2026 8:20:50 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (292 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (100 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (264 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (37 ms)
saturationPointsWellFluid                                      1727.19  (209 ms)
singlePhaseGasPipelineSteadyState                              121.599  (792 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (1191 ms)
levenbergMarquardtAntoine                                      1837.31  (17 ms)
levenbergMarquardtDoubleExponential                            5.57177  (4 ms)
dataReconciliation[20]                                         7.89841  (7 ms)
dataReconciliation[100]                                        37.0132  (43 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 5.717 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 43581 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 43.59 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 16.18 s -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (196 ms)
tpPropertyGrid[small]                                          103.077  (160 ms)
separationControlTransient[small]                              158.826  (2052 ms)
processSimulationSweep[SRK, small]                             380.828  (1079 ms)
processSimulationSweep[PR, small]                              382.559  (1377 ms)
processSurrogateDataset[small]                                 1419.23  (3358 ms)
twoFluidTransient[small]                                       685.784  (387 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 9.761 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.020 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.989 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 5293 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=0.0000000, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 5.297 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.790 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 54, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:26 min
[INFO] Finished at: 2026-12-18T08:22:12Z
[INFO] ------------------------------------------------------------------------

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
$ mvn surefire:test -Dneqsim.version=3.31.0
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
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (35 ms)
tpFlashWellFluidSrk                                            83.6406  (89 ms)
tpFlashWellFluidPr                                             83.6541  (60 ms)
tpFlashWellFluidWithProperties                                 5445.37  (95 ms)
phAndPsFlashWellFluid                                          2459.22  (58 ms)
Dec 18, 2026 9:17:52 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 18, 2026 9:17:52 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (247 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (89 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.406  (254 ms)
ptPhaseEnvelopeWellFluid                                       638.733  (24 ms)
saturationPointsWellFluid                                      1727.21  (88 ms)
singlePhaseGasPipelineSteadyState                              121.627  (693 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (1360 ms)
levenbergMarquardtAntoine                                      1837.31  (15 ms)
levenbergMarquardtDoubleExponential                            5.57177  (6 ms)
dataReconciliation[20]                                         7.89841  (5 ms)
dataReconciliation[100]                                        37.0132  (17 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 5.369 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 37742 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 37.75 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 17.77 s -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16321.0  (230 ms)
tpPropertyGrid[small]                                          103.077  (302 ms)
separationControlTransient[small]                              158.826  (2318 ms)
processSimulationSweep[SRK, small]                             380.828  (1241 ms)
processSimulationSweep[PR, small]                              382.559  (1635 ms)
processSurrogateDataset[small]                                 1419.23  (3175 ms)
twoFluidTransient[small]                                       685.784  (394 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 10.57 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.066 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 1.240 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 4571 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=1.9984014e-14, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 4.574 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.026 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 54, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:21 min
[INFO] Finished at: 2026-12-18T09:19:09Z
[INFO] ------------------------------------------------------------------------

```


## benchmark-timing-summary.md

```text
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

Largest changes (up to 10). Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000290463 | 0.000571522 | +96.76% | Overlapping CIs |
| thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid | 97.1391 | 24.3236 | -74.96% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=100) | 8.52111 | 2.67466 | -68.61% | Separate CIs |
| numerics.LinearAlgebraKernelBenchmark.dataReconciliation (nodes=20) | 0.10664 | 0.0467756 | -56.14% | Separate CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid | 8.7581 | 6.38518 | -27.09% | Separate CIs |
| flash.FlashBenchmark.phAndPsFlashWellFluid | 17.0472 | 12.4801 | -26.79% | Separate CIs |
| thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate | 53.388 | 62.5037 | +17.07% | Separate CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 868.035 | 745.904 | -14.07% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=DIRECT_SUBSTITUTION) | 264.705 | 228.436 | -13.70% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MATRIX_INSIDE_OUT) | 429.142 | 371.585 | -13.41% | Separate CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

```
