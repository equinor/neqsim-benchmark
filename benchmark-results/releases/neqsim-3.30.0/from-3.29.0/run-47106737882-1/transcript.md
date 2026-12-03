# NeqSim 3.30.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.29.0 |
| Current | 3.30.0 |
| Source commit | `da9e61fd95ad96130c98d4752c5f9214958f1522` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/47106737882) |
| Status | complete |


## benchmark-revision.json

```text
{
  "number": 17,
  "label": "B17-c8f8458933f5",
  "fingerprint": "c8f8458933f58e073562b2187611a9c37b2b95a5aefe00d9da43c8a3aff4781d",
  "source_commit": "da9e61fd95ad96130c98d4752c5f9214958f1522",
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
      "src/main/java/com/equinor/neqsim/benchmark/process/IndependentTrainsBenchmark.java"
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
Linux runnervm3lb7s 7.0.0-1020-azure #21-Ubuntu SMP PREEMPT Tue Oct 27 22:34:38 UTC 2026 x86_64 GNU/Linux
Architecture:                            x86_64
CPU op-mode(s):                          32-bit, 64-bit
Address sizes:                           48 bits physical, 48 bits virtual
Byte Order:                              Little Endian
CPU(s):                                  4
On-line CPU(s) list:                     0-3
Vendor ID:                               AuthenticAMD
Model name:                              AMD EPYC 9V74 80-Core Processor
CPU family:                              25
Model:                                   17
Thread(s) per core:                      2
Core(s) per socket:                      2
Socket(s):                               1
Stepping:                                1
BogoMIPS:                                5192.27
Flags:                                   fpu vme de pse tsc msr pae mce cx8 apic sep mtrr pge mca cmov pat pse36 clflush mmx fxsr sse sse2 ht syscall nx mmxext fxsr_opt pdpe1gb rdtscp lm constant_tsc rep_good nopl xtopology tsc_reliable nonstop_tsc cpuid extd_apicid aperfmperf tsc_known_freq pni pclmulqdq ssse3 fma cx16 pcid sse4_1 sse4_2 movbe popcnt aes xsave avx f16c rdrand hypervisor lahf_lm cmp_legacy svm cr8_legacy abm sse4a misalignsse 3dnowprefetch osvw topoext vmmcall fsgsbase bmi1 avx2 smep bmi2 erms invpcid avx512f avx512dq rdseed adx smap avx512ifma clflushopt clwb avx512cd sha_ni avx512bw avx512vl xsaveopt xsavec xgetbv1 xsaves user_shstk avx512_bf16 clzero xsaveerptr rdpru arat npt nrip_save tsc_scale vmcb_clean flushbyasid decodeassists pausefilter pfthreshold v_vmsave_vmload avx512vbmi umip avx512_vbmi2 gfni vaes vpclmulqdq avx512_vnni avx512_bitalg avx512_vpopcntdq rdpid fsrm
Virtualization:                          AMD-V
Hypervisor vendor:                       Microsoft
Virtualization type:                     full
L1d cache:                               64 KiB (2 instances)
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
Vulnerability Tsa:                       Vulnerable: No microcode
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
[INFO] Total time:  9.448 s
[INFO] Finished at: 2026-12-03T12:33:29Z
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
[INFO] Compiling 20 source files with javac [debug release 17] to target/classes
[INFO] /home/runner/work/_temp/benchmark-project/src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java: Some input files use or override a deprecated API.
[INFO] /home/runner/work/_temp/benchmark-project/src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java: Recompile with -Xlint:deprecation for details.
[INFO] 
[INFO] --- resources:3.4.0:testResources (default-testResources) @ neqsim-benchmark ---
[INFO] skip non existing resourceDirectory /home/runner/work/_temp/benchmark-project/src/test/resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ neqsim-benchmark ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 7 source files with javac [debug release 17] to target/test-classes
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
[INFO] Total time:  15.347 s
[INFO] Finished at: 2026-12-03T12:33:45Z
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

# Run progress: 0.00% complete, ETA 00:12:20
# Fork: 1 of 2
# Warmup Iteration   1: 20.481 ms/op
# Warmup Iteration   2: 16.085 ms/op
Iteration   1: 15.940 ms/op
Iteration   2: 16.339 ms/op
Iteration   3: 16.127 ms/op

# Run progress: 1.35% complete, ETA 00:14:20
# Fork: 2 of 2
# Warmup Iteration   1: 20.072 ms/op
# Warmup Iteration   2: 16.391 ms/op
Iteration   1: 16.071 ms/op
Iteration   2: 16.093 ms/op
Iteration   3: 15.971 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  16.090 ±(99.9%) 0.397 ms/op [Average]
  (min, avg, max) = (15.940, 16.090, 16.339), stdev = 0.142
  CI (99.9%): [15.693, 16.487] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 2.70% complete, ETA 00:14:06
# Fork: 1 of 2
# Warmup Iteration   1: 1.216 ms/op
# Warmup Iteration   2: 0.912 ms/op
Iteration   1: 0.895 ms/op
Iteration   2: 0.890 ms/op
Iteration   3: 0.889 ms/op

# Run progress: 4.05% complete, ETA 00:13:53
# Fork: 2 of 2
# Warmup Iteration   1: 1.320 ms/op
# Warmup Iteration   2: 0.912 ms/op
Iteration   1: 0.895 ms/op
Iteration   2: 0.889 ms/op
Iteration   3: 0.888 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  0.891 ±(99.9%) 0.009 ms/op [Average]
  (min, avg, max) = (0.888, 0.891, 0.895), stdev = 0.003
  CI (99.9%): [0.882, 0.900] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 5.41% complete, ETA 00:13:40
# Fork: 1 of 2
# Warmup Iteration   1: 11.375 ms/op
# Warmup Iteration   2: 6.524 ms/op
Iteration   1: 6.438 ms/op
Iteration   2: 6.399 ms/op
Iteration   3: 6.429 ms/op

# Run progress: 6.76% complete, ETA 00:13:27
# Fork: 2 of 2
# Warmup Iteration   1: 8.835 ms/op
# Warmup Iteration   2: 6.511 ms/op
Iteration   1: 6.383 ms/op
Iteration   2: 6.375 ms/op
Iteration   3: 6.365 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  6.398 ±(99.9%) 0.083 ms/op [Average]
  (min, avg, max) = (6.365, 6.398, 6.438), stdev = 0.030
  CI (99.9%): [6.315, 6.481] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 8.11% complete, ETA 00:13:14
# Fork: 1 of 2
# Warmup Iteration   1: 12.289 ms/op
# Warmup Iteration   2: 6.874 ms/op
Iteration   1: 6.629 ms/op
Iteration   2: 6.639 ms/op
Iteration   3: 6.589 ms/op

# Run progress: 9.46% complete, ETA 00:13:02
# Fork: 2 of 2
# Warmup Iteration   1: 10.877 ms/op
# Warmup Iteration   2: 6.743 ms/op
Iteration   1: 6.621 ms/op
Iteration   2: 6.617 ms/op
Iteration   3: 6.560 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  6.609 ±(99.9%) 0.083 ms/op [Average]
  (min, avg, max) = (6.560, 6.609, 6.639), stdev = 0.029
  CI (99.9%): [6.527, 6.692] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 10.81% complete, ETA 00:12:51
# Fork: 1 of 2
# Warmup Iteration   1: 20.234 ms/op
# Warmup Iteration   2: 10.965 ms/op
Iteration   1: 10.711 ms/op
Iteration   2: 10.698 ms/op
Iteration   3: 10.655 ms/op

# Run progress: 12.16% complete, ETA 00:12:39
# Fork: 2 of 2
# Warmup Iteration   1: 21.180 ms/op
# Warmup Iteration   2: 11.130 ms/op
Iteration   1: 10.756 ms/op
Iteration   2: 10.806 ms/op
Iteration   3: 10.662 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  10.715 ±(99.9%) 0.162 ms/op [Average]
  (min, avg, max) = (10.655, 10.715, 10.806), stdev = 0.058
  CI (99.9%): [10.553, 10.877] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 13.51% complete, ETA 00:12:27
# Fork: 1 of 2
# Warmup Iteration   1: 1155.151 ms/op
# Warmup Iteration   2: 390.460 ms/op
Iteration   1: 351.596 ms/op
Iteration   2: 356.639 ms/op
Iteration   3: 343.426 ms/op

# Run progress: 14.86% complete, ETA 00:12:12
# Fork: 2 of 2
# Warmup Iteration   1: 1159.672 ms/op
# Warmup Iteration   2: 408.233 ms/op
Iteration   1: 358.680 ms/op
Iteration   2: 361.326 ms/op
Iteration   3: 345.146 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  352.802 ±(99.9%) 20.603 ms/op [Average]
  (min, avg, max) = (343.426, 352.802, 361.326), stdev = 7.347
  CI (99.9%): [332.199, 373.406] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 16.22% complete, ETA 00:11:57
# Fork: 1 of 2
# Warmup Iteration   1: 1316.897 ms/op
# Warmup Iteration   2: 480.787 ms/op
Iteration   1: 420.077 ms/op
Iteration   2: 412.546 ms/op
Iteration   3: 403.090 ms/op

# Run progress: 17.57% complete, ETA 00:11:45
# Fork: 2 of 2
# Warmup Iteration   1: 1343.376 ms/op
# Warmup Iteration   2: 474.773 ms/op
Iteration   1: 419.616 ms/op
Iteration   2: 446.991 ms/op
Iteration   3: 406.085 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  418.068 ±(99.9%) 44.185 ms/op [Average]
  (min, avg, max) = (403.090, 418.068, 446.991), stdev = 15.757
  CI (99.9%): [373.882, 462.253] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 18.92% complete, ETA 00:11:34
# Fork: 1 of 2
# Warmup Iteration   1: 766.496 ms/op
# Warmup Iteration   2: 412.154 ms/op
Iteration   1: 406.576 ms/op
Iteration   2: 397.496 ms/op
Iteration   3: 397.546 ms/op

# Run progress: 20.27% complete, ETA 00:11:21
# Fork: 2 of 2
# Warmup Iteration   1: 754.567 ms/op
# Warmup Iteration   2: 416.653 ms/op
Iteration   1: 404.523 ms/op
Iteration   2: 401.035 ms/op
Iteration   3: 396.280 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  400.576 ±(99.9%) 11.825 ms/op [Average]
  (min, avg, max) = (396.280, 400.576, 406.576), stdev = 4.217
  CI (99.9%): [388.751, 412.401] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 21.62% complete, ETA 00:11:08
# Fork: 1 of 2
# Warmup Iteration   1: 1437.093 ms/op
# Warmup Iteration   2: 911.547 ms/op
Iteration   1: 864.898 ms/op
Iteration   2: 872.819 ms/op
Iteration   3: 865.364 ms/op

# Run progress: 22.97% complete, ETA 00:11:03
# Fork: 2 of 2
# Warmup Iteration   1: 1416.090 ms/op
# Warmup Iteration   2: 910.698 ms/op
Iteration   1: 864.993 ms/op
Iteration   2: 876.650 ms/op
Iteration   3: 858.354 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  867.180 ±(99.9%) 18.288 ms/op [Average]
  (min, avg, max) = (858.354, 867.180, 876.650), stdev = 6.522
  CI (99.9%): [848.891, 885.468] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 24.32% complete, ETA 00:10:58
# Fork: 1 of 2
# Warmup Iteration   1: 0.111 ms/op
# Warmup Iteration   2: 0.080 ms/op
Iteration   1: 0.080 ms/op
Iteration   2: 0.080 ms/op
Iteration   3: 0.080 ms/op

# Run progress: 25.68% complete, ETA 00:10:41
# Fork: 2 of 2
# Warmup Iteration   1: 0.114 ms/op
# Warmup Iteration   2: 0.080 ms/op
Iteration   1: 0.080 ms/op
Iteration   2: 0.080 ms/op
Iteration   3: 0.080 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.080 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.080, 0.080, 0.080), stdev = 0.001
  CI (99.9%): [0.079, 0.080] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 27.03% complete, ETA 00:10:26
# Fork: 1 of 2
# Warmup Iteration   1: 7.846 ms/op
# Warmup Iteration   2: 6.194 ms/op
Iteration   1: 6.143 ms/op
Iteration   2: 6.141 ms/op
Iteration   3: 6.132 ms/op

# Run progress: 28.38% complete, ETA 00:10:11
# Fork: 2 of 2
# Warmup Iteration   1: 8.012 ms/op
# Warmup Iteration   2: 6.173 ms/op
Iteration   1: 6.134 ms/op
Iteration   2: 6.128 ms/op
Iteration   3: 6.125 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  6.134 ±(99.9%) 0.020 ms/op [Average]
  (min, avg, max) = (6.125, 6.134, 6.143), stdev = 0.007
  CI (99.9%): [6.114, 6.154] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 29.73% complete, ETA 00:09:56
# Fork: 1 of 2
# Warmup Iteration   1: 0.617 ms/op
# Warmup Iteration   2: 0.468 ms/op
Iteration   1: 0.460 ms/op
Iteration   2: 0.468 ms/op
Iteration   3: 0.459 ms/op

# Run progress: 31.08% complete, ETA 00:09:42
# Fork: 2 of 2
# Warmup Iteration   1: 0.639 ms/op
# Warmup Iteration   2: 0.465 ms/op
Iteration   1: 0.465 ms/op
Iteration   2: 0.465 ms/op
Iteration   3: 0.464 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.464 ±(99.9%) 0.009 ms/op [Average]
  (min, avg, max) = (0.459, 0.464, 0.468), stdev = 0.003
  CI (99.9%): [0.454, 0.473] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 32.43% complete, ETA 00:09:28
# Fork: 1 of 2
# Warmup Iteration   1: 1.590 ms/op
# Warmup Iteration   2: 1.205 ms/op
Iteration   1: 1.198 ms/op
Iteration   2: 1.186 ms/op
Iteration   3: 1.187 ms/op

# Run progress: 33.78% complete, ETA 00:09:14
# Fork: 2 of 2
# Warmup Iteration   1: 1.601 ms/op
# Warmup Iteration   2: 1.194 ms/op
Iteration   1: 1.185 ms/op
Iteration   2: 1.185 ms/op
Iteration   3: 1.186 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  1.188 ±(99.9%) 0.015 ms/op [Average]
  (min, avg, max) = (1.185, 1.188, 1.198), stdev = 0.005
  CI (99.9%): [1.173, 1.202] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 35.14% complete, ETA 00:09:01
# Fork: 1 of 2
# Warmup Iteration   1: 87.346 ms/op
# Warmup Iteration   2: 37.889 ms/op
Iteration   1: 19.683 ms/op
Iteration   2: 17.119 ms/op
Iteration   3: 16.419 ms/op

# Run progress: 36.49% complete, ETA 00:08:48
# Fork: 2 of 2
# Warmup Iteration   1: 97.482 ms/op
# Warmup Iteration   2: 37.344 ms/op
Iteration   1: 28.471 ms/op
Iteration   2: 18.597 ms/op
Iteration   3: 16.457 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  19.457 ±(99.9%) 12.895 ms/op [Average]
  (min, avg, max) = (16.419, 19.457, 28.471), stdev = 4.599
  CI (99.9%): [6.562, 32.353] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 37.84% complete, ETA 00:08:35
# Fork: 1 of 2
# Warmup Iteration   1: 22.427 ms/op
# Warmup Iteration   2: 10.044 ms/op
Iteration   1: 7.998 ms/op
Iteration   2: 7.715 ms/op
Iteration   3: 8.350 ms/op

# Run progress: 39.19% complete, ETA 00:08:25
# Fork: 2 of 2
# Warmup Iteration   1: 18.202 ms/op
# Warmup Iteration   2: 8.300 ms/op
Iteration   1: 7.930 ms/op
Iteration   2: 7.761 ms/op
Iteration   3: 8.325 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  8.013 ±(99.9%) 0.763 ms/op [Average]
  (min, avg, max) = (7.715, 8.013, 8.350), stdev = 0.272
  CI (99.9%): [7.250, 8.776] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 40.54% complete, ETA 00:08:16
# Fork: 1 of 2
# Warmup Iteration   1: 23.287 ms/op
# Warmup Iteration   2: 18.870 ms/op
Iteration   1: 18.945 ms/op
Iteration   2: 18.886 ms/op
Iteration   3: 18.717 ms/op

# Run progress: 41.89% complete, ETA 00:08:06
# Fork: 2 of 2
# Warmup Iteration   1: 24.570 ms/op
# Warmup Iteration   2: 18.209 ms/op
Iteration   1: 18.022 ms/op
Iteration   2: 17.866 ms/op
Iteration   3: 18.046 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  18.414 ±(99.9%) 1.365 ms/op [Average]
  (min, avg, max) = (17.866, 18.414, 18.945), stdev = 0.487
  CI (99.9%): [17.048, 19.779] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 43.24% complete, ETA 00:07:56
# Fork: 1 of 2
# Warmup Iteration   1: 9.273 ms/op
# Warmup Iteration   2: 5.050 ms/op
Iteration   1: 4.049 ms/op
Iteration   2: 4.006 ms/op
Iteration   3: 3.919 ms/op

# Run progress: 44.59% complete, ETA 00:07:44
# Fork: 2 of 2
# Warmup Iteration   1: 9.406 ms/op
# Warmup Iteration   2: 5.278 ms/op
Iteration   1: 4.003 ms/op
Iteration   2: 3.985 ms/op
Iteration   3: 3.928 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  3.982 ±(99.9%) 0.139 ms/op [Average]
  (min, avg, max) = (3.919, 3.982, 4.049), stdev = 0.050
  CI (99.9%): [3.843, 4.121] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 45.95% complete, ETA 00:07:33
# Fork: 1 of 2
# Warmup Iteration   1: 37.328 ms/op
# Warmup Iteration   2: 23.813 ms/op
Iteration   1: 16.567 ms/op
Iteration   2: 16.341 ms/op
Iteration   3: 16.264 ms/op

# Run progress: 47.30% complete, ETA 00:07:22
# Fork: 2 of 2
# Warmup Iteration   1: 36.898 ms/op
# Warmup Iteration   2: 20.593 ms/op
Iteration   1: 17.077 ms/op
Iteration   2: 16.248 ms/op
Iteration   3: 16.052 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  16.425 ±(99.9%) 1.010 ms/op [Average]
  (min, avg, max) = (16.052, 16.425, 17.077), stdev = 0.360
  CI (99.9%): [15.414, 17.435] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 48.65% complete, ETA 00:07:11
# Fork: 1 of 2
# Warmup Iteration   1: 54.810 ms/op
# Warmup Iteration   2: 37.099 ms/op
Iteration   1: 35.802 ms/op
Iteration   2: 32.197 ms/op
Iteration   3: 32.115 ms/op

# Run progress: 50.00% complete, ETA 00:07:01
# Fork: 2 of 2
# Warmup Iteration   1: 68.036 ms/op
# Warmup Iteration   2: 39.383 ms/op
Iteration   1: 32.148 ms/op
Iteration   2: 32.134 ms/op
Iteration   3: 32.044 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  32.740 ±(99.9%) 4.209 ms/op [Average]
  (min, avg, max) = (32.044, 32.740, 35.802), stdev = 1.501
  CI (99.9%): [28.531, 36.949] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 51.35% complete, ETA 00:06:51
# Fork: 1 of 2
# Warmup Iteration   1: 0.063 ms/op
# Warmup Iteration   2: 0.047 ms/op
Iteration   1: 0.047 ms/op
Iteration   2: 0.047 ms/op
Iteration   3: 0.047 ms/op

# Run progress: 52.70% complete, ETA 00:06:39
# Fork: 2 of 2
# Warmup Iteration   1: 0.061 ms/op
# Warmup Iteration   2: 0.047 ms/op
Iteration   1: 0.047 ms/op
Iteration   2: 0.047 ms/op
Iteration   3: 0.048 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.047 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.047, 0.047, 0.048), stdev = 0.001
  CI (99.9%): [0.046, 0.048] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 54.05% complete, ETA 00:06:28
# Fork: 1 of 2
# Warmup Iteration   1: 0.233 ms/op
# Warmup Iteration   2: 0.135 ms/op
Iteration   1: 0.134 ms/op
Iteration   2: 0.133 ms/op
Iteration   3: 0.133 ms/op

# Run progress: 55.41% complete, ETA 00:06:17
# Fork: 2 of 2
# Warmup Iteration   1: 0.219 ms/op
# Warmup Iteration   2: 0.134 ms/op
Iteration   1: 0.133 ms/op
Iteration   2: 0.137 ms/op
Iteration   3: 0.133 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.134 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.133, 0.134, 0.137), stdev = 0.001
  CI (99.9%): [0.130, 0.138] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 56.76% complete, ETA 00:06:06
# Fork: 1 of 2
# Warmup Iteration   1: 0.384 ms/op
# Warmup Iteration   2: 0.235 ms/op
Iteration   1: 0.224 ms/op
Iteration   2: 0.218 ms/op
Iteration   3: 0.217 ms/op

# Run progress: 58.11% complete, ETA 00:05:55
# Fork: 2 of 2
# Warmup Iteration   1: 0.423 ms/op
# Warmup Iteration   2: 0.222 ms/op
Iteration   1: 0.216 ms/op
Iteration   2: 0.219 ms/op
Iteration   3: 0.219 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.219 ±(99.9%) 0.008 ms/op [Average]
  (min, avg, max) = (0.216, 0.219, 0.224), stdev = 0.003
  CI (99.9%): [0.211, 0.227] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 59.46% complete, ETA 00:05:44
# Fork: 1 of 2
# Warmup Iteration   1: 7.608 ms/op
# Warmup Iteration   2: 5.366 ms/op
Iteration   1: 4.341 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     461.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1992588640.000 #

Iteration   2: 4.020 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     498.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996237105.000 #

Iteration   3: 3.981 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     503.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995820205.000 #


# Run progress: 60.81% complete, ETA 00:05:32
# Fork: 2 of 2
# Warmup Iteration   1: 9.934 ms/op
# Warmup Iteration   2: 5.779 ms/op
Iteration   1: 4.305 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     465.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1993871739.000 #

Iteration   2: 3.999 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     501.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997692075.000 #

Iteration   3: 3.981 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     503.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997024162.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  4.104 ±(99.9%) 0.477 ms/op [Average]
  (min, avg, max) = (3.981, 4.104, 4.341), stdev = 0.170
  CI (99.9%): [3.628, 4.581] (assumes normal distribution)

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
  2931.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (461.000, 488.500, 503.000), stdev = 19.877
  CI (99.9%): [2931.000, 2931.000] (assumes normal distribution)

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
  11973233926.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1992588640.000, 1995538987.667, 1997692075.000), stdev = 1943823.466
  CI (99.9%): [11973233926.000, 11973233926.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 62.16% complete, ETA 00:05:21
# Fork: 1 of 2
# Warmup Iteration   1: 24.504 ms/op
# Warmup Iteration   2: 18.574 ms/op
Iteration   1: 16.846 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     119.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997677386.000 #

Iteration   2: 16.139 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     124.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995829592.000 #

Iteration   3: 16.166 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     124.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2000128198.000 #


# Run progress: 63.51% complete, ETA 00:05:10
# Fork: 2 of 2
# Warmup Iteration   1: 34.378 ms/op
# Warmup Iteration   2: 22.742 ms/op
Iteration   1: 16.556 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     121.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996767562.000 #

Iteration   2: 16.216 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     124.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2005537584.000 #

Iteration   3: 16.222 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     124.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2006675964.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  16.357 ±(99.9%) 0.794 ms/op [Average]
  (min, avg, max) = (16.139, 16.357, 16.846), stdev = 0.283
  CI (99.9%): [15.564, 17.151] (assumes normal distribution)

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
  736.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (119.000, 122.667, 124.000), stdev = 2.160
  CI (99.9%): [736.000, 736.000] (assumes normal distribution)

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
  12002616286.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1995829592.000, 2000436047.667, 2006675964.000), stdev = 4633453.039
  CI (99.9%): [12002616286.000, 12002616286.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 64.86% complete, ETA 00:04:59
# Fork: 1 of 2
# Warmup Iteration   1: 53.165 ms/op
# Warmup Iteration   2: 34.923 ms/op
Iteration   1: 32.111 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     63.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2018492581.000 #

Iteration   2: 31.846 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     63.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2002550709.000 #

Iteration   3: 31.880 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     63.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2004400418.000 #


# Run progress: 66.22% complete, ETA 00:04:48
# Fork: 2 of 2
# Warmup Iteration   1: 50.536 ms/op
# Warmup Iteration   2: 37.447 ms/op
Iteration   1: 32.541 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     62.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2012986648.000 #

Iteration   2: 31.981 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     63.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2010586266.000 #

Iteration   3: 32.122 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     63.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2019379089.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  32.080 ±(99.9%) 0.709 ms/op [Average]
  (min, avg, max) = (31.846, 32.080, 32.541), stdev = 0.253
  CI (99.9%): [31.371, 32.789] (assumes normal distribution)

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
  377.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (62.000, 62.833, 63.000), stdev = 0.408
  CI (99.9%): [377.000, 377.000] (assumes normal distribution)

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
  12068395711.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (2002550709.000, 2011399285.167, 2019379089.000), stdev = 6992199.621
  CI (99.9%): [12068395711.000, 12068395711.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 67.57% complete, ETA 00:04:38
# Fork: 1 of 2
# Warmup Iteration   1: 0.062 ms/op
# Warmup Iteration   2: 0.049 ms/op
Iteration   1: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41476.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1940833348.000 #

Iteration   2: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41456.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1941478312.000 #

Iteration   3: 0.049 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41136.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1942271349.000 #


# Run progress: 68.92% complete, ETA 00:04:26
# Fork: 2 of 2
# Warmup Iteration   1: 0.061 ms/op
# Warmup Iteration   2: 0.050 ms/op
Iteration   1: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41322.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1944170547.000 #

Iteration   2: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41392.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1945621514.000 #

Iteration   3: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41506.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1947777004.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.048 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.048, 0.048, 0.049), stdev = 0.001
  CI (99.9%): [0.048, 0.049] (assumes normal distribution)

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
  248288.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (41136.000, 41381.333, 41506.000), stdev = 137.041
  CI (99.9%): [248288.000, 248288.000] (assumes normal distribution)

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
  11662152074.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1940833348.000, 1943692012.333, 1947777004.000), stdev = 2673194.504
  CI (99.9%): [11662152074.000, 11662152074.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 70.27% complete, ETA 00:04:15
# Fork: 1 of 2
# Warmup Iteration   1: 0.231 ms/op
# Warmup Iteration   2: 0.135 ms/op
Iteration   1: 0.135 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14827.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1898732839.000 #

Iteration   2: 0.134 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14913.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1899980775.000 #

Iteration   3: 0.134 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14975.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1902087919.000 #


# Run progress: 71.62% complete, ETA 00:04:03
# Fork: 2 of 2
# Warmup Iteration   1: 0.239 ms/op
# Warmup Iteration   2: 0.135 ms/op
Iteration   1: 0.137 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14606.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1904340554.000 #

Iteration   2: 0.134 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14946.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1902468882.000 #

Iteration   3: 0.133 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14994.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1905287366.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.134 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.133, 0.134, 0.137), stdev = 0.001
  CI (99.9%): [0.131, 0.138] (assumes normal distribution)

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
  89261.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (14606.000, 14876.833, 14994.000), stdev = 145.114
  CI (99.9%): [89261.000, 89261.000] (assumes normal distribution)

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
  11412898335.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1898732839.000, 1902149722.500, 1905287366.000), stdev = 2495181.675
  CI (99.9%): [11412898335.000, 11412898335.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 72.97% complete, ETA 00:03:52
# Fork: 1 of 2
# Warmup Iteration   1: 0.424 ms/op
# Warmup Iteration   2: 0.230 ms/op
Iteration   1: 0.218 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9175.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1906978771.000 #

Iteration   2: 0.220 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9106.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1906881922.000 #

Iteration   3: 0.220 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9107.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1906730951.000 #


# Run progress: 74.32% complete, ETA 00:03:41
# Fork: 2 of 2
# Warmup Iteration   1: 0.411 ms/op
# Warmup Iteration   2: 0.223 ms/op
Iteration   1: 0.214 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9337.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1904834512.000 #

Iteration   2: 0.216 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9243.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1907144214.000 #

Iteration   3: 0.215 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9290.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1906059449.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.217 ±(99.9%) 0.006 ms/op [Average]
  (min, avg, max) = (0.214, 0.217, 0.220), stdev = 0.002
  CI (99.9%): [0.211, 0.224] (assumes normal distribution)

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
  55258.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (9106.000, 9209.667, 9337.000), stdev = 96.195
  CI (99.9%): [55258.000, 55258.000] (assumes normal distribution)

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
  11438629819.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1904834512.000, 1906438303.167, 1907144214.000), stdev = 870463.393
  CI (99.9%): [11438629819.000, 11438629819.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 75.68% complete, ETA 00:03:30
# Fork: 1 of 2
# Warmup Iteration   1: 46885.614 ms/op
# Warmup Iteration   2: 44669.601 ms/op
Iteration   1: 44196.125 ms/op
Iteration   2: 44239.531 ms/op
Iteration   3: 44098.439 ms/op

# Run progress: 77.03% complete, ETA 00:04:22
# Fork: 2 of 2
# Warmup Iteration   1: 46779.135 ms/op
# Warmup Iteration   2: 44298.136 ms/op
Iteration   1: 43971.932 ms/op
Iteration   2: 44011.857 ms/op
Iteration   3: 43741.647 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  44043.255 ±(99.9%) 504.720 ms/op [Average]
  (min, avg, max) = (43741.647, 44043.255, 44239.531), stdev = 179.988
  CI (99.9%): [43538.535, 44547.976] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 78.38% complete, ETA 00:05:04
# Fork: 1 of 2
# Warmup Iteration   1: 7460.643 ms/op
# Warmup Iteration   2: 4395.033 ms/op
Iteration   1: 6694.771 ms/op
Iteration   2: 3803.969 ms/op
Iteration   3: 4671.698 ms/op

# Run progress: 79.73% complete, ETA 00:05:50
# Fork: 2 of 2
# Warmup Iteration   1: 7372.751 ms/op
# Warmup Iteration   2: 4359.491 ms/op
Iteration   1: 6622.052 ms/op
Iteration   2: 3762.550 ms/op
Iteration   3: 4652.776 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  5034.636 ±(99.9%) 3696.046 ms/op [Average]
  (min, avg, max) = (3762.550, 5034.636, 6694.771), stdev = 1318.046
  CI (99.9%): [1338.590, 8730.683] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 81.08% complete, ETA 00:06:26
# Fork: 1 of 2
# Warmup Iteration   1: 3757.346 ms/op
# Warmup Iteration   2: 1824.692 ms/op
Iteration   1: 1639.505 ms/op
Iteration   2: 1591.973 ms/op
Iteration   3: 1583.944 ms/op

# Run progress: 82.43% complete, ETA 00:05:56
# Fork: 2 of 2
# Warmup Iteration   1: 3824.742 ms/op
# Warmup Iteration   2: 1828.344 ms/op
Iteration   1: 1643.588 ms/op
Iteration   2: 1592.301 ms/op
Iteration   3: 1570.932 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1603.707 ±(99.9%) 85.097 ms/op [Average]
  (min, avg, max) = (1570.932, 1603.707, 1643.588), stdev = 30.346
  CI (99.9%): [1518.610, 1688.804] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 83.78% complete, ETA 00:05:27
# Fork: 1 of 2
# Warmup Iteration   1: Dec 03, 2026 1:08:59 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 1:09:00 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
4.488 ms/op
# Warmup Iteration   2: 2.835 ms/op
Iteration   1: 2.895 ms/op
Iteration   2: 2.810 ms/op
Iteration   3: 2.821 ms/op

# Run progress: 85.14% complete, ETA 00:04:57
# Fork: 2 of 2
# Warmup Iteration   1: Dec 03, 2026 1:09:11 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 1:09:11 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
4.171 ms/op
# Warmup Iteration   2: 2.836 ms/op
Iteration   1: 2.855 ms/op
Iteration   2: 2.806 ms/op
Iteration   3: 2.812 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  2.833 ±(99.9%) 0.098 ms/op [Average]
  (min, avg, max) = (2.806, 2.833, 2.895), stdev = 0.035
  CI (99.9%): [2.734, 2.931] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 86.49% complete, ETA 00:04:27
# Fork: 1 of 2
# Warmup Iteration   1: 17.790 ms/op
# Warmup Iteration   2: 14.906 ms/op
Iteration   1: 14.852 ms/op
Iteration   2: 14.778 ms/op
Iteration   3: 14.658 ms/op

# Run progress: 87.84% complete, ETA 00:03:58
# Fork: 2 of 2
# Warmup Iteration   1: 17.947 ms/op
# Warmup Iteration   2: 14.914 ms/op
Iteration   1: 14.837 ms/op
Iteration   2: 14.698 ms/op
Iteration   3: 14.652 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  14.746 ±(99.9%) 0.249 ms/op [Average]
  (min, avg, max) = (14.652, 14.746, 14.852), stdev = 0.089
  CI (99.9%): [14.496, 14.995] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 89.19% complete, ETA 00:03:30
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   1: ≈ 10⁻⁴ ms/op
Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   3: ≈ 10⁻⁴ ms/op

# Run progress: 90.54% complete, ETA 00:03:02
# Fork: 2 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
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

# Run progress: 91.89% complete, ETA 00:02:35
# Fork: 1 of 2
# Warmup Iteration   1: 61.113 ms/op
# Warmup Iteration   2: 49.166 ms/op
Iteration   1: 48.288 ms/op
Iteration   2: 47.434 ms/op
Iteration   3: 47.166 ms/op

# Run progress: 93.24% complete, ETA 00:02:08
# Fork: 2 of 2
# Warmup Iteration   1: 61.579 ms/op
# Warmup Iteration   2: 49.403 ms/op
Iteration   1: 48.296 ms/op
Iteration   2: 47.344 ms/op
Iteration   3: 47.188 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  47.619 ±(99.9%) 1.488 ms/op [Average]
  (min, avg, max) = (47.166, 47.619, 48.296), stdev = 0.531
  CI (99.9%): [46.131, 49.107] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 94.59% complete, ETA 00:01:41
# Fork: 1 of 2
# Warmup Iteration   1: 10.628 ms/op
# Warmup Iteration   2: 8.329 ms/op
Iteration   1: 8.146 ms/op
Iteration   2: 8.079 ms/op
Iteration   3: 8.095 ms/op

# Run progress: 95.95% complete, ETA 00:01:15
# Fork: 2 of 2
# Warmup Iteration   1: 10.796 ms/op
# Warmup Iteration   2: 8.436 ms/op
Iteration   1: 8.250 ms/op
Iteration   2: 8.130 ms/op
Iteration   3: 8.145 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  8.141 ±(99.9%) 0.168 ms/op [Average]
  (min, avg, max) = (8.079, 8.141, 8.250), stdev = 0.060
  CI (99.9%): [7.973, 8.309] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 97.30% complete, ETA 00:00:50
# Fork: 1 of 2
# Warmup Iteration   1: 23.141 ms/op
# Warmup Iteration   2: 20.205 ms/op
Iteration   1: 20.174 ms/op
Iteration   2: 20.228 ms/op
Iteration   3: 20.124 ms/op

# Run progress: 98.65% complete, ETA 00:00:24
# Fork: 2 of 2
# Warmup Iteration   1: 23.281 ms/op
# Warmup Iteration   2: 20.200 ms/op
Iteration   1: 20.173 ms/op
Iteration   2: 20.243 ms/op
Iteration   3: 20.119 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  20.177 ±(99.9%) 0.143 ms/op [Average]
  (min, avg, max) = (20.119, 20.177, 20.243), stdev = 0.051
  CI (99.9%): [20.033, 20.320] (assumes normal distribution)


# Run complete. Total time: 00:30:25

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

Benchmark                                                                                             (model)  (nodes)  (optimized)  (trainCount)  Mode  Cnt            Score      Error  Units
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                        N/A      N/A          N/A           N/A  avgt    6           16.090 ±    0.397  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                               N/A      N/A          N/A           N/A  avgt    6            0.891 ±    0.009  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                           N/A      N/A          N/A           N/A  avgt    6            6.398 ±    0.083  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                          N/A      N/A          N/A           N/A  avgt    6            6.609 ±    0.083  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                               N/A      N/A          N/A           N/A  avgt    6           10.715 ±    0.162  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                           N/A      N/A          N/A           N/A  avgt    6          352.802 ±   20.603  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                                   N/A      N/A          N/A           N/A  avgt    6          418.068 ±   44.185  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                          N/A      N/A          N/A           N/A  avgt    6          400.576 ±   11.825  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                      N/A      N/A          N/A           N/A  avgt    6          867.180 ±   18.288  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                          N/A       20          N/A           N/A  avgt    6            0.080 ±    0.001  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                          N/A      100          N/A           N/A  avgt    6            6.134 ±    0.020  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                                   N/A      N/A          N/A           N/A  avgt    6            0.464 ±    0.009  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                         N/A      N/A          N/A           N/A  avgt    6            1.188 ±    0.015  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                                    N/A      N/A          N/A           N/A  avgt    6           19.457 ±   12.895  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                            N/A      N/A          N/A           N/A  avgt    6            8.013 ±    0.763  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                              N/A      N/A          N/A           N/A  avgt    6           18.414 ±    1.365  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A        false             1  avgt    6            3.982 ±    0.139  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A        false             4  avgt    6           16.425 ±    1.010  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A        false             8  avgt    6           32.740 ±    4.209  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A         true             1  avgt    6            0.047 ±    0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A         true             4  avgt    6            0.134 ±    0.004  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A         true             8  avgt    6            0.219 ±    0.008  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A        false             1  avgt    6            4.104 ±    0.477  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A        false             1  avgt    6         2931.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A        false             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A        false             1  avgt    6  11973233926.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A        false             4  avgt    6           16.357 ±    0.794  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A        false             4  avgt    6          736.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A        false             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A        false             4  avgt    6  12002616286.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A        false             8  avgt    6           32.080 ±    0.709  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A        false             8  avgt    6          377.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A        false             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A        false             8  avgt    6  12068395711.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A         true             1  avgt    6            0.048 ±    0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A         true             1  avgt    6       248288.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A         true             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A         true             1  avgt    6  11662152074.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A         true             4  avgt    6            0.134 ±    0.004  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A         true             4  avgt    6        89261.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A         true             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A         true             4  avgt    6  11412898335.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A         true             8  avgt    6            0.217 ±    0.006  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A         true             8  avgt    6        55258.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A         true             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A         true             8  avgt    6  11438629819.000                 #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                        N/A      N/A          N/A           N/A  avgt    6        44043.255 ±  504.720  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                           N/A      N/A          N/A           N/A  avgt    6         5034.636 ± 3696.046  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                                 N/A      N/A          N/A           N/A  avgt    6         1603.707 ±   85.097  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                          Full Gradient Theory      N/A          N/A           N/A  avgt    6            2.833 ±    0.098  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                        Simple Gradient Theory      N/A          N/A           N/A  avgt    6           14.746 ±    0.249  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      Parachor      N/A          N/A           N/A  avgt    6           ≈ 10⁻⁴             ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                        N/A      N/A          N/A           N/A  avgt    6           47.619 ±    1.488  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                            N/A      N/A          N/A           N/A  avgt    6            8.141 ±    0.168  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                           N/A      N/A          N/A           N/A  avgt    6           20.177 ±    0.143  ms/op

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
# Warmup Iteration   1: 42810.815 ms/op
Iteration   1: 40187.391 ms/op
Iteration   2: 40012.407 ms/op
Iteration   3: 39768.430 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  39989.409 ±(99.9%) 3838.940 ms/op [Average]
  (min, avg, max) = (39768.430, 39989.409, 40187.391), stdev = 210.425
  CI (99.9%): [36150.469, 43828.349] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:16:18
# Fork: 1 of 1
# Warmup Iteration   1: 151501.018 ms/op
Iteration   1: 146267.835 ms/op
Iteration   2: 145415.486 ms/op
Iteration   3: 144704.145 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  145462.489 ±(99.9%) 14283.079 ms/op [Average]
  (min, avg, max) = (144704.145, 145462.489, 146267.835), stdev = 782.904
  CI (99.9%): [131179.410, 159745.568] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:31:18
# Fork: 1 of 1
# Warmup Iteration   1: 15326.622 ms/op
Iteration   1: 12668.164 ms/op
Iteration   2: 12497.368 ms/op
Iteration   3: 12548.119 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  12571.217 ±(99.9%) 1600.149 ms/op [Average]
  (min, avg, max) = (12497.368, 12571.217, 12668.164), stdev = 87.710
  CI (99.9%): [10971.068, 14171.367] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:17:54
# Fork: 1 of 1
# Warmup Iteration   1: 15934.676 ms/op
Iteration   1: 12960.165 ms/op
Iteration   2: 12834.687 ms/op
Iteration   3: 12819.674 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  12871.509 ±(99.9%) 1407.411 ms/op [Average]
  (min, avg, max) = (12819.674, 12871.509, 12960.165), stdev = 77.145
  CI (99.9%): [11464.098, 14278.920] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:10:46
# Fork: 1 of 1
# Warmup Iteration   1: 17787.098 ms/op
Iteration   1: 14883.520 ms/op
Iteration   2: 14639.285 ms/op
Iteration   3: 14612.512 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  14711.772 ±(99.9%) 2724.500 ms/op [Average]
  (min, avg, max) = (14612.512, 14711.772, 14883.520), stdev = 149.339
  CI (99.9%): [11987.272, 17436.272] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:06:09
# Fork: 1 of 1
# Warmup Iteration   1: 25651.321 ms/op
Iteration   1: 21491.222 ms/op
Iteration   2: 21186.569 ms/op
Iteration   3: 21059.996 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  21245.929 ±(99.9%) 4043.842 ms/op [Average]
  (min, avg, max) = (21059.996, 21245.929, 21491.222), stdev = 221.657
  CI (99.9%): [17202.087, 25289.771] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:02:48
# Fork: 1 of 1
# Warmup Iteration   1: 54476.447 ms/op
Iteration   1: 52773.517 ms/op
Iteration   2: 52770.312 ms/op
Iteration   3: 52605.163 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  52716.330 ±(99.9%) 1756.637 ms/op [Average]
  (min, avg, max) = (52605.163, 52716.330, 52773.517), stdev = 96.287
  CI (99.9%): [50959.694, 54472.967] (assumes normal distribution)


# Run complete. Total time: 00:20:25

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   39989.409 ±  3838.940  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  145462.489 ± 14283.079  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3   12571.217 ±  1600.149  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   12871.509 ±  1407.411  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   14711.772 ±  2724.500  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   21245.929 ±  4043.842  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   52716.330 ±  1756.637  ms/op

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
[INFO] Total time:  1.882 s
[INFO] Finished at: 2026-12-03T13:31:43Z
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
[INFO] Compiling 20 source files with javac [debug release 17] to target/classes
[INFO] /home/runner/work/_temp/benchmark-project/src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java: Some input files use or override a deprecated API.
[INFO] /home/runner/work/_temp/benchmark-project/src/main/java/com/equinor/neqsim/benchmark/longrun/GasProcessingTrain.java: Recompile with -Xlint:deprecation for details.
[INFO] 
[INFO] --- resources:3.4.0:testResources (default-testResources) @ neqsim-benchmark ---
[INFO] skip non existing resourceDirectory /home/runner/work/_temp/benchmark-project/src/test/resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ neqsim-benchmark ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 7 source files with javac [debug release 17] to target/test-classes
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
[INFO] Total time:  9.284 s
[INFO] Finished at: 2026-12-03T13:31:53Z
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

# Run progress: 0.00% complete, ETA 00:12:20
# Fork: 1 of 2
# Warmup Iteration   1: 20.720 ms/op
# Warmup Iteration   2: 16.219 ms/op
Iteration   1: 15.959 ms/op
Iteration   2: 15.940 ms/op
Iteration   3: 15.898 ms/op

# Run progress: 1.35% complete, ETA 00:14:20
# Fork: 2 of 2
# Warmup Iteration   1: 19.952 ms/op
# Warmup Iteration   2: 16.319 ms/op
Iteration   1: 15.968 ms/op
Iteration   2: 16.047 ms/op
Iteration   3: 16.039 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  15.975 ±(99.9%) 0.162 ms/op [Average]
  (min, avg, max) = (15.898, 15.975, 16.047), stdev = 0.058
  CI (99.9%): [15.813, 16.137] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 2.70% complete, ETA 00:14:07
# Fork: 1 of 2
# Warmup Iteration   1: 1.335 ms/op
# Warmup Iteration   2: 0.910 ms/op
Iteration   1: 0.892 ms/op
Iteration   2: 0.886 ms/op
Iteration   3: 0.887 ms/op

# Run progress: 4.05% complete, ETA 00:13:54
# Fork: 2 of 2
# Warmup Iteration   1: 1.380 ms/op
# Warmup Iteration   2: 0.915 ms/op
Iteration   1: 0.898 ms/op
Iteration   2: 0.890 ms/op
Iteration   3: 0.896 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  0.892 ±(99.9%) 0.013 ms/op [Average]
  (min, avg, max) = (0.886, 0.892, 0.898), stdev = 0.005
  CI (99.9%): [0.878, 0.905] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 5.41% complete, ETA 00:13:40
# Fork: 1 of 2
# Warmup Iteration   1: 11.981 ms/op
# Warmup Iteration   2: 6.576 ms/op
Iteration   1: 6.431 ms/op
Iteration   2: 6.468 ms/op
Iteration   3: 6.373 ms/op

# Run progress: 6.76% complete, ETA 00:13:29
# Fork: 2 of 2
# Warmup Iteration   1: 11.846 ms/op
# Warmup Iteration   2: 6.572 ms/op
Iteration   1: 6.486 ms/op
Iteration   2: 6.469 ms/op
Iteration   3: 6.432 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  6.443 ±(99.9%) 0.114 ms/op [Average]
  (min, avg, max) = (6.373, 6.443, 6.486), stdev = 0.041
  CI (99.9%): [6.329, 6.558] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 8.11% complete, ETA 00:13:17
# Fork: 1 of 2
# Warmup Iteration   1: 11.860 ms/op
# Warmup Iteration   2: 6.861 ms/op
Iteration   1: 6.717 ms/op
Iteration   2: 6.643 ms/op
Iteration   3: 6.631 ms/op

# Run progress: 9.46% complete, ETA 00:13:05
# Fork: 2 of 2
# Warmup Iteration   1: 9.644 ms/op
# Warmup Iteration   2: 6.838 ms/op
Iteration   1: 6.600 ms/op
Iteration   2: 6.597 ms/op
Iteration   3: 6.599 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  6.631 ±(99.9%) 0.130 ms/op [Average]
  (min, avg, max) = (6.597, 6.631, 6.717), stdev = 0.046
  CI (99.9%): [6.501, 6.761] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 10.81% complete, ETA 00:12:53
# Fork: 1 of 2
# Warmup Iteration   1: 23.342 ms/op
# Warmup Iteration   2: 12.463 ms/op
Iteration   1: 10.898 ms/op
Iteration   2: 10.816 ms/op
Iteration   3: 10.839 ms/op

# Run progress: 12.16% complete, ETA 00:12:41
# Fork: 2 of 2
# Warmup Iteration   1: 22.054 ms/op
# Warmup Iteration   2: 11.543 ms/op
Iteration   1: 10.805 ms/op
Iteration   2: 10.837 ms/op
Iteration   3: 10.773 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  10.828 ±(99.9%) 0.117 ms/op [Average]
  (min, avg, max) = (10.773, 10.828, 10.898), stdev = 0.042
  CI (99.9%): [10.711, 10.945] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 13.51% complete, ETA 00:12:30
# Fork: 1 of 2
# Warmup Iteration   1: 1107.515 ms/op
# Warmup Iteration   2: 409.583 ms/op
Iteration   1: 372.221 ms/op
Iteration   2: 363.104 ms/op
Iteration   3: 352.378 ms/op

# Run progress: 14.86% complete, ETA 00:12:14
# Fork: 2 of 2
# Warmup Iteration   1: 1117.330 ms/op
# Warmup Iteration   2: 407.213 ms/op
Iteration   1: 366.769 ms/op
Iteration   2: 364.733 ms/op
Iteration   3: 353.725 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  362.155 ±(99.9%) 21.605 ms/op [Average]
  (min, avg, max) = (352.378, 362.155, 372.221), stdev = 7.705
  CI (99.9%): [340.549, 383.760] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 16.22% complete, ETA 00:11:59
# Fork: 1 of 2
# Warmup Iteration   1: 2298.357 ms/op
# Warmup Iteration   2: 911.247 ms/op
Iteration   1: 723.546 ms/op
Iteration   2: 714.268 ms/op
Iteration   3: 723.554 ms/op

# Run progress: 17.57% complete, ETA 00:11:48
# Fork: 2 of 2
# Warmup Iteration   1: 2178.179 ms/op
# Warmup Iteration   2: 892.782 ms/op
Iteration   1: 727.441 ms/op
Iteration   2: 743.122 ms/op
Iteration   3: 713.461 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  724.232 ±(99.9%) 30.290 ms/op [Average]
  (min, avg, max) = (713.461, 724.232, 743.122), stdev = 10.802
  CI (99.9%): [693.942, 754.522] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 18.92% complete, ETA 00:11:36
# Fork: 1 of 2
# Warmup Iteration   1: 795.178 ms/op
# Warmup Iteration   2: 417.932 ms/op
Iteration   1: 405.111 ms/op
Iteration   2: 401.186 ms/op
Iteration   3: 401.719 ms/op

# Run progress: 20.27% complete, ETA 00:11:21
# Fork: 2 of 2
# Warmup Iteration   1: 796.398 ms/op
# Warmup Iteration   2: 418.902 ms/op
Iteration   1: 412.235 ms/op
Iteration   2: 403.602 ms/op
Iteration   3: 402.087 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  404.323 ±(99.9%) 11.586 ms/op [Average]
  (min, avg, max) = (401.186, 404.323, 412.235), stdev = 4.132
  CI (99.9%): [392.737, 415.910] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 21.62% complete, ETA 00:11:07
# Fork: 1 of 2
# Warmup Iteration   1: 2061.372 ms/op
# Warmup Iteration   2: 941.229 ms/op
Iteration   1: 882.035 ms/op
Iteration   2: 890.138 ms/op
Iteration   3: 875.268 ms/op

# Run progress: 22.97% complete, ETA 00:11:01
# Fork: 2 of 2
# Warmup Iteration   1: 2046.464 ms/op
# Warmup Iteration   2: 954.011 ms/op
Iteration   1: 880.123 ms/op
Iteration   2: 883.391 ms/op
Iteration   3: 874.651 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  880.934 ±(99.9%) 16.069 ms/op [Average]
  (min, avg, max) = (874.651, 880.934, 890.138), stdev = 5.730
  CI (99.9%): [864.865, 897.003] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 24.32% complete, ETA 00:10:53
# Fork: 1 of 2
# Warmup Iteration   1: 0.114 ms/op
# Warmup Iteration   2: 0.079 ms/op
Iteration   1: 0.079 ms/op
Iteration   2: 0.079 ms/op
Iteration   3: 0.079 ms/op

# Run progress: 25.68% complete, ETA 00:10:37
# Fork: 2 of 2
# Warmup Iteration   1: 0.115 ms/op
# Warmup Iteration   2: 0.080 ms/op
Iteration   1: 0.079 ms/op
Iteration   2: 0.079 ms/op
Iteration   3: 0.080 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.079 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.079, 0.079, 0.080), stdev = 0.001
  CI (99.9%): [0.078, 0.080] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 27.03% complete, ETA 00:10:22
# Fork: 1 of 2
# Warmup Iteration   1: 8.111 ms/op
# Warmup Iteration   2: 6.188 ms/op
Iteration   1: 6.214 ms/op
Iteration   2: 6.162 ms/op
Iteration   3: 6.154 ms/op

# Run progress: 28.38% complete, ETA 00:10:07
# Fork: 2 of 2
# Warmup Iteration   1: 7.971 ms/op
# Warmup Iteration   2: 6.189 ms/op
Iteration   1: 6.221 ms/op
Iteration   2: 6.129 ms/op
Iteration   3: 6.134 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  6.169 ±(99.9%) 0.111 ms/op [Average]
  (min, avg, max) = (6.129, 6.169, 6.221), stdev = 0.040
  CI (99.9%): [6.058, 6.280] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 29.73% complete, ETA 00:09:53
# Fork: 1 of 2
# Warmup Iteration   1: 0.641 ms/op
# Warmup Iteration   2: 0.470 ms/op
Iteration   1: 0.471 ms/op
Iteration   2: 0.469 ms/op
Iteration   3: 0.470 ms/op

# Run progress: 31.08% complete, ETA 00:09:39
# Fork: 2 of 2
# Warmup Iteration   1: 0.641 ms/op
# Warmup Iteration   2: 0.463 ms/op
Iteration   1: 0.461 ms/op
Iteration   2: 0.467 ms/op
Iteration   3: 0.461 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.466 ±(99.9%) 0.013 ms/op [Average]
  (min, avg, max) = (0.461, 0.466, 0.471), stdev = 0.005
  CI (99.9%): [0.454, 0.479] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 32.43% complete, ETA 00:09:25
# Fork: 1 of 2
# Warmup Iteration   1: 1.655 ms/op
# Warmup Iteration   2: 1.214 ms/op
Iteration   1: 1.205 ms/op
Iteration   2: 1.203 ms/op
Iteration   3: 1.202 ms/op

# Run progress: 33.78% complete, ETA 00:09:12
# Fork: 2 of 2
# Warmup Iteration   1: 1.679 ms/op
# Warmup Iteration   2: 1.191 ms/op
Iteration   1: 1.185 ms/op
Iteration   2: 1.183 ms/op
Iteration   3: 1.184 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  1.194 ±(99.9%) 0.030 ms/op [Average]
  (min, avg, max) = (1.183, 1.194, 1.205), stdev = 0.011
  CI (99.9%): [1.164, 1.224] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 35.14% complete, ETA 00:08:59
# Fork: 1 of 2
# Warmup Iteration   1: 107.452 ms/op
# Warmup Iteration   2: 37.247 ms/op
Iteration   1: 24.186 ms/op
Iteration   2: 18.247 ms/op
Iteration   3: 16.993 ms/op

# Run progress: 36.49% complete, ETA 00:08:46
# Fork: 2 of 2
# Warmup Iteration   1: 112.839 ms/op
# Warmup Iteration   2: 39.106 ms/op
Iteration   1: 31.897 ms/op
Iteration   2: 21.884 ms/op
Iteration   3: 17.456 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  21.777 ±(99.9%) 15.974 ms/op [Average]
  (min, avg, max) = (16.993, 21.777, 31.897), stdev = 5.696
  CI (99.9%): [5.804, 37.751] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 37.84% complete, ETA 00:08:33
# Fork: 1 of 2
# Warmup Iteration   1: 23.322 ms/op
# Warmup Iteration   2: 8.856 ms/op
Iteration   1: 7.864 ms/op
Iteration   2: 7.672 ms/op
Iteration   3: 8.346 ms/op

# Run progress: 39.19% complete, ETA 00:08:24
# Fork: 2 of 2
# Warmup Iteration   1: 22.897 ms/op
# Warmup Iteration   2: 10.241 ms/op
Iteration   1: 8.089 ms/op
Iteration   2: 7.745 ms/op
Iteration   3: 8.341 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  8.010 ±(99.9%) 0.826 ms/op [Average]
  (min, avg, max) = (7.672, 8.010, 8.346), stdev = 0.295
  CI (99.9%): [7.183, 8.836] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 40.54% complete, ETA 00:08:14
# Fork: 1 of 2
# Warmup Iteration   1: 26.045 ms/op
# Warmup Iteration   2: 18.739 ms/op
Iteration   1: 18.422 ms/op
Iteration   2: 18.261 ms/op
Iteration   3: 18.276 ms/op

# Run progress: 41.89% complete, ETA 00:08:04
# Fork: 2 of 2
# Warmup Iteration   1: 31.448 ms/op
# Warmup Iteration   2: 19.346 ms/op
Iteration   1: 18.938 ms/op
Iteration   2: 18.941 ms/op
Iteration   3: 18.838 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  18.613 ±(99.9%) 0.920 ms/op [Average]
  (min, avg, max) = (18.261, 18.613, 18.941), stdev = 0.328
  CI (99.9%): [17.693, 19.533] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 43.24% complete, ETA 00:07:54
# Fork: 1 of 2
# Warmup Iteration   1: 10.995 ms/op
# Warmup Iteration   2: 5.742 ms/op
Iteration   1: 4.219 ms/op
Iteration   2: 4.126 ms/op
Iteration   3: 4.106 ms/op

# Run progress: 44.59% complete, ETA 00:07:43
# Fork: 2 of 2
# Warmup Iteration   1: 8.376 ms/op
# Warmup Iteration   2: 4.967 ms/op
Iteration   1: 4.572 ms/op
Iteration   2: 4.054 ms/op
Iteration   3: 3.990 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  4.178 ±(99.9%) 0.582 ms/op [Average]
  (min, avg, max) = (3.990, 4.178, 4.572), stdev = 0.208
  CI (99.9%): [3.596, 4.760] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 45.95% complete, ETA 00:07:32
# Fork: 1 of 2
# Warmup Iteration   1: 35.797 ms/op
# Warmup Iteration   2: 20.191 ms/op
Iteration   1: 17.055 ms/op
Iteration   2: 16.385 ms/op
Iteration   3: 16.635 ms/op

# Run progress: 47.30% complete, ETA 00:07:22
# Fork: 2 of 2
# Warmup Iteration   1: 37.603 ms/op
# Warmup Iteration   2: 30.112 ms/op
Iteration   1: 17.718 ms/op
Iteration   2: 16.267 ms/op
Iteration   3: 16.120 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  16.697 ±(99.9%) 1.678 ms/op [Average]
  (min, avg, max) = (16.120, 16.697, 17.718), stdev = 0.598
  CI (99.9%): [15.019, 18.375] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 48.65% complete, ETA 00:07:11
# Fork: 1 of 2
# Warmup Iteration   1: 69.813 ms/op
# Warmup Iteration   2: 41.943 ms/op
Iteration   1: 36.232 ms/op
Iteration   2: 32.999 ms/op
Iteration   3: 32.825 ms/op

# Run progress: 50.00% complete, ETA 00:07:01
# Fork: 2 of 2
# Warmup Iteration   1: 78.092 ms/op
# Warmup Iteration   2: 41.305 ms/op
Iteration   1: 34.113 ms/op
Iteration   2: 32.833 ms/op
Iteration   3: 32.621 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  33.604 ±(99.9%) 3.905 ms/op [Average]
  (min, avg, max) = (32.621, 33.604, 36.232), stdev = 1.393
  CI (99.9%): [29.699, 37.509] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 51.35% complete, ETA 00:06:50
# Fork: 1 of 2
# Warmup Iteration   1: 0.064 ms/op
# Warmup Iteration   2: 0.048 ms/op
Iteration   1: 0.048 ms/op
Iteration   2: 0.047 ms/op
Iteration   3: 0.048 ms/op

# Run progress: 52.70% complete, ETA 00:06:39
# Fork: 2 of 2
# Warmup Iteration   1: 0.063 ms/op
# Warmup Iteration   2: 0.047 ms/op
Iteration   1: 0.049 ms/op
Iteration   2: 0.047 ms/op
Iteration   3: 0.047 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.048 ±(99.9%) 0.002 ms/op [Average]
  (min, avg, max) = (0.047, 0.048, 0.049), stdev = 0.001
  CI (99.9%): [0.046, 0.050] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 54.05% complete, ETA 00:06:27
# Fork: 1 of 2
# Warmup Iteration   1: 0.232 ms/op
# Warmup Iteration   2: 0.139 ms/op
Iteration   1: 0.140 ms/op
Iteration   2: 0.134 ms/op
Iteration   3: 0.135 ms/op

# Run progress: 55.41% complete, ETA 00:06:16
# Fork: 2 of 2
# Warmup Iteration   1: 0.236 ms/op
# Warmup Iteration   2: 0.139 ms/op
Iteration   1: 0.139 ms/op
Iteration   2: 0.135 ms/op
Iteration   3: 0.134 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.136 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.134, 0.136, 0.140), stdev = 0.003
  CI (99.9%): [0.129, 0.144] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 56.76% complete, ETA 00:06:05
# Fork: 1 of 2
# Warmup Iteration   1: 0.372 ms/op
# Warmup Iteration   2: 0.225 ms/op
Iteration   1: 0.215 ms/op
Iteration   2: 0.215 ms/op
Iteration   3: 0.216 ms/op

# Run progress: 58.11% complete, ETA 00:05:54
# Fork: 2 of 2
# Warmup Iteration   1: 0.373 ms/op
# Warmup Iteration   2: 0.229 ms/op
Iteration   1: 0.216 ms/op
Iteration   2: 0.216 ms/op
Iteration   3: 0.219 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.216 ±(99.9%) 0.005 ms/op [Average]
  (min, avg, max) = (0.215, 0.216, 0.219), stdev = 0.002
  CI (99.9%): [0.212, 0.221] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 59.46% complete, ETA 00:05:43
# Fork: 1 of 2
# Warmup Iteration   1: 8.078 ms/op
# Warmup Iteration   2: 5.679 ms/op
Iteration   1: 4.197 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     477.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995512771.000 #

Iteration   2: 4.050 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     494.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995431365.000 #

Iteration   3: 4.016 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     499.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998282534.000 #


# Run progress: 60.81% complete, ETA 00:05:32
# Fork: 2 of 2
# Warmup Iteration   1: 9.122 ms/op
# Warmup Iteration   2: 5.479 ms/op
Iteration   1: 4.096 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     489.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996641673.000 #

Iteration   2: 3.962 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     505.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995499166.000 #

Iteration   3: 3.956 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     506.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995852328.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  4.046 ±(99.9%) 0.256 ms/op [Average]
  (min, avg, max) = (3.956, 4.046, 4.197), stdev = 0.091
  CI (99.9%): [3.791, 4.302] (assumes normal distribution)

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
  2970.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (477.000, 495.000, 506.000), stdev = 10.936
  CI (99.9%): [2970.000, 2970.000] (assumes normal distribution)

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
  11977219837.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1995431365.000, 1996203306.167, 1998282534.000), stdev = 1114188.933
  CI (99.9%): [11977219837.000, 11977219837.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 62.16% complete, ETA 00:05:21
# Fork: 1 of 2
# Warmup Iteration   1: 24.414 ms/op
# Warmup Iteration   2: 22.279 ms/op
Iteration   1: 16.541 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     121.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994250736.000 #

Iteration   2: 16.227 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     124.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2006001793.000 #

Iteration   3: 16.035 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     125.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2000044418.000 #


# Run progress: 63.51% complete, ETA 00:05:10
# Fork: 2 of 2
# Warmup Iteration   1: 31.847 ms/op
# Warmup Iteration   2: 17.278 ms/op
Iteration   1: 16.008 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     125.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996140972.000 #

Iteration   2: 16.366 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     123.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2008572541.000 #

Iteration   3: 15.770 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     127.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999690599.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  16.158 ±(99.9%) 0.776 ms/op [Average]
  (min, avg, max) = (15.770, 16.158, 16.541), stdev = 0.277
  CI (99.9%): [15.382, 16.934] (assumes normal distribution)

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
  745.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (121.000, 124.167, 127.000), stdev = 2.041
  CI (99.9%): [745.000, 745.000] (assumes normal distribution)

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
  12004701059.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1994250736.000, 2000783509.833, 2008572541.000), stdev = 5547440.636
  CI (99.9%): [12004701059.000, 12004701059.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 64.86% complete, ETA 00:04:59
# Fork: 1 of 2
# Warmup Iteration   1: 64.036 ms/op
# Warmup Iteration   2: 34.240 ms/op
Iteration   1: 32.364 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     62.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2002079122.000 #

Iteration   2: 32.210 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     63.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2025546268.000 #

Iteration   3: 32.141 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     63.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2021351470.000 #


# Run progress: 66.22% complete, ETA 00:04:48
# Fork: 2 of 2
# Warmup Iteration   1: 46.637 ms/op
# Warmup Iteration   2: 36.221 ms/op
Iteration   1: 32.802 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     61.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996762226.000 #

Iteration   2: 32.517 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     62.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2012370666.000 #

Iteration   3: 32.538 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     62.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2013424301.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  32.429 ±(99.9%) 0.680 ms/op [Average]
  (min, avg, max) = (32.141, 32.429, 32.802), stdev = 0.242
  CI (99.9%): [31.749, 33.108] (assumes normal distribution)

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
  373.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (61.000, 62.167, 63.000), stdev = 0.753
  CI (99.9%): [373.000, 373.000] (assumes normal distribution)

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
  12071534053.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1996762226.000, 2011922342.167, 2025546268.000), stdev = 10988128.019
  CI (99.9%): [12071534053.000, 12071534053.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 67.57% complete, ETA 00:04:37
# Fork: 1 of 2
# Warmup Iteration   1: 0.066 ms/op
# Warmup Iteration   2: 0.049 ms/op
Iteration   1: 0.050 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     40136.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1941727167.000 #

Iteration   2: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41290.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1944830590.000 #

Iteration   3: 0.048 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41347.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1944905337.000 #


# Run progress: 68.92% complete, ETA 00:04:26
# Fork: 2 of 2
# Warmup Iteration   1: 0.061 ms/op
# Warmup Iteration   2: 0.050 ms/op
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
                 wallNanos:                1942547544.000 #

Iteration   2: 0.049 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     41019.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1944991038.000 #

Iteration   3: 0.049 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     40858.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1944842471.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.049 ±(99.9%) 0.002 ms/op [Average]
  (min, avg, max) = (0.048, 0.049, 0.050), stdev = 0.001
  CI (99.9%): [0.047, 0.051] (assumes normal distribution)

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
  245202.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (40136.000, 40867.000, 41347.000), stdev = 461.758
  CI (99.9%): [245202.000, 245202.000] (assumes normal distribution)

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
  11663844147.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1941727167.000, 1943974024.500, 1944991038.000), stdev = 1447257.990
  CI (99.9%): [11663844147.000, 11663844147.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 70.27% complete, ETA 00:04:14
# Fork: 1 of 2
# Warmup Iteration   1: 0.221 ms/op
# Warmup Iteration   2: 0.140 ms/op
Iteration   1: 0.134 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14923.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1899208767.000 #

Iteration   2: 0.135 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14844.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1900460556.000 #

Iteration   3: 0.138 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14491.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1904069962.000 #


# Run progress: 71.62% complete, ETA 00:04:03
# Fork: 2 of 2
# Warmup Iteration   1: 0.234 ms/op
# Warmup Iteration   2: 0.139 ms/op
Iteration   1: 0.140 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14284.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1901564303.000 #

Iteration   2: 0.135 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14807.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1900240287.000 #

Iteration   3: 0.135 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     14799.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1900946718.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.136 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.134, 0.136, 0.140), stdev = 0.002
  CI (99.9%): [0.130, 0.143] (assumes normal distribution)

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
  88148.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (14284.000, 14691.333, 14923.000), stdev = 248.194
  CI (99.9%): [88148.000, 88148.000] (assumes normal distribution)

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
  11406490593.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1899208767.000, 1901081765.500, 1904069962.000), stdev = 1660271.621
  CI (99.9%): [11406490593.000, 11406490593.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 72.97% complete, ETA 00:03:52
# Fork: 1 of 2
# Warmup Iteration   1: 0.379 ms/op
# Warmup Iteration   2: 0.230 ms/op
Iteration   1: 0.215 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9312.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1908361657.000 #

Iteration   2: 0.215 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9314.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1909625853.000 #

Iteration   3: 0.215 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9298.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1908765099.000 #


# Run progress: 74.32% complete, ETA 00:03:40
# Fork: 2 of 2
# Warmup Iteration   1: 0.499 ms/op
# Warmup Iteration   2: 0.229 ms/op
Iteration   1: 0.216 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9253.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1909853799.000 #

Iteration   2: 0.227 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     8816.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1912786267.000 #

Iteration   3: 0.221 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     9066.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1910151949.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.218 ±(99.9%) 0.014 ms/op [Average]
  (min, avg, max) = (0.215, 0.218, 0.227), stdev = 0.005
  CI (99.9%): [0.204, 0.232] (assumes normal distribution)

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
  55059.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (8816.000, 9176.500, 9314.000), stdev = 200.026
  CI (99.9%): [55059.000, 55059.000] (assumes normal distribution)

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
  11459544624.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1908361657.000, 1909924104.000, 1912786267.000), stdev = 1557069.045
  CI (99.9%): [11459544624.000, 11459544624.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 75.68% complete, ETA 00:03:29
# Fork: 1 of 2
# Warmup Iteration   1: 9357.266 ms/op
# Warmup Iteration   2: 6334.298 ms/op
Iteration   1: 6128.381 ms/op
Iteration   2: 6160.476 ms/op
Iteration   3: 6079.062 ms/op

# Run progress: 77.03% complete, ETA 00:03:25
# Fork: 2 of 2
# Warmup Iteration   1: 8437.665 ms/op
# Warmup Iteration   2: 6307.121 ms/op
Iteration   1: 6126.771 ms/op
Iteration   2: 6186.742 ms/op
Iteration   3: 6073.879 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  6125.885 ±(99.9%) 124.172 ms/op [Average]
  (min, avg, max) = (6073.879, 6125.885, 6186.742), stdev = 44.281
  CI (99.9%): [6001.713, 6250.057] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 78.38% complete, ETA 00:03:19
# Fork: 1 of 2
# Warmup Iteration   1: 1051.756 ms/op
# Warmup Iteration   2: 791.096 ms/op
Iteration   1: 761.514 ms/op
Iteration   2: 758.154 ms/op
Iteration   3: 770.561 ms/op

# Run progress: 79.73% complete, ETA 00:03:15
# Fork: 2 of 2
# Warmup Iteration   1: 1043.658 ms/op
# Warmup Iteration   2: 770.501 ms/op
Iteration   1: 797.176 ms/op
Iteration   2: 750.563 ms/op
Iteration   3: 767.641 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  767.601 ±(99.9%) 45.217 ms/op [Average]
  (min, avg, max) = (750.563, 767.601, 797.176), stdev = 16.125
  CI (99.9%): [722.385, 812.818] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 81.08% complete, ETA 00:03:10
# Fork: 1 of 2
# Warmup Iteration   1: 3579.608 ms/op
# Warmup Iteration   2: 1790.595 ms/op
Iteration   1: 1577.372 ms/op
Iteration   2: 1500.080 ms/op
Iteration   3: 1498.809 ms/op

# Run progress: 82.43% complete, ETA 00:02:57
# Fork: 2 of 2
# Warmup Iteration   1: 3821.234 ms/op
# Warmup Iteration   2: 1741.530 ms/op
Iteration   1: 1544.708 ms/op
Iteration   2: 1521.614 ms/op
Iteration   3: 1514.440 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1526.170 ±(99.9%) 84.619 ms/op [Average]
  (min, avg, max) = (1498.809, 1526.170, 1577.372), stdev = 30.176
  CI (99.9%): [1441.552, 1610.789] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 83.78% complete, ETA 00:02:44
# Fork: 1 of 2
# Warmup Iteration   1: Dec 03, 2026 1:47:19 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 1:47:19 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
4.359 ms/op
# Warmup Iteration   2: 2.850 ms/op
Iteration   1: 2.835 ms/op
Iteration   2: 2.837 ms/op
Iteration   3: 2.829 ms/op

# Run progress: 85.14% complete, ETA 00:02:30
# Fork: 2 of 2
# Warmup Iteration   1: Dec 03, 2026 1:47:30 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 1:47:30 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
4.067 ms/op
# Warmup Iteration   2: 2.864 ms/op
Iteration   1: 2.834 ms/op
Iteration   2: 2.811 ms/op
Iteration   3: 2.811 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  2.826 ±(99.9%) 0.034 ms/op [Average]
  (min, avg, max) = (2.811, 2.826, 2.837), stdev = 0.012
  CI (99.9%): [2.792, 2.860] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 86.49% complete, ETA 00:02:16
# Fork: 1 of 2
# Warmup Iteration   1: 19.447 ms/op
# Warmup Iteration   2: 15.092 ms/op
Iteration   1: 14.864 ms/op
Iteration   2: 14.791 ms/op
Iteration   3: 14.731 ms/op

# Run progress: 87.84% complete, ETA 00:02:02
# Fork: 2 of 2
# Warmup Iteration   1: 17.163 ms/op
# Warmup Iteration   2: 14.970 ms/op
Iteration   1: 14.904 ms/op
Iteration   2: 14.811 ms/op
Iteration   3: 14.762 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  14.810 ±(99.9%) 0.180 ms/op [Average]
  (min, avg, max) = (14.731, 14.810, 14.904), stdev = 0.064
  CI (99.9%): [14.630, 14.990] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 89.19% complete, ETA 00:01:48
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op

# Run progress: 90.54% complete, ETA 00:01:34
# Fork: 2 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   1: ≈ 10⁻⁴ ms/op
Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   3: ≈ 10⁻⁴ ms/op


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

# Run progress: 91.89% complete, ETA 00:01:20
# Fork: 1 of 2
# Warmup Iteration   1: 61.389 ms/op
# Warmup Iteration   2: 49.689 ms/op
Iteration   1: 48.194 ms/op
Iteration   2: 47.507 ms/op
Iteration   3: 47.412 ms/op

# Run progress: 93.24% complete, ETA 00:01:07
# Fork: 2 of 2
# Warmup Iteration   1: 62.853 ms/op
# Warmup Iteration   2: 50.159 ms/op
Iteration   1: 48.190 ms/op
Iteration   2: 47.480 ms/op
Iteration   3: 48.118 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  47.817 ±(99.9%) 1.083 ms/op [Average]
  (min, avg, max) = (47.412, 47.817, 48.194), stdev = 0.386
  CI (99.9%): [46.734, 48.900] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 94.59% complete, ETA 00:00:53
# Fork: 1 of 2
# Warmup Iteration   1: 10.657 ms/op
# Warmup Iteration   2: 8.351 ms/op
Iteration   1: 8.224 ms/op
Iteration   2: 8.074 ms/op
Iteration   3: 8.080 ms/op

# Run progress: 95.95% complete, ETA 00:00:40
# Fork: 2 of 2
# Warmup Iteration   1: 10.230 ms/op
# Warmup Iteration   2: 8.327 ms/op
Iteration   1: 8.211 ms/op
Iteration   2: 8.081 ms/op
Iteration   3: 8.075 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  8.124 ±(99.9%) 0.203 ms/op [Average]
  (min, avg, max) = (8.074, 8.124, 8.224), stdev = 0.072
  CI (99.9%): [7.921, 8.327] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 97.30% complete, ETA 00:00:26
# Fork: 1 of 2
# Warmup Iteration   1: 22.654 ms/op
# Warmup Iteration   2: 20.178 ms/op
Iteration   1: 20.028 ms/op
Iteration   2: 20.164 ms/op
Iteration   3: 20.195 ms/op

# Run progress: 98.65% complete, ETA 00:00:13
# Fork: 2 of 2
# Warmup Iteration   1: 23.197 ms/op
# Warmup Iteration   2: 20.080 ms/op
Iteration   1: 20.054 ms/op
Iteration   2: 20.144 ms/op
Iteration   3: 20.039 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  20.104 ±(99.9%) 0.202 ms/op [Average]
  (min, avg, max) = (20.028, 20.104, 20.195), stdev = 0.072
  CI (99.9%): [19.902, 20.306] (assumes normal distribution)


# Run complete. Total time: 00:16:24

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

Benchmark                                                                                             (model)  (nodes)  (optimized)  (trainCount)  Mode  Cnt            Score     Error  Units
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                        N/A      N/A          N/A           N/A  avgt    6           15.975 ±   0.162  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                               N/A      N/A          N/A           N/A  avgt    6            0.892 ±   0.013  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                           N/A      N/A          N/A           N/A  avgt    6            6.443 ±   0.114  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                          N/A      N/A          N/A           N/A  avgt    6            6.631 ±   0.130  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                               N/A      N/A          N/A           N/A  avgt    6           10.828 ±   0.117  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                           N/A      N/A          N/A           N/A  avgt    6          362.155 ±  21.605  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                                   N/A      N/A          N/A           N/A  avgt    6          724.232 ±  30.290  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                          N/A      N/A          N/A           N/A  avgt    6          404.323 ±  11.586  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                      N/A      N/A          N/A           N/A  avgt    6          880.934 ±  16.069  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                          N/A       20          N/A           N/A  avgt    6            0.079 ±   0.001  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                          N/A      100          N/A           N/A  avgt    6            6.169 ±   0.111  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                                   N/A      N/A          N/A           N/A  avgt    6            0.466 ±   0.013  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                         N/A      N/A          N/A           N/A  avgt    6            1.194 ±   0.030  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                                    N/A      N/A          N/A           N/A  avgt    6           21.777 ±  15.974  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                            N/A      N/A          N/A           N/A  avgt    6            8.010 ±   0.826  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                              N/A      N/A          N/A           N/A  avgt    6           18.613 ±   0.920  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A        false             1  avgt    6            4.178 ±   0.582  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A        false             4  avgt    6           16.697 ±   1.678  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A        false             8  avgt    6           33.604 ±   3.905  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A         true             1  avgt    6            0.048 ±   0.002  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A         true             4  avgt    6            0.136 ±   0.007  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                      N/A      N/A         true             8  avgt    6            0.216 ±   0.005  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A        false             1  avgt    6            4.046 ±   0.256  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A        false             1  avgt    6         2970.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A        false             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A        false             1  avgt    6  11977219837.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A        false             4  avgt    6           16.158 ±   0.776  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A        false             4  avgt    6          745.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A        false             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A        false             4  avgt    6  12004701059.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A        false             8  avgt    6           32.429 ±   0.680  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A        false             8  avgt    6          373.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A        false             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A        false             8  avgt    6  12071534053.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A         true             1  avgt    6            0.049 ±   0.002  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A         true             1  avgt    6       245202.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A         true             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A         true             1  avgt    6  11663844147.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A         true             4  avgt    6            0.136 ±   0.007  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A         true             4  avgt    6        88148.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A         true             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A         true             4  avgt    6  11406490593.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                              N/A      N/A         true             8  avgt    6            0.218 ±   0.014  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                              N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                              N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                                  N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                                  N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                                  N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                                  N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                         N/A      N/A         true             8  avgt    6        55059.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                               N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                               N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                                  N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                                  N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                     N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                     N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                                    N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                                    N/A      N/A         true             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                                    N/A      N/A         true             8  avgt    6  11459544624.000                #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                        N/A      N/A          N/A           N/A  avgt    6         6125.885 ± 124.172  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                           N/A      N/A          N/A           N/A  avgt    6          767.601 ±  45.217  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                                 N/A      N/A          N/A           N/A  avgt    6         1526.170 ±  84.619  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                          Full Gradient Theory      N/A          N/A           N/A  avgt    6            2.826 ±   0.034  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                        Simple Gradient Theory      N/A          N/A           N/A  avgt    6           14.810 ±   0.180  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      Parachor      N/A          N/A           N/A  avgt    6           ≈ 10⁻³            ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                        N/A      N/A          N/A           N/A  avgt    6           47.817 ±   1.083  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                            N/A      N/A          N/A           N/A  avgt    6            8.124 ±   0.203  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                           N/A      N/A          N/A           N/A  avgt    6           20.104 ±   0.202  ms/op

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
# Warmup Iteration   1: 87639.345 ms/op
Iteration   1: 85239.586 ms/op
Iteration   2: 84994.566 ms/op
Iteration   3: 85215.859 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  85150.004 ±(99.9%) 2465.367 ms/op [Average]
  (min, avg, max) = (84994.566, 85150.004, 85239.586), stdev = 135.135
  CI (99.9%): [82684.637, 87615.370] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:34:20
# Fork: 1 of 1
# Warmup Iteration   1: 147817.926 ms/op
Iteration   1: 144224.251 ms/op
Iteration   2: 143802.487 ms/op
Iteration   3: 143838.550 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  143955.096 ±(99.9%) 4265.231 ms/op [Average]
  (min, avg, max) = (143802.487, 143955.096, 144224.251), stdev = 233.792
  CI (99.9%): [139689.865, 148220.327] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:38:28
# Fork: 1 of 1
# Warmup Iteration   1: 16607.235 ms/op
Iteration   1: 12730.922 ms/op
Iteration   2: 12601.335 ms/op
Iteration   3: 12517.999 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  12616.752 ±(99.9%) 1957.465 ms/op [Average]
  (min, avg, max) = (12517.999, 12616.752, 12730.922), stdev = 107.295
  CI (99.9%): [10659.287, 14574.216] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:21:45
# Fork: 1 of 1
# Warmup Iteration   1: 16154.614 ms/op
Iteration   1: 12933.714 ms/op
Iteration   2: 12882.409 ms/op
Iteration   3: 12872.891 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  12896.338 ±(99.9%) 596.868 ms/op [Average]
  (min, avg, max) = (12872.891, 12896.338, 12933.714), stdev = 32.716
  CI (99.9%): [12299.470, 13493.206] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:12:56
# Fork: 1 of 1
# Warmup Iteration   1: 18531.134 ms/op
Iteration   1: 15085.740 ms/op
Iteration   2: 14875.743 ms/op
Iteration   3: 14887.128 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  14949.537 ±(99.9%) 2154.451 ms/op [Average]
  (min, avg, max) = (14875.743, 14949.537, 15085.740), stdev = 118.093
  CI (99.9%): [12795.086, 17103.988] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:07:19
# Fork: 1 of 1
# Warmup Iteration   1: 25479.586 ms/op
Iteration   1: 21328.630 ms/op
Iteration   2: 21167.544 ms/op
Iteration   3: 21117.535 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  21204.570 ±(99.9%) 2012.486 ms/op [Average]
  (min, avg, max) = (21117.535, 21204.570, 21328.630), stdev = 110.311
  CI (99.9%): [19192.083, 23217.056] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:03:18
# Fork: 1 of 1
# Warmup Iteration   1: 31176.321 ms/op
Iteration   1: 29331.197 ms/op
Iteration   2: 29191.922 ms/op
Iteration   3: 29140.574 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  29221.231 ±(99.9%) 1799.439 ms/op [Average]
  (min, avg, max) = (29140.574, 29221.231, 29331.197), stdev = 98.633
  CI (99.9%): [27421.792, 31020.670] (assumes normal distribution)


# Run complete. Total time: 00:21:47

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   85150.004 ± 2465.367  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  143955.096 ± 4265.231  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3   12616.752 ± 1957.465  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   12896.338 ±  596.868  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   14949.537 ± 2154.451  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   21204.570 ± 2012.486  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   29221.231 ± 1799.439  ms/op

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
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.282 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 3416 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=1.9984014e-14, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.421 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 397343 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 397.3 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.031 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (324 ms)
tpPropertyGrid[small]                                          103.077  (278 ms)
separationControlTransient[small]                              158.784  (1725 ms)
processSimulationSweep[SRK, small]                             380.828  (1446 ms)
processSimulationSweep[PR, small]                              382.559  (1450 ms)
processSurrogateDataset[small]                                 1419.23  (3074 ms)
twoFluidTransient[small]                                       688.187  (362 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 10.49 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (3 ms)
tpFlashWellFluidSrk                                            83.6406  (17 ms)
tpFlashWellFluidPr                                             83.6541  (20 ms)
tpFlashWellFluidWithProperties                                 5445.37  (23 ms)
phAndPsFlashWellFluid                                          2459.22  (32 ms)
Dec 03, 2026 12:40:43 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 12:40:43 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (186 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (79 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (191 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (32 ms)
saturationPointsWellFluid                                      1601.32  (118 ms)
singlePhaseGasPipelineSteadyState                              121.629  (649 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (1143 ms)
levenbergMarquardtAntoine                                      1837.31  (7 ms)
levenbergMarquardtDoubleExponential                            5.57177  (4 ms)
dataReconciliation[20]                                         7.89841  (0 ms)
dataReconciliation[100]                                        37.0132  (7 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.304 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 1.282 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  07:01 min
[INFO] Finished at: 2026-12-03T12:40:47Z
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
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.922 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 3002 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=0.0000000, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.007 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 50338 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 50.35 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.043 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (400 ms)
tpPropertyGrid[small]                                          103.077  (259 ms)
separationControlTransient[small]                              158.826  (3145 ms)
processSimulationSweep[SRK, small]                             380.828  (1347 ms)
processSimulationSweep[PR, small]                              382.559  (1561 ms)
processSurrogateDataset[small]                                 1419.23  (2843 ms)
twoFluidTransient[small]                                       685.784  (317 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 11.22 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (3 ms)
tpFlashWellFluidSrk                                            83.6406  (18 ms)
tpFlashWellFluidPr                                             83.6541  (24 ms)
tpFlashWellFluidWithProperties                                 5445.37  (24 ms)
phAndPsFlashWellFluid                                          2459.22  (34 ms)
Dec 03, 2026 1:33:05 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 1:33:05 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (213 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (72 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (165 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (30 ms)
saturationPointsWellFluid                                      1601.32  (124 ms)
singlePhaseGasPipelineSteadyState                              121.599  (628 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (1164 ms)
levenbergMarquardtAntoine                                      1837.31  (6 ms)
levenbergMarquardtDoubleExponential                            5.57177  (4 ms)
dataReconciliation[20]                                         7.89841  (0 ms)
dataReconciliation[100]                                        37.0132  (7 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.240 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.933 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:14 min
[INFO] Finished at: 2026-12-03T13:33:08Z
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

Largest changes (up to 10). Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| longrun.DynamicProcessBenchmark.separationControlTransient | 39989.4 | 85150 | +112.93% | Separate CIs |
| process.LargeProcessModelBenchmark.coldStartBuildRunReport | 44043.3 | 6125.89 | -86.09% | Separate CIs |
| process.LargeProcessModelBenchmark.rerunAfterRateChange | 5034.64 | 767.601 | -84.75% | Separate CIs |
| flash.TPflash_UMR.testFlash_UMR | 418.068 | 724.232 | +73.23% | Separate CIs |
| thermo.InterfacialTensionBenchmark.gasOilSurfaceTension (model=Parachor) | 0.000236125 | 0.000349398 | +47.97% | Overlapping CIs |
| longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp | 52716.3 | 29221.2 | -44.57% | Separate CIs |
| process.Compressor_Benchmark.compressorprocess | 19.4575 | 21.7774 | +11.92% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=false, trainCount=1) | 3.98183 | 4.17785 | +4.92% | Overlapping CIs |
| process.TEGprocess.testTEGprocess | 1603.71 | 1526.17 | -4.83% | Overlapping CIs |
| flash.TPflash.testFlash | 352.802 | 362.155 | +2.65% | Overlapping CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

```
