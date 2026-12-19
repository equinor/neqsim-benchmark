# NeqSim 3.32.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.31.0 |
| Current | 3.32.0 |
| Source commit | `49ec19c85da4d6eba935499a25c30a405b212f2c` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/50454632472) |
| Status | complete |


## benchmark-revision.json

```text
{
  "number": 20,
  "label": "B20-89e933a40a69",
  "fingerprint": "89e933a40a69eb3d27bec86557233fa124f224608dde7873c686bab5c638449f",
  "source_commit": "49ec19c85da4d6eba935499a25c30a405b212f2c",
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
Address sizes:                           48 bits physical, 48 bits virtual
Byte Order:                              Little Endian
CPU(s):                                  4
On-line CPU(s) list:                     0-3
Vendor ID:                               AuthenticAMD
Model name:                              AMD EPYC 7763 64-Core Processor
CPU family:                              25
Model:                                   1
Thread(s) per core:                      2
Core(s) per socket:                      2
Socket(s):                               1
Stepping:                                1
BogoMIPS:                                4890.86
Flags:                                   fpu vme de pse tsc msr pae mce cx8 apic sep mtrr pge mca cmov pat pse36 clflush mmx fxsr sse sse2 ht syscall nx mmxext fxsr_opt pdpe1gb rdtscp lm constant_tsc rep_good nopl tsc_reliable nonstop_tsc cpuid extd_apicid aperfmperf tsc_known_freq pni pclmulqdq ssse3 fma cx16 pcid sse4_1 sse4_2 movbe popcnt aes xsave avx f16c rdrand hypervisor lahf_lm cmp_legacy svm cr8_legacy abm sse4a misalignsse 3dnowprefetch osvw topoext vmmcall fsgsbase bmi1 avx2 smep bmi2 erms invpcid rdseed adx smap clflushopt clwb sha_ni xsaveopt xsavec xgetbv1 xsaves user_shstk clzero xsaveerptr rdpru arat npt nrip_save tsc_scale vmcb_clean flushbyasid decodeassists pausefilter pfthreshold v_vmsave_vmload umip vaes vpclmulqdq rdpid fsrm
Virtualization:                          AMD-V
Hypervisor vendor:                       Microsoft
Virtualization type:                     full
L1d cache:                               64 KiB (2 instances)
L1i cache:                               64 KiB (2 instances)
L2 cache:                                1 MiB (2 instances)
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
| baseline | 3.31.0 | passed |
| current | 3.32.0 | passed |

```


## baseline-artifact.json

```text
{
  "requested_version": "3.31.0",
  "version": "3.31.0",
  "jar": "/home/runner/.m2/repository/com/equinor/neqsim/neqsim/3.31.0/neqsim-3.31.0.jar",
  "source": "embedded Maven pom.properties"
}

```


## current-artifact.json

```text
{
  "requested_version": "3.32.0",
  "version": "3.32.0",
  "jar": "/home/runner/.m2/repository/com/equinor/neqsim/neqsim/3.32.0/neqsim-3.32.0.jar",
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
[INFO] Total time:  5.150 s
[INFO] Finished at: 2026-12-19T06:30:35Z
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
[INFO] Total time:  17.678 s
[INFO] Finished at: 2026-12-19T06:30:54Z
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
# Warmup Iteration   1: 19.663 ms/op
# Warmup Iteration   2: 14.696 ms/op
Iteration   1: 14.499 ms/op
Iteration   2: 14.317 ms/op
Iteration   3: 14.206 ms/op

# Run progress: 0.69% complete, ETA 00:28:57
# Fork: 2 of 2
# Warmup Iteration   1: 20.121 ms/op
# Warmup Iteration   2: 14.863 ms/op
Iteration   1: 14.693 ms/op
Iteration   2: 14.326 ms/op
Iteration   3: 14.196 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  14.373 ±(99.9%) 0.536 ms/op [Average]
  (min, avg, max) = (14.196, 14.373, 14.693), stdev = 0.191
  CI (99.9%): [13.836, 14.909] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 1.39% complete, ETA 00:28:49
# Fork: 1 of 2
# Warmup Iteration   1: 2.398 ms/op
# Warmup Iteration   2: 1.130 ms/op
Iteration   1: 1.130 ms/op
Iteration   2: 1.091 ms/op
Iteration   3: 1.079 ms/op

# Run progress: 2.08% complete, ETA 00:28:39
# Fork: 2 of 2
# Warmup Iteration   1: 2.091 ms/op
# Warmup Iteration   2: 1.126 ms/op
Iteration   1: 1.109 ms/op
Iteration   2: 1.087 ms/op
Iteration   3: 1.078 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  1.096 ±(99.9%) 0.057 ms/op [Average]
  (min, avg, max) = (1.078, 1.096, 1.130), stdev = 0.020
  CI (99.9%): [1.039, 1.152] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 2.78% complete, ETA 00:28:26
# Fork: 1 of 2
# Warmup Iteration   1: 18.048 ms/op
# Warmup Iteration   2: 8.898 ms/op
Iteration   1: 7.942 ms/op
Iteration   2: 7.911 ms/op
Iteration   3: 7.869 ms/op

# Run progress: 3.47% complete, ETA 00:28:11
# Fork: 2 of 2
# Warmup Iteration   1: 17.420 ms/op
# Warmup Iteration   2: 8.459 ms/op
Iteration   1: 8.037 ms/op
Iteration   2: 7.883 ms/op
Iteration   3: 7.910 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  7.925 ±(99.9%) 0.169 ms/op [Average]
  (min, avg, max) = (7.869, 7.925, 8.037), stdev = 0.060
  CI (99.9%): [7.757, 8.094] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 4.17% complete, ETA 00:27:58
# Fork: 1 of 2
# Warmup Iteration   1: 18.124 ms/op
# Warmup Iteration   2: 10.170 ms/op
Iteration   1: 8.146 ms/op
Iteration   2: 8.216 ms/op
Iteration   3: 8.080 ms/op

# Run progress: 4.86% complete, ETA 00:27:46
# Fork: 2 of 2
# Warmup Iteration   1: 18.634 ms/op
# Warmup Iteration   2: 9.452 ms/op
Iteration   1: 8.408 ms/op
Iteration   2: 8.216 ms/op
Iteration   3: 8.232 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  8.216 ±(99.9%) 0.309 ms/op [Average]
  (min, avg, max) = (8.080, 8.216, 8.408), stdev = 0.110
  CI (99.9%): [7.907, 8.525] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 5.56% complete, ETA 00:27:35
# Fork: 1 of 2
# Warmup Iteration   1: 26.622 ms/op
# Warmup Iteration   2: 15.843 ms/op
Iteration   1: 13.631 ms/op
Iteration   2: 13.567 ms/op
Iteration   3: 13.469 ms/op

# Run progress: 6.25% complete, ETA 00:27:23
# Fork: 2 of 2
# Warmup Iteration   1: 23.826 ms/op
# Warmup Iteration   2: 15.419 ms/op
Iteration   1: 13.678 ms/op
Iteration   2: 13.453 ms/op
Iteration   3: 13.407 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  13.534 ±(99.9%) 0.302 ms/op [Average]
  (min, avg, max) = (13.407, 13.534, 13.678), stdev = 0.108
  CI (99.9%): [13.232, 13.836] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 6.94% complete, ETA 00:27:10
# Fork: 1 of 2
# Warmup Iteration   1: 2303.527 ms/op
# Warmup Iteration   2: 667.399 ms/op
Iteration   1: 505.333 ms/op
Iteration   2: 473.060 ms/op
Iteration   3: 477.423 ms/op

# Run progress: 7.64% complete, ETA 00:26:48
# Fork: 2 of 2
# Warmup Iteration   1: 2387.961 ms/op
# Warmup Iteration   2: 691.298 ms/op
Iteration   1: 522.516 ms/op
Iteration   2: 474.501 ms/op
Iteration   3: 480.172 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  488.834 ±(99.9%) 57.004 ms/op [Average]
  (min, avg, max) = (473.060, 488.834, 522.516), stdev = 20.328
  CI (99.9%): [431.830, 545.838] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 8.33% complete, ETA 00:26:30
# Fork: 1 of 2
# Warmup Iteration   1: 2711.779 ms/op
# Warmup Iteration   2: 1084.928 ms/op
Iteration   1: 918.090 ms/op
Iteration   2: 919.597 ms/op
Iteration   3: 833.546 ms/op

# Run progress: 9.03% complete, ETA 00:26:29
# Fork: 2 of 2
# Warmup Iteration   1: 2913.691 ms/op
# Warmup Iteration   2: 1179.909 ms/op
Iteration   1: 896.162 ms/op
Iteration   2: 845.422 ms/op
Iteration   3: 841.651 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  875.745 ±(99.9%) 112.137 ms/op [Average]
  (min, avg, max) = (833.546, 875.745, 919.597), stdev = 39.989
  CI (99.9%): [763.608, 987.881] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 9.72% complete, ETA 00:26:28
# Fork: 1 of 2
# Warmup Iteration   1: 1188.587 ms/op
# Warmup Iteration   2: 522.548 ms/op
Iteration   1: 503.769 ms/op
Iteration   2: 501.087 ms/op
Iteration   3: 497.306 ms/op

# Run progress: 10.42% complete, ETA 00:26:07
# Fork: 2 of 2
# Warmup Iteration   1: 1224.614 ms/op
# Warmup Iteration   2: 526.883 ms/op
Iteration   1: 503.764 ms/op
Iteration   2: 500.131 ms/op
Iteration   3: 496.375 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  500.405 ±(99.9%) 8.777 ms/op [Average]
  (min, avg, max) = (496.375, 500.405, 503.769), stdev = 3.130
  CI (99.9%): [491.628, 509.183] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 11.11% complete, ETA 00:25:53
# Fork: 1 of 2
# Warmup Iteration   1: 2723.453 ms/op
# Warmup Iteration   2: 1293.583 ms/op
Iteration   1: 1142.311 ms/op
Iteration   2: 1134.080 ms/op
Iteration   3: 1121.886 ms/op

# Run progress: 11.81% complete, ETA 00:25:42
# Fork: 2 of 2
# Warmup Iteration   1: 2564.648 ms/op
# Warmup Iteration   2: 1266.801 ms/op
Iteration   1: 1180.648 ms/op
Iteration   2: 1141.819 ms/op
Iteration   3: 1123.289 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  1140.672 ±(99.9%) 60.152 ms/op [Average]
  (min, avg, max) = (1121.886, 1140.672, 1180.648), stdev = 21.451
  CI (99.9%): [1080.521, 1200.824] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 12.50% complete, ETA 00:25:31
# Fork: 1 of 2
# Warmup Iteration   1: 0.088 ms/op
# Warmup Iteration   2: 0.048 ms/op
Iteration   1: 0.048 ms/op
Iteration   2: 0.048 ms/op
Iteration   3: 0.047 ms/op

# Run progress: 13.19% complete, ETA 00:25:06
# Fork: 2 of 2
# Warmup Iteration   1: 0.081 ms/op
# Warmup Iteration   2: 0.048 ms/op
Iteration   1: 0.047 ms/op
Iteration   2: 0.047 ms/op
Iteration   3: 0.047 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.047 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.047, 0.047, 0.048), stdev = 0.001
  CI (99.9%): [0.047, 0.048] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 13.89% complete, ETA 00:24:43
# Fork: 1 of 2
# Warmup Iteration   1: 4.308 ms/op
# Warmup Iteration   2: 2.997 ms/op
Iteration   1: 2.925 ms/op
Iteration   2: 2.877 ms/op
Iteration   3: 2.910 ms/op

# Run progress: 14.58% complete, ETA 00:24:21
# Fork: 2 of 2
# Warmup Iteration   1: 4.188 ms/op
# Warmup Iteration   2: 3.026 ms/op
Iteration   1: 3.001 ms/op
Iteration   2: 2.947 ms/op
Iteration   3: 2.959 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  2.936 ±(99.9%) 0.120 ms/op [Average]
  (min, avg, max) = (2.877, 2.936, 3.001), stdev = 0.043
  CI (99.9%): [2.817, 3.056] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 15.28% complete, ETA 00:24:00
# Fork: 1 of 2
# Warmup Iteration   1: 0.860 ms/op
# Warmup Iteration   2: 0.580 ms/op
Iteration   1: 0.581 ms/op
Iteration   2: 0.581 ms/op
Iteration   3: 0.572 ms/op

# Run progress: 15.97% complete, ETA 00:23:40
# Fork: 2 of 2
# Warmup Iteration   1: 1.044 ms/op
# Warmup Iteration   2: 0.614 ms/op
Iteration   1: 0.576 ms/op
Iteration   2: 0.579 ms/op
Iteration   3: 0.579 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.578 ±(99.9%) 0.010 ms/op [Average]
  (min, avg, max) = (0.572, 0.578, 0.581), stdev = 0.003
  CI (99.9%): [0.569, 0.588] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 16.67% complete, ETA 00:23:22
# Fork: 1 of 2
# Warmup Iteration   1: 2.287 ms/op
# Warmup Iteration   2: 1.548 ms/op
Iteration   1: 1.501 ms/op
Iteration   2: 1.530 ms/op
Iteration   3: 1.512 ms/op

# Run progress: 17.36% complete, ETA 00:23:03
# Fork: 2 of 2
# Warmup Iteration   1: 2.187 ms/op
# Warmup Iteration   2: 1.555 ms/op
Iteration   1: 1.509 ms/op
Iteration   2: 1.492 ms/op
Iteration   3: 1.496 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  1.507 ±(99.9%) 0.038 ms/op [Average]
  (min, avg, max) = (1.492, 1.507, 1.530), stdev = 0.013
  CI (99.9%): [1.469, 1.544] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 18.06% complete, ETA 00:22:45
# Fork: 1 of 2
# Warmup Iteration   1: 184.481 ms/op
# Warmup Iteration   2: 37.996 ms/op
Iteration   1: 43.767 ms/op
Iteration   2: 37.739 ms/op
Iteration   3: 26.950 ms/op

# Run progress: 18.75% complete, ETA 00:22:29
# Fork: 2 of 2
# Warmup Iteration   1: 250.717 ms/op
# Warmup Iteration   2: 41.035 ms/op
Iteration   1: 32.860 ms/op
Iteration   2: 39.651 ms/op
Iteration   3: 27.938 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  34.817 ±(99.9%) 18.813 ms/op [Average]
  (min, avg, max) = (26.950, 34.817, 43.767), stdev = 6.709
  CI (99.9%): [16.004, 53.631] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 19.44% complete, ETA 00:22:12
# Fork: 1 of 2
# Warmup Iteration   1: 2109.034 ms/op
# Warmup Iteration   2: 403.241 ms/op
Iteration   1: 297.588 ms/op
Iteration   2: 303.330 ms/op
Iteration   3: 276.072 ms/op

# Run progress: 20.14% complete, ETA 00:21:58
# Fork: 2 of 2
# Warmup Iteration   1: 2080.094 ms/op
# Warmup Iteration   2: 425.911 ms/op
Iteration   1: 306.388 ms/op
Iteration   2: 263.224 ms/op
Iteration   3: 253.798 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  283.400 ±(99.9%) 62.250 ms/op [Average]
  (min, avg, max) = (253.798, 283.400, 306.388), stdev = 22.199
  CI (99.9%): [221.150, 345.650] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 20.83% complete, ETA 00:21:44
# Fork: 1 of 2
# Warmup Iteration   1: 2293.465 ms/op
# Warmup Iteration   2: 588.805 ms/op
Iteration   1: 468.716 ms/op
Iteration   2: 417.400 ms/op
Iteration   3: 419.676 ms/op

# Run progress: 21.53% complete, ETA 00:21:33
# Fork: 2 of 2
# Warmup Iteration   1: 2397.924 ms/op
# Warmup Iteration   2: 597.494 ms/op
Iteration   1: 472.889 ms/op
Iteration   2: 428.147 ms/op
Iteration   3: 427.879 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  439.118 ±(99.9%) 69.968 ms/op [Average]
  (min, avg, max) = (417.400, 439.118, 472.889), stdev = 24.951
  CI (99.9%): [369.149, 509.086] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 22.22% complete, ETA 00:21:23
# Fork: 1 of 2
# Warmup Iteration   1: 2448.052 ms/op
# Warmup Iteration   2: 696.887 ms/op
Iteration   1: 466.938 ms/op
Iteration   2: 426.723 ms/op
Iteration   3: 428.527 ms/op

# Run progress: 22.92% complete, ETA 00:21:11
# Fork: 2 of 2
# Warmup Iteration   1: 2466.276 ms/op
# Warmup Iteration   2: 701.502 ms/op
Iteration   1: 475.095 ms/op
Iteration   2: 426.945 ms/op
Iteration   3: 430.837 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  442.511 ±(99.9%) 62.475 ms/op [Average]
  (min, avg, max) = (426.723, 442.511, 475.095), stdev = 22.279
  CI (99.9%): [380.036, 504.986] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 23.61% complete, ETA 00:21:00
# Fork: 1 of 2
# Warmup Iteration   1: 2535.764 ms/op
# Warmup Iteration   2: 613.713 ms/op
Iteration   1: 412.971 ms/op
Iteration   2: 370.807 ms/op
Iteration   3: 374.872 ms/op

# Run progress: 24.31% complete, ETA 00:20:50
# Fork: 2 of 2
# Warmup Iteration   1: 2357.204 ms/op
# Warmup Iteration   2: 524.454 ms/op
Iteration   1: 397.153 ms/op
Iteration   2: 379.264 ms/op
Iteration   3: 369.364 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  384.072 ±(99.9%) 48.672 ms/op [Average]
  (min, avg, max) = (369.364, 384.072, 412.971), stdev = 17.357
  CI (99.9%): [335.400, 432.744] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 25.00% complete, ETA 00:20:38
# Fork: 1 of 2
# Warmup Iteration   1: 2875.578 ms/op
# Warmup Iteration   2: 809.899 ms/op
Iteration   1: 640.588 ms/op
Iteration   2: 555.432 ms/op
Iteration   3: 544.753 ms/op

# Run progress: 25.69% complete, ETA 00:20:30
# Fork: 2 of 2
# Warmup Iteration   1: 2883.215 ms/op
# Warmup Iteration   2: 822.891 ms/op
Iteration   1: 666.734 ms/op
Iteration   2: 736.556 ms/op
Iteration   3: 574.608 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  619.778 ±(99.9%) 210.162 ms/op [Average]
  (min, avg, max) = (544.753, 619.778, 736.556), stdev = 74.946
  CI (99.9%): [409.616, 829.941] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 26.39% complete, ETA 00:20:21
# Fork: 1 of 2
# Warmup Iteration   1: 2381.046 ms/op
# Warmup Iteration   2: 622.928 ms/op
Iteration   1: 462.374 ms/op
Iteration   2: 413.577 ms/op
Iteration   3: 435.702 ms/op

# Run progress: 27.08% complete, ETA 00:20:10
# Fork: 2 of 2
# Warmup Iteration   1: 2576.602 ms/op
# Warmup Iteration   2: 787.271 ms/op
Iteration   1: 467.278 ms/op
Iteration   2: 447.558 ms/op
Iteration   3: 432.981 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  443.245 ±(99.9%) 56.147 ms/op [Average]
  (min, avg, max) = (413.577, 443.245, 467.278), stdev = 20.023
  CI (99.9%): [387.098, 499.393] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 27.78% complete, ETA 00:19:59
# Fork: 1 of 2
# Warmup Iteration   1: 2331.179 ms/op
# Warmup Iteration   2: 551.739 ms/op
Iteration   1: 366.683 ms/op
Iteration   2: 343.592 ms/op
Iteration   3: 344.619 ms/op

# Run progress: 28.47% complete, ETA 00:19:47
# Fork: 2 of 2
# Warmup Iteration   1: 2279.729 ms/op
# Warmup Iteration   2: 458.885 ms/op
Iteration   1: 355.167 ms/op
Iteration   2: 348.111 ms/op
Iteration   3: 352.612 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  351.797 ±(99.9%) 23.994 ms/op [Average]
  (min, avg, max) = (343.592, 351.797, 366.683), stdev = 8.557
  CI (99.9%): [327.803, 375.791] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 29.17% complete, ETA 00:19:34
# Fork: 1 of 2
# Warmup Iteration   1: 3147.399 ms/op
# Warmup Iteration   2: 1042.996 ms/op
Iteration   1: 909.113 ms/op
Iteration   2: 856.361 ms/op
Iteration   3: 816.937 ms/op

# Run progress: 29.86% complete, ETA 00:19:27
# Fork: 2 of 2
# Warmup Iteration   1: 2959.899 ms/op
# Warmup Iteration   2: 1250.497 ms/op
Iteration   1: 881.120 ms/op
Iteration   2: 865.845 ms/op
Iteration   3: 825.020 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  859.066 ±(99.9%) 96.965 ms/op [Average]
  (min, avg, max) = (816.937, 859.066, 909.113), stdev = 34.579
  CI (99.9%): [762.101, 956.031] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 30.56% complete, ETA 00:19:20
# Fork: 1 of 2
# Warmup Iteration   1: 3412.189 ms/op
# Warmup Iteration   2: 1267.888 ms/op
Iteration   1: 1151.013 ms/op
Iteration   2: 1073.026 ms/op
Iteration   3: 1047.965 ms/op

# Run progress: 31.25% complete, ETA 00:19:11
# Fork: 2 of 2
# Warmup Iteration   1: 3233.174 ms/op
# Warmup Iteration   2: 1250.735 ms/op
Iteration   1: 1149.829 ms/op
Iteration   2: 1082.272 ms/op
Iteration   3: 1077.306 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1096.902 ±(99.9%) 120.887 ms/op [Average]
  (min, avg, max) = (1047.965, 1096.902, 1151.013), stdev = 43.110
  CI (99.9%): [976.015, 1217.789] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 31.94% complete, ETA 00:19:02
# Fork: 1 of 2
# Warmup Iteration   1: 3449.829 ms/op
# Warmup Iteration   2: 1243.570 ms/op
Iteration   1: 1121.794 ms/op
Iteration   2: 1081.603 ms/op
Iteration   3: 1075.835 ms/op

# Run progress: 32.64% complete, ETA 00:18:52
# Fork: 2 of 2
# Warmup Iteration   1: 3461.399 ms/op
# Warmup Iteration   2: 1265.293 ms/op
Iteration   1: 1127.094 ms/op
Iteration   2: 1117.176 ms/op
Iteration   3: 1070.466 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1098.995 ±(99.9%) 71.961 ms/op [Average]
  (min, avg, max) = (1070.466, 1098.995, 1127.094), stdev = 25.662
  CI (99.9%): [1027.034, 1170.956] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 33.33% complete, ETA 00:18:43
# Fork: 1 of 2
# Warmup Iteration   1: 3003.699 ms/op
# Warmup Iteration   2: 1132.527 ms/op
Iteration   1: 1022.953 ms/op
Iteration   2: 1006.823 ms/op
Iteration   3: 1014.402 ms/op

# Run progress: 34.03% complete, ETA 00:18:31
# Fork: 2 of 2
# Warmup Iteration   1: 3269.256 ms/op
# Warmup Iteration   2: 1115.003 ms/op
Iteration   1: 1031.798 ms/op
Iteration   2: 1012.656 ms/op
Iteration   3: 969.486 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1009.686 ±(99.9%) 60.407 ms/op [Average]
  (min, avg, max) = (969.486, 1009.686, 1031.798), stdev = 21.542
  CI (99.9%): [949.279, 1070.094] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 34.72% complete, ETA 00:18:22
# Fork: 1 of 2
# Warmup Iteration   1: 3991.162 ms/op
# Warmup Iteration   2: 1562.024 ms/op
Iteration   1: 1384.379 ms/op
Iteration   2: 1381.747 ms/op
Iteration   3: 1138.234 ms/op

# Run progress: 35.42% complete, ETA 00:18:16
# Fork: 2 of 2
# Warmup Iteration   1: 4082.492 ms/op
# Warmup Iteration   2: 1416.501 ms/op
Iteration   1: 1423.408 ms/op
Iteration   2: 1232.516 ms/op
Iteration   3: 1153.091 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1285.563 ±(99.9%) 354.895 ms/op [Average]
  (min, avg, max) = (1138.234, 1285.563, 1423.408), stdev = 126.559
  CI (99.9%): [930.668, 1640.457] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 36.11% complete, ETA 00:18:10
# Fork: 1 of 2
# Warmup Iteration   1: 3599.667 ms/op
# Warmup Iteration   2: 1283.688 ms/op
Iteration   1: 1173.064 ms/op
Iteration   2: 1106.014 ms/op
Iteration   3: 1071.037 ms/op

# Run progress: 36.81% complete, ETA 00:18:00
# Fork: 2 of 2
# Warmup Iteration   1: 3581.132 ms/op
# Warmup Iteration   2: 1226.003 ms/op
Iteration   1: 1119.904 ms/op
Iteration   2: 1079.718 ms/op
Iteration   3: 1084.847 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1105.764 ±(99.9%) 105.306 ms/op [Average]
  (min, avg, max) = (1071.037, 1105.764, 1173.064), stdev = 37.553
  CI (99.9%): [1000.458, 1211.070] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 37.50% complete, ETA 00:17:50
# Fork: 1 of 2
# Warmup Iteration   1: 3007.101 ms/op
# Warmup Iteration   2: 1205.236 ms/op
Iteration   1: 1036.871 ms/op
Iteration   2: 987.943 ms/op
Iteration   3: 966.573 ms/op

# Run progress: 38.19% complete, ETA 00:17:41
# Fork: 2 of 2
# Warmup Iteration   1: 3139.805 ms/op
# Warmup Iteration   2: 1256.911 ms/op
Iteration   1: 1027.081 ms/op
Iteration   2: 975.552 ms/op
Iteration   3: 945.214 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  989.872 ±(99.9%) 99.849 ms/op [Average]
  (min, avg, max) = (945.214, 989.872, 1036.871), stdev = 35.607
  CI (99.9%): [890.023, 1089.722] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 38.89% complete, ETA 00:17:32
# Fork: 1 of 2
# Warmup Iteration   1: 1072.783 ms/op
# Warmup Iteration   2: 135.610 ms/op
Iteration   1: 92.411 ms/op
Iteration   2: 84.984 ms/op
Iteration   3: 79.803 ms/op

# Run progress: 39.58% complete, ETA 00:17:18
# Fork: 2 of 2
# Warmup Iteration   1: 1060.106 ms/op
# Warmup Iteration   2: 145.447 ms/op
Iteration   1: 90.088 ms/op
Iteration   2: 77.736 ms/op
Iteration   3: 85.717 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  85.123 ±(99.9%) 15.913 ms/op [Average]
  (min, avg, max) = (77.736, 85.123, 92.411), stdev = 5.675
  CI (99.9%): [69.210, 101.036] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 40.28% complete, ETA 00:17:04
# Fork: 1 of 2
# Warmup Iteration   1: 2577.673 ms/op
# Warmup Iteration   2: 438.603 ms/op
Iteration   1: 279.945 ms/op
Iteration   2: 267.654 ms/op
Iteration   3: 259.056 ms/op

# Run progress: 40.97% complete, ETA 00:16:52
# Fork: 2 of 2
# Warmup Iteration   1: 2081.823 ms/op
# Warmup Iteration   2: 419.650 ms/op
Iteration   1: 281.745 ms/op
Iteration   2: 265.291 ms/op
Iteration   3: 254.466 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  268.026 ±(99.9%) 30.775 ms/op [Average]
  (min, avg, max) = (254.466, 268.026, 281.745), stdev = 10.975
  CI (99.9%): [237.251, 298.801] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 41.67% complete, ETA 00:16:38
# Fork: 1 of 2
# Warmup Iteration   1: 2351.947 ms/op
# Warmup Iteration   2: 413.172 ms/op
Iteration   1: 297.856 ms/op
Iteration   2: 265.189 ms/op
Iteration   3: 255.612 ms/op

# Run progress: 42.36% complete, ETA 00:16:25
# Fork: 2 of 2
# Warmup Iteration   1: 2255.547 ms/op
# Warmup Iteration   2: 518.525 ms/op
Iteration   1: 305.998 ms/op
Iteration   2: 269.404 ms/op
Iteration   3: 258.339 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  275.400 ±(99.9%) 59.662 ms/op [Average]
  (min, avg, max) = (255.612, 275.400, 305.998), stdev = 21.276
  CI (99.9%): [215.737, 335.062] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 43.06% complete, ETA 00:16:12
# Fork: 1 of 2
# Warmup Iteration   1: 1058.239 ms/op
# Warmup Iteration   2: 192.366 ms/op
Iteration   1: 133.578 ms/op
Iteration   2: 124.870 ms/op
Iteration   3: 125.111 ms/op

# Run progress: 43.75% complete, ETA 00:15:59
# Fork: 2 of 2
# Warmup Iteration   1: 1054.081 ms/op
# Warmup Iteration   2: 223.883 ms/op
Iteration   1: 149.701 ms/op
Iteration   2: 128.305 ms/op
Iteration   3: 126.522 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  131.348 ±(99.9%) 26.757 ms/op [Average]
  (min, avg, max) = (124.870, 131.348, 149.701), stdev = 9.542
  CI (99.9%): [104.591, 158.105] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 44.44% complete, ETA 00:15:45
# Fork: 1 of 2
# Warmup Iteration   1: 335.194 ms/op
# Warmup Iteration   2: 46.318 ms/op
Iteration   1: 37.755 ms/op
Iteration   2: 39.939 ms/op
Iteration   3: 35.854 ms/op

# Run progress: 45.14% complete, ETA 00:15:32
# Fork: 2 of 2
# Warmup Iteration   1: 346.746 ms/op
# Warmup Iteration   2: 48.436 ms/op
Iteration   1: 32.335 ms/op
Iteration   2: 26.435 ms/op
Iteration   3: 24.066 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  32.731 ±(99.9%) 17.817 ms/op [Average]
  (min, avg, max) = (24.066, 32.731, 39.939), stdev = 6.354
  CI (99.9%): [14.914, 50.548] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 45.83% complete, ETA 00:15:19
# Fork: 1 of 2
# Warmup Iteration   1: 528.631 ms/op
# Warmup Iteration   2: 78.310 ms/op
Iteration   1: 58.020 ms/op
Iteration   2: 46.496 ms/op
Iteration   3: 50.423 ms/op

# Run progress: 46.53% complete, ETA 00:15:05
# Fork: 2 of 2
# Warmup Iteration   1: 669.181 ms/op
# Warmup Iteration   2: 81.623 ms/op
Iteration   1: 57.954 ms/op
Iteration   2: 51.795 ms/op
Iteration   3: 41.218 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  50.984 ±(99.9%) 18.371 ms/op [Average]
  (min, avg, max) = (41.218, 50.984, 58.020), stdev = 6.551
  CI (99.9%): [32.614, 69.355] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 47.22% complete, ETA 00:14:52
# Fork: 1 of 2
# Warmup Iteration   1: 335.618 ms/op
# Warmup Iteration   2: 55.751 ms/op
Iteration   1: 43.349 ms/op
Iteration   2: 36.903 ms/op
Iteration   3: 35.397 ms/op

# Run progress: 47.92% complete, ETA 00:14:39
# Fork: 2 of 2
# Warmup Iteration   1: 296.248 ms/op
# Warmup Iteration   2: 65.458 ms/op
Iteration   1: 42.831 ms/op
Iteration   2: 27.995 ms/op
Iteration   3: 25.227 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  35.284 ±(99.9%) 20.944 ms/op [Average]
  (min, avg, max) = (25.227, 35.284, 43.349), stdev = 7.469
  CI (99.9%): [14.340, 56.228] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 48.61% complete, ETA 00:14:26
# Fork: 1 of 2
# Warmup Iteration   1: 2134.840 ms/op
# Warmup Iteration   2: 407.421 ms/op
Iteration   1: 267.323 ms/op
Iteration   2: 232.797 ms/op
Iteration   3: 223.285 ms/op

# Run progress: 49.31% complete, ETA 00:14:13
# Fork: 2 of 2
# Warmup Iteration   1: 2231.582 ms/op
# Warmup Iteration   2: 405.847 ms/op
Iteration   1: 254.447 ms/op
Iteration   2: 233.740 ms/op
Iteration   3: 225.612 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  239.534 ±(99.9%) 49.077 ms/op [Average]
  (min, avg, max) = (223.285, 239.534, 267.323), stdev = 17.501
  CI (99.9%): [190.457, 288.611] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 50.00% complete, ETA 00:14:01
# Fork: 1 of 2
# Warmup Iteration   1: 2482.482 ms/op
# Warmup Iteration   2: 543.614 ms/op
Iteration   1: 402.213 ms/op
Iteration   2: 381.093 ms/op
Iteration   3: 378.903 ms/op

# Run progress: 50.69% complete, ETA 00:13:49
# Fork: 2 of 2
# Warmup Iteration   1: 2398.145 ms/op
# Warmup Iteration   2: 587.069 ms/op
Iteration   1: 407.203 ms/op
Iteration   2: 383.346 ms/op
Iteration   3: 379.415 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  388.695 ±(99.9%) 35.330 ms/op [Average]
  (min, avg, max) = (378.903, 388.695, 407.203), stdev = 12.599
  CI (99.9%): [353.365, 424.026] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 51.39% complete, ETA 00:13:37
# Fork: 1 of 2
# Warmup Iteration   1: 2504.086 ms/op
# Warmup Iteration   2: 593.886 ms/op
Iteration   1: 401.355 ms/op
Iteration   2: 391.863 ms/op
Iteration   3: 379.332 ms/op

# Run progress: 52.08% complete, ETA 00:13:26
# Fork: 2 of 2
# Warmup Iteration   1: 2333.416 ms/op
# Warmup Iteration   2: 553.681 ms/op
Iteration   1: 389.176 ms/op
Iteration   2: 373.427 ms/op
Iteration   3: 374.491 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  384.941 ±(99.9%) 30.935 ms/op [Average]
  (min, avg, max) = (373.427, 384.941, 401.355), stdev = 11.032
  CI (99.9%): [354.006, 415.876] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 52.78% complete, ETA 00:13:14
# Fork: 1 of 2
# Warmup Iteration   1: 2398.261 ms/op
# Warmup Iteration   2: 514.154 ms/op
Iteration   1: 375.273 ms/op
Iteration   2: 355.432 ms/op
Iteration   3: 351.684 ms/op

# Run progress: 53.47% complete, ETA 00:13:02
# Fork: 2 of 2
# Warmup Iteration   1: 2527.777 ms/op
# Warmup Iteration   2: 542.147 ms/op
Iteration   1: 379.007 ms/op
Iteration   2: 354.731 ms/op
Iteration   3: 359.791 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  362.653 ±(99.9%) 32.464 ms/op [Average]
  (min, avg, max) = (351.684, 362.653, 379.007), stdev = 11.577
  CI (99.9%): [330.189, 395.117] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 54.17% complete, ETA 00:12:50
# Fork: 1 of 2
# Warmup Iteration   1: 345.076 ms/op
# Warmup Iteration   2: 78.275 ms/op
Iteration   1: 58.345 ms/op
Iteration   2: 36.386 ms/op
Iteration   3: 33.751 ms/op

# Run progress: 54.86% complete, ETA 00:12:37
# Fork: 2 of 2
# Warmup Iteration   1: 515.940 ms/op
# Warmup Iteration   2: 85.858 ms/op
Iteration   1: 61.007 ms/op
Iteration   2: 52.670 ms/op
Iteration   3: 34.559 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  46.120 ±(99.9%) 35.368 ms/op [Average]
  (min, avg, max) = (33.751, 46.120, 61.007), stdev = 12.612
  CI (99.9%): [10.752, 81.487] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 55.56% complete, ETA 00:12:25
# Fork: 1 of 2
# Warmup Iteration   1: 2323.707 ms/op
# Warmup Iteration   2: 310.486 ms/op
Iteration   1: 202.147 ms/op
Iteration   2: 159.084 ms/op
Iteration   3: 160.598 ms/op

# Run progress: 56.25% complete, ETA 00:12:13
# Fork: 2 of 2
# Warmup Iteration   1: 2062.681 ms/op
# Warmup Iteration   2: 340.745 ms/op
Iteration   1: 240.638 ms/op
Iteration   2: 176.503 ms/op
Iteration   3: 152.844 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  181.969 ±(99.9%) 94.745 ms/op [Average]
  (min, avg, max) = (152.844, 181.969, 240.638), stdev = 33.787
  CI (99.9%): [87.225, 276.714] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 56.94% complete, ETA 00:12:00
# Fork: 1 of 2
# Warmup Iteration   1: 344.924 ms/op
# Warmup Iteration   2: 60.983 ms/op
Iteration   1: 59.881 ms/op
Iteration   2: 51.102 ms/op
Iteration   3: 40.843 ms/op

# Run progress: 57.64% complete, ETA 00:11:48
# Fork: 2 of 2
# Warmup Iteration   1: 348.452 ms/op
# Warmup Iteration   2: 65.647 ms/op
Iteration   1: 47.832 ms/op
Iteration   2: 36.030 ms/op
Iteration   3: 33.359 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  44.841 ±(99.9%) 28.037 ms/op [Average]
  (min, avg, max) = (33.359, 44.841, 59.881), stdev = 9.998
  CI (99.9%): [16.804, 72.878] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 58.33% complete, ETA 00:11:36
# Fork: 1 of 2
# Warmup Iteration   1: 733.600 ms/op
# Warmup Iteration   2: 138.042 ms/op
Iteration   1: 104.267 ms/op
Iteration   2: 95.200 ms/op
Iteration   3: 98.215 ms/op

# Run progress: 59.03% complete, ETA 00:11:23
# Fork: 2 of 2
# Warmup Iteration   1: 1004.690 ms/op
# Warmup Iteration   2: 145.879 ms/op
Iteration   1: 97.763 ms/op
Iteration   2: 106.750 ms/op
Iteration   3: 102.824 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  100.837 ±(99.9%) 12.464 ms/op [Average]
  (min, avg, max) = (95.200, 100.837, 106.750), stdev = 4.445
  CI (99.9%): [88.373, 113.300] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 59.72% complete, ETA 00:11:11
# Fork: 1 of 2
# Warmup Iteration   1: 1153.326 ms/op
# Warmup Iteration   2: 296.239 ms/op
Iteration   1: 222.970 ms/op
Iteration   2: 207.486 ms/op
Iteration   3: 200.794 ms/op

# Run progress: 60.42% complete, ETA 00:10:59
# Fork: 2 of 2
# Warmup Iteration   1: 1185.757 ms/op
# Warmup Iteration   2: 316.952 ms/op
Iteration   1: 228.974 ms/op
Iteration   2: 200.133 ms/op
Iteration   3: 201.206 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  210.261 ±(99.9%) 35.328 ms/op [Average]
  (min, avg, max) = (200.133, 210.261, 228.974), stdev = 12.598
  CI (99.9%): [174.932, 245.589] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 61.11% complete, ETA 00:10:47
# Fork: 1 of 2
# Warmup Iteration   1: 1213.295 ms/op
# Warmup Iteration   2: 290.218 ms/op
Iteration   1: 219.685 ms/op
Iteration   2: 204.088 ms/op
Iteration   3: 202.388 ms/op

# Run progress: 61.81% complete, ETA 00:10:35
# Fork: 2 of 2
# Warmup Iteration   1: 1172.267 ms/op
# Warmup Iteration   2: 266.680 ms/op
Iteration   1: 226.009 ms/op
Iteration   2: 205.337 ms/op
Iteration   3: 198.942 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  209.408 ±(99.9%) 30.329 ms/op [Average]
  (min, avg, max) = (198.942, 209.408, 226.009), stdev = 10.816
  CI (99.9%): [179.079, 239.737] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 62.50% complete, ETA 00:10:23
# Fork: 1 of 2
# Warmup Iteration   1: 1152.083 ms/op
# Warmup Iteration   2: 252.150 ms/op
Iteration   1: 183.809 ms/op
Iteration   2: 167.511 ms/op
Iteration   3: 165.207 ms/op

# Run progress: 63.19% complete, ETA 00:10:11
# Fork: 2 of 2
# Warmup Iteration   1: 1198.437 ms/op
# Warmup Iteration   2: 261.428 ms/op
Iteration   1: 174.329 ms/op
Iteration   2: 166.189 ms/op
Iteration   3: 163.008 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  170.009 ±(99.9%) 21.794 ms/op [Average]
  (min, avg, max) = (163.008, 170.009, 183.809), stdev = 7.772
  CI (99.9%): [148.215, 191.803] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 63.89% complete, ETA 00:10:00
# Fork: 1 of 2
# Warmup Iteration   1: 2268.048 ms/op
# Warmup Iteration   2: 421.088 ms/op
Iteration   1: 300.718 ms/op
Iteration   2: 280.031 ms/op
Iteration   3: 271.991 ms/op

# Run progress: 64.58% complete, ETA 00:09:48
# Fork: 2 of 2
# Warmup Iteration   1: 2224.754 ms/op
# Warmup Iteration   2: 549.382 ms/op
Iteration   1: 317.522 ms/op
Iteration   2: 267.034 ms/op
Iteration   3: 264.742 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  283.673 ±(99.9%) 59.104 ms/op [Average]
  (min, avg, max) = (264.742, 283.673, 317.522), stdev = 21.077
  CI (99.9%): [224.568, 342.777] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 65.28% complete, ETA 00:09:36
# Fork: 1 of 2
# Warmup Iteration   1: 1219.029 ms/op
# Warmup Iteration   2: 296.392 ms/op
Iteration   1: 216.172 ms/op
Iteration   2: 203.010 ms/op
Iteration   3: 200.241 ms/op

# Run progress: 65.97% complete, ETA 00:09:24
# Fork: 2 of 2
# Warmup Iteration   1: 1251.654 ms/op
# Warmup Iteration   2: 290.058 ms/op
Iteration   1: 230.901 ms/op
Iteration   2: 202.005 ms/op
Iteration   3: 199.266 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  208.599 ±(99.9%) 35.168 ms/op [Average]
  (min, avg, max) = (199.266, 208.599, 230.901), stdev = 12.541
  CI (99.9%): [173.431, 243.767] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 66.67% complete, ETA 00:09:13
# Fork: 1 of 2
# Warmup Iteration   1: 2035.917 ms/op
# Warmup Iteration   2: 268.095 ms/op
Iteration   1: 177.739 ms/op
Iteration   2: 161.204 ms/op
Iteration   3: 154.968 ms/op

# Run progress: 67.36% complete, ETA 00:09:01
# Fork: 2 of 2
# Warmup Iteration   1: 1194.320 ms/op
# Warmup Iteration   2: 263.242 ms/op
Iteration   1: 173.316 ms/op
Iteration   2: 156.578 ms/op
Iteration   3: 151.736 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  162.590 ±(99.9%) 29.638 ms/op [Average]
  (min, avg, max) = (151.736, 162.590, 177.739), stdev = 10.569
  CI (99.9%): [132.953, 192.228] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 68.06% complete, ETA 00:08:49
# Fork: 1 of 2
# Warmup Iteration   1: 29.479 ms/op
# Warmup Iteration   2: 14.974 ms/op
Iteration   1: 10.230 ms/op
Iteration   2: 9.961 ms/op
Iteration   3: 9.754 ms/op

# Run progress: 68.75% complete, ETA 00:08:38
# Fork: 2 of 2
# Warmup Iteration   1: 33.265 ms/op
# Warmup Iteration   2: 17.492 ms/op
Iteration   1: 10.509 ms/op
Iteration   2: 9.992 ms/op
Iteration   3: 9.602 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  10.008 ±(99.9%) 0.915 ms/op [Average]
  (min, avg, max) = (9.602, 10.008, 10.509), stdev = 0.326
  CI (99.9%): [9.093, 10.923] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 69.44% complete, ETA 00:08:27
# Fork: 1 of 2
# Warmup Iteration   1: 32.853 ms/op
# Warmup Iteration   2: 24.079 ms/op
Iteration   1: 23.562 ms/op
Iteration   2: 23.548 ms/op
Iteration   3: 23.309 ms/op

# Run progress: 70.14% complete, ETA 00:08:16
# Fork: 2 of 2
# Warmup Iteration   1: 59.718 ms/op
# Warmup Iteration   2: 37.537 ms/op
Iteration   1: 24.230 ms/op
Iteration   2: 23.928 ms/op
Iteration   3: 24.008 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  23.764 ±(99.9%) 0.970 ms/op [Average]
  (min, avg, max) = (23.309, 23.764, 24.230), stdev = 0.346
  CI (99.9%): [22.795, 24.734] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 70.83% complete, ETA 00:08:05
# Fork: 1 of 2
# Warmup Iteration   1: 11.747 ms/op
# Warmup Iteration   2: 9.649 ms/op
Iteration   1: 6.600 ms/op
Iteration   2: 5.314 ms/op
Iteration   3: 5.085 ms/op

# Run progress: 71.53% complete, ETA 00:07:54
# Fork: 2 of 2
# Warmup Iteration   1: 14.838 ms/op
# Warmup Iteration   2: 9.438 ms/op
Iteration   1: 6.283 ms/op
Iteration   2: 5.168 ms/op
Iteration   3: 5.121 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  5.595 ±(99.9%) 1.872 ms/op [Average]
  (min, avg, max) = (5.085, 5.595, 6.600), stdev = 0.668
  CI (99.9%): [3.723, 7.467] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 72.22% complete, ETA 00:07:43
# Fork: 1 of 2
# Warmup Iteration   1: 47.022 ms/op
# Warmup Iteration   2: 28.462 ms/op
Iteration   1: 26.139 ms/op
Iteration   2: 23.535 ms/op
Iteration   3: 21.051 ms/op

# Run progress: 72.92% complete, ETA 00:07:31
# Fork: 2 of 2
# Warmup Iteration   1: 57.015 ms/op
# Warmup Iteration   2: 37.265 ms/op
Iteration   1: 22.493 ms/op
Iteration   2: 20.919 ms/op
Iteration   3: 20.813 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  22.492 ±(99.9%) 5.849 ms/op [Average]
  (min, avg, max) = (20.813, 22.492, 26.139), stdev = 2.086
  CI (99.9%): [16.643, 28.341] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 73.61% complete, ETA 00:07:20
# Fork: 1 of 2
# Warmup Iteration   1: 116.174 ms/op
# Warmup Iteration   2: 63.873 ms/op
Iteration   1: 43.345 ms/op
Iteration   2: 42.390 ms/op
Iteration   3: 41.853 ms/op

# Run progress: 74.31% complete, ETA 00:07:09
# Fork: 2 of 2
# Warmup Iteration   1: 78.238 ms/op
# Warmup Iteration   2: 54.889 ms/op
Iteration   1: 53.159 ms/op
Iteration   2: 47.499 ms/op
Iteration   3: 42.948 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  45.199 ±(99.9%) 12.303 ms/op [Average]
  (min, avg, max) = (41.853, 45.199, 53.159), stdev = 4.387
  CI (99.9%): [32.896, 57.502] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 75.00% complete, ETA 00:06:58
# Fork: 1 of 2
# Warmup Iteration   1: 0.086 ms/op
# Warmup Iteration   2: 0.060 ms/op
Iteration   1: 0.059 ms/op
Iteration   2: 0.059 ms/op
Iteration   3: 0.059 ms/op

# Run progress: 75.69% complete, ETA 00:06:47
# Fork: 2 of 2
# Warmup Iteration   1: 0.088 ms/op
# Warmup Iteration   2: 0.059 ms/op
Iteration   1: 0.060 ms/op
Iteration   2: 0.059 ms/op
Iteration   3: 0.060 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.059 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.059, 0.059, 0.060), stdev = 0.001
  CI (99.9%): [0.058, 0.060] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 76.39% complete, ETA 00:06:35
# Fork: 1 of 2
# Warmup Iteration   1: 0.383 ms/op
# Warmup Iteration   2: 0.183 ms/op
Iteration   1: 0.173 ms/op
Iteration   2: 0.173 ms/op
Iteration   3: 0.175 ms/op

# Run progress: 77.08% complete, ETA 00:06:24
# Fork: 2 of 2
# Warmup Iteration   1: 0.346 ms/op
# Warmup Iteration   2: 0.184 ms/op
Iteration   1: 0.176 ms/op
Iteration   2: 0.174 ms/op
Iteration   3: 0.174 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.174 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.173, 0.174, 0.176), stdev = 0.001
  CI (99.9%): [0.171, 0.177] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 77.78% complete, ETA 00:06:12
# Fork: 1 of 2
# Warmup Iteration   1: 0.618 ms/op
# Warmup Iteration   2: 0.296 ms/op
Iteration   1: 0.271 ms/op
Iteration   2: 0.271 ms/op
Iteration   3: 0.268 ms/op

# Run progress: 78.47% complete, ETA 00:06:01
# Fork: 2 of 2
# Warmup Iteration   1: 0.483 ms/op
# Warmup Iteration   2: 0.286 ms/op
Iteration   1: 0.270 ms/op
Iteration   2: 0.272 ms/op
Iteration   3: 0.269 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.270 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.268, 0.270, 0.272), stdev = 0.002
  CI (99.9%): [0.266, 0.274] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 79.17% complete, ETA 00:05:50
# Fork: 1 of 2
# Warmup Iteration   1: 13.776 ms/op
# Warmup Iteration   2: 7.704 ms/op
Iteration   1: 5.252 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     381.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994477831.000 #

Iteration   2: 5.112 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     392.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998355935.000 #

Iteration   3: 5.100 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     393.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999112107.000 #


# Run progress: 79.86% complete, ETA 00:05:38
# Fork: 2 of 2
# Warmup Iteration   1: 14.788 ms/op
# Warmup Iteration   2: 6.899 ms/op
Iteration   1: 5.931 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     338.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996538846.000 #

Iteration   2: 6.404 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     313.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996036211.000 #

Iteration   3: 5.310 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     377.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996550616.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  5.518 ±(99.9%) 1.488 ms/op [Average]
  (min, avg, max) = (5.100, 5.518, 6.404), stdev = 0.531
  CI (99.9%): [4.030, 7.006] (assumes normal distribution)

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
  2194.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (313.000, 365.667, 393.000), stdev = 32.690
  CI (99.9%): [2194.000, 2194.000] (assumes normal distribution)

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
  11981071546.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1994477831.000, 1996845257.667, 1999112107.000), stdev = 1664975.631
  CI (99.9%): [11981071546.000, 11981071546.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 80.56% complete, ETA 00:05:26
# Fork: 1 of 2
# Warmup Iteration   1: 36.465 ms/op
# Warmup Iteration   2: 32.981 ms/op
Iteration   1: 22.432 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     90.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2011945227.000 #

Iteration   2: 20.852 ms/op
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
                 wallNanos:                1995268816.000 #

Iteration   3: 20.503 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     98.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2003663250.000 #


# Run progress: 81.25% complete, ETA 00:05:15
# Fork: 2 of 2
# Warmup Iteration   1: 37.702 ms/op
# Warmup Iteration   2: 36.022 ms/op
Iteration   1: 22.154 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     91.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2008825162.000 #

Iteration   2: 20.714 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     97.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2002909485.000 #

Iteration   3: 20.583 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     98.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2011337131.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  21.206 ±(99.9%) 2.396 ms/op [Average]
  (min, avg, max) = (20.503, 21.206, 22.432), stdev = 0.855
  CI (99.9%): [18.810, 23.603] (assumes normal distribution)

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
  570.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (90.000, 95.000, 98.000), stdev = 3.578
  CI (99.9%): [570.000, 570.000] (assumes normal distribution)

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
  12033949071.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1995268816.000, 2005658178.500, 2011945227.000), stdev = 6344780.117
  CI (99.9%): [12033949071.000, 12033949071.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 81.94% complete, ETA 00:05:04
# Fork: 1 of 2
# Warmup Iteration   1: 90.172 ms/op
# Warmup Iteration   2: 48.326 ms/op
Iteration   1: 42.726 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2003333693.000 #

Iteration   2: 41.937 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     48.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2009374520.000 #

Iteration   3: 41.690 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     48.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997631592.000 #


# Run progress: 82.64% complete, ETA 00:04:53
# Fork: 2 of 2
# Warmup Iteration   1: 85.161 ms/op
# Warmup Iteration   2: 60.922 ms/op
Iteration   1: 42.724 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2003253352.000 #

Iteration   2: 41.801 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     48.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2002922206.000 #

Iteration   3: 41.678 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     48.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997339315.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  42.093 ±(99.9%) 1.398 ms/op [Average]
  (min, avg, max) = (41.678, 42.093, 42.726), stdev = 0.499
  CI (99.9%): [40.695, 43.491] (assumes normal distribution)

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
  286.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (47.000, 47.667, 48.000), stdev = 0.516
  CI (99.9%): [286.000, 286.000] (assumes normal distribution)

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
  12013854678.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1997339315.000, 2002309113.000, 2009374520.000), stdev = 4445566.453
  CI (99.9%): [12013854678.000, 12013854678.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 83.33% complete, ETA 00:04:41
# Fork: 1 of 2
# Warmup Iteration   1: 0.097 ms/op
# Warmup Iteration   2: 0.062 ms/op
Iteration   1: 0.063 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     32002.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1927973803.000 #

Iteration   2: 0.062 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     32449.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1928811535.000 #

Iteration   3: 0.062 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     32160.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1930482134.000 #


# Run progress: 84.03% complete, ETA 00:04:30
# Fork: 2 of 2
# Warmup Iteration   1: 0.088 ms/op
# Warmup Iteration   2: 0.063 ms/op
Iteration   1: 0.061 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     32686.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1929600521.000 #

Iteration   2: 0.062 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     32340.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1931339901.000 #

Iteration   3: 0.061 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     32562.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1932699296.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.062 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.061, 0.062, 0.063), stdev = 0.001
  CI (99.9%): [0.060, 0.063] (assumes normal distribution)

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
  194199.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (32002.000, 32366.500, 32686.000), stdev = 254.288
  CI (99.9%): [194199.000, 194199.000] (assumes normal distribution)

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
  11580907190.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1927973803.000, 1930151198.333, 1932699296.000), stdev = 1723619.910
  CI (99.9%): [11580907190.000, 11580907190.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 84.72% complete, ETA 00:04:18
# Fork: 1 of 2
# Warmup Iteration   1: 0.355 ms/op
# Warmup Iteration   2: 0.181 ms/op
Iteration   1: 0.170 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11776.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1872997481.000 #

Iteration   2: 0.170 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11780.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1876097971.000 #

Iteration   3: 0.169 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11822.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1873805380.000 #


# Run progress: 85.42% complete, ETA 00:04:06
# Fork: 2 of 2
# Warmup Iteration   1: 0.357 ms/op
# Warmup Iteration   2: 0.187 ms/op
Iteration   1: 0.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11445.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1883859324.000 #

Iteration   2: 0.173 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11534.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1885132830.000 #

Iteration   3: 0.174 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11475.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1885938134.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.172 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.169, 0.172, 0.175), stdev = 0.002
  CI (99.9%): [0.165, 0.179] (assumes normal distribution)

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
  69832.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (11445.000, 11638.667, 11822.000), stdev = 171.869
  CI (99.9%): [69832.000, 69832.000] (assumes normal distribution)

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
  11277831120.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1872997481.000, 1879638520.000, 1885938134.000), stdev = 5972473.086
  CI (99.9%): [11277831120.000, 11277831120.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 86.11% complete, ETA 00:03:55
# Fork: 1 of 2
# Warmup Iteration   1: 0.785 ms/op
# Warmup Iteration   2: 0.295 ms/op
Iteration   1: 0.275 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7270.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1892395348.000 #

Iteration   2: 0.272 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7357.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1894600824.000 #

Iteration   3: 0.294 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6813.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1901153674.000 #


# Run progress: 86.81% complete, ETA 00:03:43
# Fork: 2 of 2
# Warmup Iteration   1: 0.815 ms/op
# Warmup Iteration   2: 0.293 ms/op
Iteration   1: 0.293 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6831.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1900703197.000 #

Iteration   2: 0.282 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7087.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1900753884.000 #

Iteration   3: 0.275 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7280.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1900513035.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.282 ±(99.9%) 0.027 ms/op [Average]
  (min, avg, max) = (0.272, 0.282, 0.294), stdev = 0.010
  CI (99.9%): [0.255, 0.308] (assumes normal distribution)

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
  42638.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (6813.000, 7106.333, 7357.000), stdev = 237.490
  CI (99.9%): [42638.000, 42638.000] (assumes normal distribution)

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
  11390119962.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1892395348.000, 1898353327.000, 1901153674.000), stdev = 3830656.273
  CI (99.9%): [11390119962.000, 11390119962.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 87.50% complete, ETA 00:03:32
# Fork: 1 of 2
# Warmup Iteration   1: 11269.087 ms/op
# Warmup Iteration   2: 6983.556 ms/op
Iteration   1: 6666.978 ms/op
Iteration   2: 6756.286 ms/op
Iteration   3: 6752.253 ms/op

# Run progress: 88.19% complete, ETA 00:03:24
# Fork: 2 of 2
# Warmup Iteration   1: 10790.855 ms/op
# Warmup Iteration   2: 7034.123 ms/op
Iteration   1: 6622.854 ms/op
Iteration   2: 6744.084 ms/op
Iteration   3: 6587.792 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  6688.374 ±(99.9%) 204.777 ms/op [Average]
  (min, avg, max) = (6587.792, 6688.374, 6756.286), stdev = 73.025
  CI (99.9%): [6483.598, 6893.151] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 88.89% complete, ETA 00:03:15
# Fork: 1 of 2
# Warmup Iteration   1: 1034.161 ms/op
# Warmup Iteration   2: 929.525 ms/op
Iteration   1: 779.681 ms/op
Iteration   2: 790.442 ms/op
Iteration   3: 792.847 ms/op

# Run progress: 89.58% complete, ETA 00:03:07
# Fork: 2 of 2
# Warmup Iteration   1: 1036.110 ms/op
# Warmup Iteration   2: 955.096 ms/op
Iteration   1: 780.415 ms/op
Iteration   2: 775.046 ms/op
Iteration   3: 780.400 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  783.138 ±(99.9%) 19.426 ms/op [Average]
  (min, avg, max) = (775.046, 783.138, 792.847), stdev = 6.927
  CI (99.9%): [763.713, 802.564] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 90.28% complete, ETA 00:02:59
# Fork: 1 of 2
# Warmup Iteration   1: 4456.063 ms/op
# Warmup Iteration   2: 2420.901 ms/op
Iteration   1: 2015.495 ms/op
Iteration   2: 2066.775 ms/op
Iteration   3: 1822.004 ms/op

# Run progress: 90.97% complete, ETA 00:02:46
# Fork: 2 of 2
# Warmup Iteration   1: 4508.873 ms/op
# Warmup Iteration   2: 2254.900 ms/op
Iteration   1: 2133.659 ms/op
Iteration   2: 2017.027 ms/op
Iteration   3: 1847.648 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1983.768 ±(99.9%) 346.102 ms/op [Average]
  (min, avg, max) = (1822.004, 1983.768, 2133.659), stdev = 123.423
  CI (99.9%): [1637.666, 2329.870] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 91.67% complete, ETA 00:02:34
# Fork: 1 of 2
# Warmup Iteration   1: Dec 19, 2026 7:00:47 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 19, 2026 7:00:47 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
6.119 ms/op
# Warmup Iteration   2: 3.701 ms/op
Iteration   1: 3.652 ms/op
Iteration   2: 3.628 ms/op
Iteration   3: 3.607 ms/op

# Run progress: 92.36% complete, ETA 00:02:21
# Fork: 2 of 2
# Warmup Iteration   1: Dec 19, 2026 7:00:58 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 19, 2026 7:00:58 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
5.412 ms/op
# Warmup Iteration   2: 3.739 ms/op
Iteration   1: 3.723 ms/op
Iteration   2: 3.626 ms/op
Iteration   3: 3.596 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  3.639 ±(99.9%) 0.128 ms/op [Average]
  (min, avg, max) = (3.596, 3.639, 3.723), stdev = 0.046
  CI (99.9%): [3.511, 3.767] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 93.06% complete, ETA 00:02:08
# Fork: 1 of 2
# Warmup Iteration   1: 26.121 ms/op
# Warmup Iteration   2: 20.123 ms/op
Iteration   1: 19.812 ms/op
Iteration   2: 19.759 ms/op
Iteration   3: 19.789 ms/op

# Run progress: 93.75% complete, ETA 00:01:55
# Fork: 2 of 2
# Warmup Iteration   1: 23.644 ms/op
# Warmup Iteration   2: 18.266 ms/op
Iteration   1: 19.963 ms/op
Iteration   2: 19.902 ms/op
Iteration   3: 19.838 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  19.844 ±(99.9%) 0.213 ms/op [Average]
  (min, avg, max) = (19.759, 19.844, 19.963), stdev = 0.076
  CI (99.9%): [19.631, 20.056] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 94.44% complete, ETA 00:01:42
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻³ ms/op
# Warmup Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   1: ≈ 10⁻⁴ ms/op
Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   3: ≈ 10⁻⁴ ms/op

# Run progress: 95.14% complete, ETA 00:01:29
# Fork: 2 of 2
# Warmup Iteration   1: ≈ 10⁻³ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op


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

# Run progress: 95.83% complete, ETA 00:01:16
# Fork: 1 of 2
# Warmup Iteration   1: 102.102 ms/op
# Warmup Iteration   2: 70.475 ms/op
Iteration   1: 69.129 ms/op
Iteration   2: 69.282 ms/op
Iteration   3: 67.587 ms/op

# Run progress: 96.53% complete, ETA 00:01:03
# Fork: 2 of 2
# Warmup Iteration   1: 96.852 ms/op
# Warmup Iteration   2: 70.916 ms/op
Iteration   1: 68.296 ms/op
Iteration   2: 67.861 ms/op
Iteration   3: 66.842 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  68.166 ±(99.9%) 2.621 ms/op [Average]
  (min, avg, max) = (66.842, 68.166, 69.282), stdev = 0.935
  CI (99.9%): [65.545, 70.787] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 97.22% complete, ETA 00:00:51
# Fork: 1 of 2
# Warmup Iteration   1: 10.172 ms/op
# Warmup Iteration   2: 7.403 ms/op
Iteration   1: 7.005 ms/op
Iteration   2: 6.940 ms/op
Iteration   3: 6.914 ms/op

# Run progress: 97.92% complete, ETA 00:00:38
# Fork: 2 of 2
# Warmup Iteration   1: 9.875 ms/op
# Warmup Iteration   2: 7.478 ms/op
Iteration   1: 7.101 ms/op
Iteration   2: 7.075 ms/op
Iteration   3: 7.048 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  7.014 ±(99.9%) 0.210 ms/op [Average]
  (min, avg, max) = (6.914, 7.014, 7.101), stdev = 0.075
  CI (99.9%): [6.804, 7.224] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 30.883 ms/op
# Warmup Iteration   2: 26.121 ms/op
Iteration   1: 26.045 ms/op
Iteration   2: 26.082 ms/op
Iteration   3: 26.017 ms/op

# Run progress: 99.31% complete, ETA 00:00:12
# Fork: 2 of 2
# Warmup Iteration   1: 30.902 ms/op
# Warmup Iteration   2: 26.031 ms/op
Iteration   1: 25.904 ms/op
Iteration   2: 26.370 ms/op
Iteration   3: 25.906 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  26.054 ±(99.9%) 0.480 ms/op [Average]
  (min, avg, max) = (25.904, 26.054, 26.370), stdev = 0.171
  CI (99.9%): [25.574, 26.534] (assumes normal distribution)


# Run complete. Total time: 00:30:35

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
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           14.373 ±   0.536  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.096 ±   0.057  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.925 ±   0.169  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            8.216 ±   0.309  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           13.534 ±   0.302  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          488.834 ±  57.004  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          875.745 ± 112.137  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          500.405 ±   8.777  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1140.672 ±  60.152  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.047 ±   0.001  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            2.936 ±   0.120  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.578 ±   0.010  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.507 ±   0.038  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           34.817 ±  18.813  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          283.400 ±  62.250  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          439.118 ±  69.968  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          442.511 ±  62.475  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          384.072 ±  48.672  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          619.778 ± 210.162  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          443.245 ±  56.147  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          351.797 ±  23.994  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          859.066 ±  96.965  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6         1096.902 ± 120.887  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6         1098.995 ±  71.961  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6         1009.686 ±  60.407  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6         1285.563 ± 354.895  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6         1105.764 ± 105.306  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          989.872 ±  99.849  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           85.123 ±  15.913  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          268.026 ±  30.775  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          275.400 ±  59.662  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          131.348 ±  26.757  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           32.731 ±  17.817  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           50.984 ±  18.371  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           35.284 ±  20.944  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          239.534 ±  49.077  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          388.695 ±  35.330  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          384.941 ±  30.935  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          362.653 ±  32.464  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           46.120 ±  35.368  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          181.969 ±  94.745  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           44.841 ±  28.037  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          100.837 ±  12.464  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          210.261 ±  35.328  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          209.408 ±  30.329  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          170.009 ±  21.794  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          283.673 ±  59.104  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          208.599 ±  35.168  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          162.590 ±  29.638  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           10.008 ±   0.915  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           23.764 ±   0.970  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            5.595 ±   1.872  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           22.492 ±   5.849  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           45.199 ±  12.303  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.059 ±   0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.174 ±   0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.270 ±   0.004  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            5.518 ±   1.488  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         2194.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11981071546.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           21.206 ±   2.396  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          570.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  12033949071.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           42.093 ±   1.398  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          286.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12013854678.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.062 ±   0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       194199.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11580907190.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.172 ±   0.007  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6        69832.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11277831120.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.282 ±   0.027  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        42638.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11390119962.000                #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         6688.374 ± 204.777  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          783.138 ±  19.426  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1983.768 ± 346.102  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            3.639 ±   0.128  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           19.844 ±   0.213  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻⁴            ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           68.166 ±   2.621  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.014 ±   0.210  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           26.054 ±   0.480  ms/op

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
# Warmup Iteration   1: 98733.139 ms/op
Iteration   1: 94901.670 ms/op
Iteration   2: 98920.521 ms/op
Iteration   3: 100429.974 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  98084.055 ±(99.9%) 52131.396 ms/op [Average]
  (min, avg, max) = (94901.670, 98084.055, 100429.974), stdev = 2857.498
  CI (99.9%): [45952.659, 150215.452] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:39:19
# Fork: 1 of 1
# Warmup Iteration   1: 188658.137 ms/op
Iteration   1: 182456.255 ms/op
Iteration   2: 182273.073 ms/op
Iteration   3: 181142.914 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  181957.414 ±(99.9%) 12976.741 ms/op [Average]
  (min, avg, max) = (181142.914, 181957.414, 182456.255), stdev = 711.299
  CI (99.9%): [168980.673, 194934.155] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:47:00
# Fork: 1 of 1
# Warmup Iteration   1: 21394.554 ms/op
Iteration   1: 15855.463 ms/op
Iteration   2: 15449.311 ms/op
Iteration   3: 15429.010 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  15577.928 ±(99.9%) 4388.828 ms/op [Average]
  (min, avg, max) = (15429.010, 15577.928, 15855.463), stdev = 240.566
  CI (99.9%): [11189.100, 19966.756] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:26:37
# Fork: 1 of 1
# Warmup Iteration   1: 22032.097 ms/op
Iteration   1: 16271.780 ms/op
Iteration   2: 16272.224 ms/op
Iteration   3: 16247.589 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  16263.864 ±(99.9%) 257.174 ms/op [Average]
  (min, avg, max) = (16247.589, 16263.864, 16272.224), stdev = 14.097
  CI (99.9%): [16006.691, 16521.038] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:15:53
# Fork: 1 of 1
# Warmup Iteration   1: 24648.903 ms/op
Iteration   1: 19862.304 ms/op
Iteration   2: 19391.297 ms/op
Iteration   3: 19329.024 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  19527.542 ±(99.9%) 5319.500 ms/op [Average]
  (min, avg, max) = (19329.024, 19527.542, 19862.304), stdev = 291.580
  CI (99.9%): [14208.042, 24847.041] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:09:01
# Fork: 1 of 1
# Warmup Iteration   1: 34014.027 ms/op
Iteration   1: 27014.439 ms/op
Iteration   2: 26715.658 ms/op
Iteration   3: 26565.763 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  26765.287 ±(99.9%) 4167.200 ms/op [Average]
  (min, avg, max) = (26565.763, 26765.287, 27014.439), stdev = 228.418
  CI (99.9%): [22598.087, 30932.487] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:04:04
# Fork: 1 of 1
# Warmup Iteration   1: 38492.487 ms/op
Iteration   1: 36309.373 ms/op
Iteration   2: 36227.598 ms/op
Iteration   3: 36017.097 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  36184.690 ±(99.9%) 2750.944 ms/op [Average]
  (min, avg, max) = (36017.097, 36184.690, 36309.373), stdev = 150.789
  CI (99.9%): [33433.745, 38935.634] (assumes normal distribution)


# Run complete. Total time: 00:26:56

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   98084.055 ± 52131.396  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  181957.414 ± 12976.741  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3   15577.928 ±  4388.828  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   16263.864 ±   257.174  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   19527.542 ±  5319.500  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   26765.287 ±  4167.200  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   36184.690 ±  2750.944  ms/op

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
[INFO] Total time:  21.839 s
[INFO] Finished at: 2026-12-19T07:30:25Z
[INFO] ------------------------------------------------------------------------
NeqSim JAR version: 3.32.0 (neqsim-3.32.0.jar); requested: 3.32.0
$ mvn clean package -DskipTests -Dneqsim.version=3.32.0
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
[INFO] Including com.equinor.neqsim:neqsim:jar:3.32.0 in the shaded jar.
[INFO] Including org.openjdk.jmh:jmh-core:jar:1.37 in the shaded jar.
[INFO] Including net.sf.jopt-simple:jopt-simple:jar:5.0.4 in the shaded jar.
[INFO] Including org.apache.commons:commons-math3:jar:3.6.1 in the shaded jar.
[WARNING] neqsim-3.32.0.jar, commons-math3-3.6.1.jar define 1301 overlapping classes: 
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
[INFO] Total time:  11.642 s
[INFO] Finished at: 2026-12-19T07:30:38Z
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
# Warmup Iteration   1: 21.661 ms/op
# Warmup Iteration   2: 15.499 ms/op
Iteration   1: 15.261 ms/op
Iteration   2: 14.873 ms/op
Iteration   3: 14.874 ms/op

# Run progress: 0.69% complete, ETA 00:27:58
# Fork: 2 of 2
# Warmup Iteration   1: 23.399 ms/op
# Warmup Iteration   2: 15.438 ms/op
Iteration   1: 15.026 ms/op
Iteration   2: 14.831 ms/op
Iteration   3: 14.701 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  14.928 ±(99.9%) 0.542 ms/op [Average]
  (min, avg, max) = (14.701, 14.928, 15.261), stdev = 0.193
  CI (99.9%): [14.386, 15.470] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 1.39% complete, ETA 00:27:42
# Fork: 1 of 2
# Warmup Iteration   1: 2.325 ms/op
# Warmup Iteration   2: 1.190 ms/op
Iteration   1: 1.129 ms/op
Iteration   2: 1.146 ms/op
Iteration   3: 1.118 ms/op

# Run progress: 2.08% complete, ETA 00:27:25
# Fork: 2 of 2
# Warmup Iteration   1: 2.379 ms/op
# Warmup Iteration   2: 1.145 ms/op
Iteration   1: 1.141 ms/op
Iteration   2: 1.136 ms/op
Iteration   3: 1.112 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  1.130 ±(99.9%) 0.037 ms/op [Average]
  (min, avg, max) = (1.112, 1.130, 1.146), stdev = 0.013
  CI (99.9%): [1.094, 1.167] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 2.78% complete, ETA 00:27:08
# Fork: 1 of 2
# Warmup Iteration   1: 13.024 ms/op
# Warmup Iteration   2: 8.553 ms/op
Iteration   1: 8.534 ms/op
Iteration   2: 8.078 ms/op
Iteration   3: 7.855 ms/op

# Run progress: 3.47% complete, ETA 00:26:56
# Fork: 2 of 2
# Warmup Iteration   1: 18.456 ms/op
# Warmup Iteration   2: 8.511 ms/op
Iteration   1: 8.045 ms/op
Iteration   2: 8.105 ms/op
Iteration   3: 7.999 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  8.102 ±(99.9%) 0.641 ms/op [Average]
  (min, avg, max) = (7.855, 8.102, 8.534), stdev = 0.229
  CI (99.9%): [7.461, 8.744] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 4.17% complete, ETA 00:26:43
# Fork: 1 of 2
# Warmup Iteration   1: 14.216 ms/op
# Warmup Iteration   2: 10.159 ms/op
Iteration   1: 8.453 ms/op
Iteration   2: 8.338 ms/op
Iteration   3: 8.440 ms/op

# Run progress: 4.86% complete, ETA 00:26:32
# Fork: 2 of 2
# Warmup Iteration   1: 14.141 ms/op
# Warmup Iteration   2: 9.741 ms/op
Iteration   1: 8.660 ms/op
Iteration   2: 8.463 ms/op
Iteration   3: 8.420 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  8.462 ±(99.9%) 0.299 ms/op [Average]
  (min, avg, max) = (8.338, 8.462, 8.660), stdev = 0.107
  CI (99.9%): [8.163, 8.762] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 5.56% complete, ETA 00:26:22
# Fork: 1 of 2
# Warmup Iteration   1: 32.508 ms/op
# Warmup Iteration   2: 17.531 ms/op
Iteration   1: 14.345 ms/op
Iteration   2: 14.127 ms/op
Iteration   3: 14.043 ms/op

# Run progress: 6.25% complete, ETA 00:26:12
# Fork: 2 of 2
# Warmup Iteration   1: 34.863 ms/op
# Warmup Iteration   2: 21.412 ms/op
Iteration   1: 14.676 ms/op
Iteration   2: 14.732 ms/op
Iteration   3: 14.085 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  14.335 ±(99.9%) 0.855 ms/op [Average]
  (min, avg, max) = (14.043, 14.335, 14.732), stdev = 0.305
  CI (99.9%): [13.479, 15.190] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 6.94% complete, ETA 00:26:02
# Fork: 1 of 2
# Warmup Iteration   1: 2337.747 ms/op
# Warmup Iteration   2: 551.728 ms/op
Iteration   1: 503.612 ms/op
Iteration   2: 458.315 ms/op
Iteration   3: 436.806 ms/op

# Run progress: 7.64% complete, ETA 00:25:47
# Fork: 2 of 2
# Warmup Iteration   1: 2431.394 ms/op
# Warmup Iteration   2: 604.619 ms/op
Iteration   1: 505.725 ms/op
Iteration   2: 445.626 ms/op
Iteration   3: 436.579 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  464.444 ±(99.9%) 90.173 ms/op [Average]
  (min, avg, max) = (436.579, 464.444, 505.725), stdev = 32.157
  CI (99.9%): [374.271, 554.617] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 8.33% complete, ETA 00:25:35
# Fork: 1 of 2
# Warmup Iteration   1: 3173.857 ms/op
# Warmup Iteration   2: 1147.299 ms/op
Iteration   1: 854.906 ms/op
Iteration   2: 832.964 ms/op
Iteration   3: 806.491 ms/op

# Run progress: 9.03% complete, ETA 00:25:40
# Fork: 2 of 2
# Warmup Iteration   1: 2977.115 ms/op
# Warmup Iteration   2: 966.110 ms/op
Iteration   1: 842.029 ms/op
Iteration   2: 808.527 ms/op
Iteration   3: 824.929 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  828.308 ±(99.9%) 53.148 ms/op [Average]
  (min, avg, max) = (806.491, 828.308, 854.906), stdev = 18.953
  CI (99.9%): [775.160, 881.455] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 9.72% complete, ETA 00:25:45
# Fork: 1 of 2
# Warmup Iteration   1: 2012.216 ms/op
# Warmup Iteration   2: 552.383 ms/op
Iteration   1: 512.347 ms/op
Iteration   2: 491.258 ms/op
Iteration   3: 469.657 ms/op

# Run progress: 10.42% complete, ETA 00:25:29
# Fork: 2 of 2
# Warmup Iteration   1: 1328.698 ms/op
# Warmup Iteration   2: 510.261 ms/op
Iteration   1: 485.202 ms/op
Iteration   2: 472.295 ms/op
Iteration   3: 473.847 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  484.101 ±(99.9%) 45.276 ms/op [Average]
  (min, avg, max) = (469.657, 484.101, 512.347), stdev = 16.146
  CI (99.9%): [438.825, 529.377] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 11.11% complete, ETA 00:25:20
# Fork: 1 of 2
# Warmup Iteration   1: 2974.817 ms/op
# Warmup Iteration   2: 1265.874 ms/op
Iteration   1: 1156.614 ms/op
Iteration   2: 1129.004 ms/op
Iteration   3: 1114.227 ms/op

# Run progress: 11.81% complete, ETA 00:25:13
# Fork: 2 of 2
# Warmup Iteration   1: 2920.211 ms/op
# Warmup Iteration   2: 1259.500 ms/op
Iteration   1: 1171.699 ms/op
Iteration   2: 1105.989 ms/op
Iteration   3: 1099.423 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  1129.493 ±(99.9%) 81.339 ms/op [Average]
  (min, avg, max) = (1099.423, 1129.493, 1171.699), stdev = 29.006
  CI (99.9%): [1048.153, 1210.832] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 12.50% complete, ETA 00:25:05
# Fork: 1 of 2
# Warmup Iteration   1: 0.087 ms/op
# Warmup Iteration   2: 0.050 ms/op
Iteration   1: 0.049 ms/op
Iteration   2: 0.049 ms/op
Iteration   3: 0.049 ms/op

# Run progress: 13.19% complete, ETA 00:24:43
# Fork: 2 of 2
# Warmup Iteration   1: 0.088 ms/op
# Warmup Iteration   2: 0.049 ms/op
Iteration   1: 0.048 ms/op
Iteration   2: 0.049 ms/op
Iteration   3: 0.048 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.049 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.048, 0.049, 0.049), stdev = 0.001
  CI (99.9%): [0.048, 0.050] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 13.89% complete, ETA 00:24:21
# Fork: 1 of 2
# Warmup Iteration   1: 4.418 ms/op
# Warmup Iteration   2: 2.967 ms/op
Iteration   1: 2.928 ms/op
Iteration   2: 2.892 ms/op
Iteration   3: 2.884 ms/op

# Run progress: 14.58% complete, ETA 00:24:01
# Fork: 2 of 2
# Warmup Iteration   1: 4.345 ms/op
# Warmup Iteration   2: 2.973 ms/op
Iteration   1: 2.914 ms/op
Iteration   2: 2.876 ms/op
Iteration   3: 2.888 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  2.897 ±(99.9%) 0.055 ms/op [Average]
  (min, avg, max) = (2.876, 2.897, 2.928), stdev = 0.020
  CI (99.9%): [2.842, 2.952] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 15.28% complete, ETA 00:23:41
# Fork: 1 of 2
# Warmup Iteration   1: 0.912 ms/op
# Warmup Iteration   2: 0.573 ms/op
Iteration   1: 0.572 ms/op
Iteration   2: 0.571 ms/op
Iteration   3: 0.571 ms/op

# Run progress: 15.97% complete, ETA 00:23:23
# Fork: 2 of 2
# Warmup Iteration   1: 0.920 ms/op
# Warmup Iteration   2: 0.581 ms/op
Iteration   1: 0.576 ms/op
Iteration   2: 0.575 ms/op
Iteration   3: 0.576 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.574 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.571, 0.574, 0.576), stdev = 0.003
  CI (99.9%): [0.567, 0.581] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 16.67% complete, ETA 00:23:05
# Fork: 1 of 2
# Warmup Iteration   1: 2.197 ms/op
# Warmup Iteration   2: 1.520 ms/op
Iteration   1: 1.486 ms/op
Iteration   2: 1.478 ms/op
Iteration   3: 1.482 ms/op

# Run progress: 17.36% complete, ETA 00:22:47
# Fork: 2 of 2
# Warmup Iteration   1: 2.238 ms/op
# Warmup Iteration   2: 1.546 ms/op
Iteration   1: 1.549 ms/op
Iteration   2: 1.527 ms/op
Iteration   3: 1.512 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  1.506 ±(99.9%) 0.079 ms/op [Average]
  (min, avg, max) = (1.478, 1.506, 1.549), stdev = 0.028
  CI (99.9%): [1.426, 1.585] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 18.06% complete, ETA 00:22:30
# Fork: 1 of 2
# Warmup Iteration   1: 91.874 ms/op
# Warmup Iteration   2: 17.509 ms/op
Iteration   1: 11.017 ms/op
Iteration   2: 8.706 ms/op
Iteration   3: 7.018 ms/op

# Run progress: 18.75% complete, ETA 00:22:14
# Fork: 2 of 2
# Warmup Iteration   1: 95.501 ms/op
# Warmup Iteration   2: 18.990 ms/op
Iteration   1: 11.022 ms/op
Iteration   2: 8.231 ms/op
Iteration   3: 6.318 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  8.719 ±(99.9%) 5.535 ms/op [Average]
  (min, avg, max) = (6.318, 8.719, 11.022), stdev = 1.974
  CI (99.9%): [3.184, 14.253] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 19.44% complete, ETA 00:21:58
# Fork: 1 of 2
# Warmup Iteration   1: 2060.813 ms/op
# Warmup Iteration   2: 465.246 ms/op
Iteration   1: 279.178 ms/op
Iteration   2: 253.625 ms/op
Iteration   3: 246.086 ms/op

# Run progress: 20.14% complete, ETA 00:21:46
# Fork: 2 of 2
# Warmup Iteration   1: 2129.020 ms/op
# Warmup Iteration   2: 377.546 ms/op
Iteration   1: 288.838 ms/op
Iteration   2: 265.248 ms/op
Iteration   3: 247.478 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  263.409 ±(99.9%) 49.346 ms/op [Average]
  (min, avg, max) = (246.086, 263.409, 288.838), stdev = 17.597
  CI (99.9%): [214.063, 312.755] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 20.83% complete, ETA 00:21:33
# Fork: 1 of 2
# Warmup Iteration   1: 2245.564 ms/op
# Warmup Iteration   2: 572.231 ms/op
Iteration   1: 472.786 ms/op
Iteration   2: 433.951 ms/op
Iteration   3: 427.639 ms/op

# Run progress: 21.53% complete, ETA 00:21:23
# Fork: 2 of 2
# Warmup Iteration   1: 2652.592 ms/op
# Warmup Iteration   2: 670.692 ms/op
Iteration   1: 467.077 ms/op
Iteration   2: 448.915 ms/op
Iteration   3: 429.012 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  446.563 ±(99.9%) 55.226 ms/op [Average]
  (min, avg, max) = (427.639, 446.563, 472.786), stdev = 19.694
  CI (99.9%): [391.338, 501.789] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 22.22% complete, ETA 00:21:13
# Fork: 1 of 2
# Warmup Iteration   1: 2334.481 ms/op
# Warmup Iteration   2: 616.726 ms/op
Iteration   1: 471.508 ms/op
Iteration   2: 433.770 ms/op
Iteration   3: 427.788 ms/op

# Run progress: 22.92% complete, ETA 00:21:03
# Fork: 2 of 2
# Warmup Iteration   1: 2344.026 ms/op
# Warmup Iteration   2: 684.584 ms/op
Iteration   1: 468.695 ms/op
Iteration   2: 429.706 ms/op
Iteration   3: 424.771 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  442.706 ±(99.9%) 60.118 ms/op [Average]
  (min, avg, max) = (424.771, 442.706, 471.508), stdev = 21.438
  CI (99.9%): [382.589, 502.824] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 23.61% complete, ETA 00:20:51
# Fork: 1 of 2
# Warmup Iteration   1: 2219.187 ms/op
# Warmup Iteration   2: 507.326 ms/op
Iteration   1: 385.730 ms/op
Iteration   2: 366.193 ms/op
Iteration   3: 355.052 ms/op

# Run progress: 24.31% complete, ETA 00:20:39
# Fork: 2 of 2
# Warmup Iteration   1: 2137.055 ms/op
# Warmup Iteration   2: 479.695 ms/op
Iteration   1: 372.807 ms/op
Iteration   2: 366.979 ms/op
Iteration   3: 349.457 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  366.036 ±(99.9%) 36.132 ms/op [Average]
  (min, avg, max) = (349.457, 366.036, 385.730), stdev = 12.885
  CI (99.9%): [329.904, 402.168] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 25.00% complete, ETA 00:20:28
# Fork: 1 of 2
# Warmup Iteration   1: 2844.793 ms/op
# Warmup Iteration   2: 1025.638 ms/op
Iteration   1: 640.464 ms/op
Iteration   2: 586.803 ms/op
Iteration   3: 549.909 ms/op

# Run progress: 25.69% complete, ETA 00:20:19
# Fork: 2 of 2
# Warmup Iteration   1: 2871.011 ms/op
# Warmup Iteration   2: 723.525 ms/op
Iteration   1: 716.711 ms/op
Iteration   2: 640.354 ms/op
Iteration   3: 559.968 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  615.701 ±(99.9%) 175.989 ms/op [Average]
  (min, avg, max) = (549.909, 615.701, 716.711), stdev = 62.759
  CI (99.9%): [439.713, 791.690] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 26.39% complete, ETA 00:20:10
# Fork: 1 of 2
# Warmup Iteration   1: 2373.620 ms/op
# Warmup Iteration   2: 619.637 ms/op
Iteration   1: 474.118 ms/op
Iteration   2: 438.156 ms/op
Iteration   3: 424.013 ms/op

# Run progress: 27.08% complete, ETA 00:20:00
# Fork: 2 of 2
# Warmup Iteration   1: 2260.283 ms/op
# Warmup Iteration   2: 671.370 ms/op
Iteration   1: 483.488 ms/op
Iteration   2: 440.191 ms/op
Iteration   3: 428.468 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  448.072 ±(99.9%) 69.329 ms/op [Average]
  (min, avg, max) = (424.013, 448.072, 483.488), stdev = 24.724
  CI (99.9%): [378.743, 517.402] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 27.78% complete, ETA 00:19:48
# Fork: 1 of 2
# Warmup Iteration   1: 2189.100 ms/op
# Warmup Iteration   2: 429.843 ms/op
Iteration   1: 334.372 ms/op
Iteration   2: 315.955 ms/op
Iteration   3: 309.000 ms/op

# Run progress: 28.47% complete, ETA 00:19:36
# Fork: 2 of 2
# Warmup Iteration   1: 2244.941 ms/op
# Warmup Iteration   2: 441.516 ms/op
Iteration   1: 355.719 ms/op
Iteration   2: 319.850 ms/op
Iteration   3: 327.215 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  327.018 ±(99.9%) 46.524 ms/op [Average]
  (min, avg, max) = (309.000, 327.018, 355.719), stdev = 16.591
  CI (99.9%): [280.494, 373.542] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 29.17% complete, ETA 00:19:24
# Fork: 1 of 2
# Warmup Iteration   1: 3319.976 ms/op
# Warmup Iteration   2: 1149.577 ms/op
Iteration   1: 901.585 ms/op
Iteration   2: 862.791 ms/op
Iteration   3: 841.564 ms/op

# Run progress: 29.86% complete, ETA 00:19:18
# Fork: 2 of 2
# Warmup Iteration   1: 2804.961 ms/op
# Warmup Iteration   2: 1140.313 ms/op
Iteration   1: 931.212 ms/op
Iteration   2: 873.570 ms/op
Iteration   3: 846.413 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  876.189 ±(99.9%) 96.688 ms/op [Average]
  (min, avg, max) = (841.564, 876.189, 931.212), stdev = 34.480
  CI (99.9%): [779.501, 972.878] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 30.56% complete, ETA 00:19:11
# Fork: 1 of 2
# Warmup Iteration   1: 3355.062 ms/op
# Warmup Iteration   2: 1253.749 ms/op
Iteration   1: 1194.110 ms/op
Iteration   2: 1105.512 ms/op
Iteration   3: 1072.730 ms/op

# Run progress: 31.25% complete, ETA 00:19:03
# Fork: 2 of 2
# Warmup Iteration   1: 3461.988 ms/op
# Warmup Iteration   2: 1267.561 ms/op
Iteration   1: 1168.767 ms/op
Iteration   2: 1101.532 ms/op
Iteration   3: 1085.189 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1121.307 ±(99.9%) 136.559 ms/op [Average]
  (min, avg, max) = (1072.730, 1121.307, 1194.110), stdev = 48.698
  CI (99.9%): [984.748, 1257.865] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 31.94% complete, ETA 00:18:54
# Fork: 1 of 2
# Warmup Iteration   1: 3610.026 ms/op
# Warmup Iteration   2: 1207.783 ms/op
Iteration   1: 1150.997 ms/op
Iteration   2: 1095.778 ms/op
Iteration   3: 1067.277 ms/op

# Run progress: 32.64% complete, ETA 00:18:46
# Fork: 2 of 2
# Warmup Iteration   1: 3402.570 ms/op
# Warmup Iteration   2: 1234.144 ms/op
Iteration   1: 1137.140 ms/op
Iteration   2: 1093.345 ms/op
Iteration   3: 1087.662 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1105.366 ±(99.9%) 89.492 ms/op [Average]
  (min, avg, max) = (1067.277, 1105.366, 1150.997), stdev = 31.914
  CI (99.9%): [1015.875, 1194.858] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 33.33% complete, ETA 00:18:36
# Fork: 1 of 2
# Warmup Iteration   1: 3311.103 ms/op
# Warmup Iteration   2: 1099.759 ms/op
Iteration   1: 1025.670 ms/op
Iteration   2: 995.213 ms/op
Iteration   3: 985.088 ms/op

# Run progress: 34.03% complete, ETA 00:18:29
# Fork: 2 of 2
# Warmup Iteration   1: 3479.292 ms/op
# Warmup Iteration   2: 1133.009 ms/op
Iteration   1: 1052.060 ms/op
Iteration   2: 1005.639 ms/op
Iteration   3: 989.540 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1008.868 ±(99.9%) 71.864 ms/op [Average]
  (min, avg, max) = (985.088, 1008.868, 1052.060), stdev = 25.627
  CI (99.9%): [937.005, 1080.732] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 34.72% complete, ETA 00:18:20
# Fork: 1 of 2
# Warmup Iteration   1: 4039.623 ms/op
# Warmup Iteration   2: 1492.671 ms/op
Iteration   1: 1487.087 ms/op
Iteration   2: 1258.343 ms/op
Iteration   3: 1286.292 ms/op

# Run progress: 35.42% complete, ETA 00:18:15
# Fork: 2 of 2
# Warmup Iteration   1: 4021.118 ms/op
# Warmup Iteration   2: 1540.477 ms/op
Iteration   1: 1496.648 ms/op
Iteration   2: 1254.200 ms/op
Iteration   3: 1200.737 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1330.551 ±(99.9%) 358.992 ms/op [Average]
  (min, avg, max) = (1200.737, 1330.551, 1496.648), stdev = 128.020
  CI (99.9%): [971.559, 1689.544] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 36.11% complete, ETA 00:18:10
# Fork: 1 of 2
# Warmup Iteration   1: 3387.101 ms/op
# Warmup Iteration   2: 1253.959 ms/op
Iteration   1: 1135.285 ms/op
Iteration   2: 1099.170 ms/op
Iteration   3: 1084.393 ms/op

# Run progress: 36.81% complete, ETA 00:17:59
# Fork: 2 of 2
# Warmup Iteration   1: 3152.058 ms/op
# Warmup Iteration   2: 1245.071 ms/op
Iteration   1: 1147.101 ms/op
Iteration   2: 1090.736 ms/op
Iteration   3: 1066.890 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1103.929 ±(99.9%) 86.860 ms/op [Average]
  (min, avg, max) = (1066.890, 1103.929, 1147.101), stdev = 30.975
  CI (99.9%): [1017.069, 1190.790] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 37.50% complete, ETA 00:17:49
# Fork: 1 of 2
# Warmup Iteration   1: 3141.457 ms/op
# Warmup Iteration   2: 1175.788 ms/op
Iteration   1: 991.505 ms/op
Iteration   2: 967.382 ms/op
Iteration   3: 940.833 ms/op

# Run progress: 38.19% complete, ETA 00:17:41
# Fork: 2 of 2
# Warmup Iteration   1: 3020.566 ms/op
# Warmup Iteration   2: 1206.671 ms/op
Iteration   1: 978.660 ms/op
Iteration   2: 956.931 ms/op
Iteration   3: 933.725 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  961.506 ±(99.9%) 62.058 ms/op [Average]
  (min, avg, max) = (933.725, 961.506, 991.505), stdev = 22.131
  CI (99.9%): [899.448, 1023.564] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 38.89% complete, ETA 00:17:33
# Fork: 1 of 2
# Warmup Iteration   1: 1039.551 ms/op
# Warmup Iteration   2: 137.811 ms/op
Iteration   1: 99.300 ms/op
Iteration   2: 90.385 ms/op
Iteration   3: 74.793 ms/op

# Run progress: 39.58% complete, ETA 00:17:19
# Fork: 2 of 2
# Warmup Iteration   1: 1057.083 ms/op
# Warmup Iteration   2: 156.922 ms/op
Iteration   1: 102.534 ms/op
Iteration   2: 80.852 ms/op
Iteration   3: 74.376 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  87.040 ±(99.9%) 34.350 ms/op [Average]
  (min, avg, max) = (74.376, 87.040, 102.534), stdev = 12.249
  CI (99.9%): [52.690, 121.389] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 40.28% complete, ETA 00:17:05
# Fork: 1 of 2
# Warmup Iteration   1: 2216.980 ms/op
# Warmup Iteration   2: 526.303 ms/op
Iteration   1: 302.317 ms/op
Iteration   2: 271.730 ms/op
Iteration   3: 261.571 ms/op

# Run progress: 40.97% complete, ETA 00:16:52
# Fork: 2 of 2
# Warmup Iteration   1: 2240.338 ms/op
# Warmup Iteration   2: 443.158 ms/op
Iteration   1: 290.329 ms/op
Iteration   2: 275.745 ms/op
Iteration   3: 267.434 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  278.188 ±(99.9%) 42.879 ms/op [Average]
  (min, avg, max) = (261.571, 278.188, 302.317), stdev = 15.291
  CI (99.9%): [235.309, 321.066] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 41.67% complete, ETA 00:16:39
# Fork: 1 of 2
# Warmup Iteration   1: 2230.676 ms/op
# Warmup Iteration   2: 445.163 ms/op
Iteration   1: 293.444 ms/op
Iteration   2: 268.401 ms/op
Iteration   3: 259.398 ms/op

# Run progress: 42.36% complete, ETA 00:16:26
# Fork: 2 of 2
# Warmup Iteration   1: 2169.549 ms/op
# Warmup Iteration   2: 399.815 ms/op
Iteration   1: 292.057 ms/op
Iteration   2: 264.448 ms/op
Iteration   3: 259.973 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  272.953 ±(99.9%) 43.984 ms/op [Average]
  (min, avg, max) = (259.398, 272.953, 293.444), stdev = 15.685
  CI (99.9%): [228.969, 316.937] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 43.06% complete, ETA 00:16:13
# Fork: 1 of 2
# Warmup Iteration   1: 1016.951 ms/op
# Warmup Iteration   2: 184.811 ms/op
Iteration   1: 137.419 ms/op
Iteration   2: 125.714 ms/op
Iteration   3: 125.856 ms/op

# Run progress: 43.75% complete, ETA 00:15:59
# Fork: 2 of 2
# Warmup Iteration   1: 1127.166 ms/op
# Warmup Iteration   2: 217.220 ms/op
Iteration   1: 140.947 ms/op
Iteration   2: 130.824 ms/op
Iteration   3: 128.301 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  131.510 ±(99.9%) 17.749 ms/op [Average]
  (min, avg, max) = (125.714, 131.510, 140.947), stdev = 6.329
  CI (99.9%): [113.762, 149.259] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 44.44% complete, ETA 00:15:46
# Fork: 1 of 2
# Warmup Iteration   1: 342.789 ms/op
# Warmup Iteration   2: 46.366 ms/op
Iteration   1: 30.514 ms/op
Iteration   2: 25.081 ms/op
Iteration   3: 22.795 ms/op

# Run progress: 45.14% complete, ETA 00:15:33
# Fork: 2 of 2
# Warmup Iteration   1: 344.572 ms/op
# Warmup Iteration   2: 50.582 ms/op
Iteration   1: 46.073 ms/op
Iteration   2: 28.378 ms/op
Iteration   3: 26.498 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  29.890 ±(99.9%) 23.447 ms/op [Average]
  (min, avg, max) = (22.795, 29.890, 46.073), stdev = 8.361
  CI (99.9%): [6.443, 53.336] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 45.83% complete, ETA 00:15:19
# Fork: 1 of 2
# Warmup Iteration   1: 696.087 ms/op
# Warmup Iteration   2: 86.066 ms/op
Iteration   1: 71.628 ms/op
Iteration   2: 55.510 ms/op
Iteration   3: 51.669 ms/op

# Run progress: 46.53% complete, ETA 00:15:06
# Fork: 2 of 2
# Warmup Iteration   1: 699.421 ms/op
# Warmup Iteration   2: 71.889 ms/op
Iteration   1: 52.614 ms/op
Iteration   2: 46.093 ms/op
Iteration   3: 41.843 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  53.226 ±(99.9%) 28.792 ms/op [Average]
  (min, avg, max) = (41.843, 53.226, 71.628), stdev = 10.267
  CI (99.9%): [24.434, 82.018] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 47.22% complete, ETA 00:14:53
# Fork: 1 of 2
# Warmup Iteration   1: 346.371 ms/op
# Warmup Iteration   2: 44.876 ms/op
Iteration   1: 37.701 ms/op
Iteration   2: 35.567 ms/op
Iteration   3: 33.224 ms/op

# Run progress: 47.92% complete, ETA 00:14:40
# Fork: 2 of 2
# Warmup Iteration   1: 345.822 ms/op
# Warmup Iteration   2: 52.997 ms/op
Iteration   1: 40.225 ms/op
Iteration   2: 35.272 ms/op
Iteration   3: 33.192 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  35.863 ±(99.9%) 7.622 ms/op [Average]
  (min, avg, max) = (33.192, 35.863, 40.225), stdev = 2.718
  CI (99.9%): [28.241, 43.485] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 48.61% complete, ETA 00:14:27
# Fork: 1 of 2
# Warmup Iteration   1: 2185.720 ms/op
# Warmup Iteration   2: 336.781 ms/op
Iteration   1: 255.207 ms/op
Iteration   2: 234.022 ms/op
Iteration   3: 227.500 ms/op

# Run progress: 49.31% complete, ETA 00:14:14
# Fork: 2 of 2
# Warmup Iteration   1: 2345.471 ms/op
# Warmup Iteration   2: 501.006 ms/op
Iteration   1: 314.575 ms/op
Iteration   2: 241.119 ms/op
Iteration   3: 236.322 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  251.457 ±(99.9%) 90.534 ms/op [Average]
  (min, avg, max) = (227.500, 251.457, 314.575), stdev = 32.285
  CI (99.9%): [160.923, 341.992] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 50.00% complete, ETA 00:14:02
# Fork: 1 of 2
# Warmup Iteration   1: 2544.321 ms/op
# Warmup Iteration   2: 526.227 ms/op
Iteration   1: 405.645 ms/op
Iteration   2: 388.543 ms/op
Iteration   3: 384.880 ms/op

# Run progress: 50.69% complete, ETA 00:13:50
# Fork: 2 of 2
# Warmup Iteration   1: 2328.300 ms/op
# Warmup Iteration   2: 515.827 ms/op
Iteration   1: 406.670 ms/op
Iteration   2: 382.653 ms/op
Iteration   3: 377.826 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  391.036 ±(99.9%) 34.269 ms/op [Average]
  (min, avg, max) = (377.826, 391.036, 406.670), stdev = 12.221
  CI (99.9%): [356.767, 425.305] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 51.39% complete, ETA 00:13:38
# Fork: 1 of 2
# Warmup Iteration   1: 2284.546 ms/op
# Warmup Iteration   2: 596.731 ms/op
Iteration   1: 403.262 ms/op
Iteration   2: 382.032 ms/op
Iteration   3: 379.962 ms/op

# Run progress: 52.08% complete, ETA 00:13:26
# Fork: 2 of 2
# Warmup Iteration   1: 2274.851 ms/op
# Warmup Iteration   2: 616.137 ms/op
Iteration   1: 415.672 ms/op
Iteration   2: 388.144 ms/op
Iteration   3: 383.326 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  392.066 ±(99.9%) 40.082 ms/op [Average]
  (min, avg, max) = (379.962, 392.066, 415.672), stdev = 14.294
  CI (99.9%): [351.984, 432.148] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 52.78% complete, ETA 00:13:14
# Fork: 1 of 2
# Warmup Iteration   1: 2380.876 ms/op
# Warmup Iteration   2: 603.138 ms/op
Iteration   1: 384.993 ms/op
Iteration   2: 386.558 ms/op
Iteration   3: 358.107 ms/op

# Run progress: 53.47% complete, ETA 00:13:03
# Fork: 2 of 2
# Warmup Iteration   1: 2424.086 ms/op
# Warmup Iteration   2: 591.989 ms/op
Iteration   1: 379.232 ms/op
Iteration   2: 352.063 ms/op
Iteration   3: 351.377 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  368.722 ±(99.9%) 46.660 ms/op [Average]
  (min, avg, max) = (351.377, 368.722, 386.558), stdev = 16.640
  CI (99.9%): [322.061, 415.382] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 54.17% complete, ETA 00:12:51
# Fork: 1 of 2
# Warmup Iteration   1: 401.053 ms/op
# Warmup Iteration   2: 73.352 ms/op
Iteration   1: 39.574 ms/op
Iteration   2: 33.292 ms/op
Iteration   3: 31.636 ms/op

# Run progress: 54.86% complete, ETA 00:12:38
# Fork: 2 of 2
# Warmup Iteration   1: 418.784 ms/op
# Warmup Iteration   2: 72.674 ms/op
Iteration   1: 54.377 ms/op
Iteration   2: 47.647 ms/op
Iteration   3: 36.726 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  40.542 ±(99.9%) 24.743 ms/op [Average]
  (min, avg, max) = (31.636, 40.542, 54.377), stdev = 8.824
  CI (99.9%): [15.799, 65.285] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 55.56% complete, ETA 00:12:26
# Fork: 1 of 2
# Warmup Iteration   1: 2021.361 ms/op
# Warmup Iteration   2: 354.080 ms/op
Iteration   1: 252.240 ms/op
Iteration   2: 167.302 ms/op
Iteration   3: 156.557 ms/op

# Run progress: 56.25% complete, ETA 00:12:13
# Fork: 2 of 2
# Warmup Iteration   1: 2007.339 ms/op
# Warmup Iteration   2: 340.258 ms/op
Iteration   1: 208.259 ms/op
Iteration   2: 175.000 ms/op
Iteration   3: 163.354 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  187.119 ±(99.9%) 102.849 ms/op [Average]
  (min, avg, max) = (156.557, 187.119, 252.240), stdev = 36.677
  CI (99.9%): [84.270, 289.967] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 56.94% complete, ETA 00:12:01
# Fork: 1 of 2
# Warmup Iteration   1: 404.277 ms/op
# Warmup Iteration   2: 69.730 ms/op
Iteration   1: 43.211 ms/op
Iteration   2: 34.521 ms/op
Iteration   3: 31.331 ms/op

# Run progress: 57.64% complete, ETA 00:11:48
# Fork: 2 of 2
# Warmup Iteration   1: 416.233 ms/op
# Warmup Iteration   2: 69.153 ms/op
Iteration   1: 42.259 ms/op
Iteration   2: 42.112 ms/op
Iteration   3: 41.412 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  39.141 ±(99.9%) 13.886 ms/op [Average]
  (min, avg, max) = (31.331, 39.141, 43.211), stdev = 4.952
  CI (99.9%): [25.255, 53.027] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 58.33% complete, ETA 00:11:36
# Fork: 1 of 2
# Warmup Iteration   1: 723.958 ms/op
# Warmup Iteration   2: 126.298 ms/op
Iteration   1: 103.769 ms/op
Iteration   2: 96.177 ms/op
Iteration   3: 87.098 ms/op

# Run progress: 59.03% complete, ETA 00:11:23
# Fork: 2 of 2
# Warmup Iteration   1: 1043.310 ms/op
# Warmup Iteration   2: 159.741 ms/op
Iteration   1: 114.739 ms/op
Iteration   2: 100.680 ms/op
Iteration   3: 95.986 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  99.741 ±(99.9%) 25.966 ms/op [Average]
  (min, avg, max) = (87.098, 99.741, 114.739), stdev = 9.260
  CI (99.9%): [73.776, 125.707] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 59.72% complete, ETA 00:11:11
# Fork: 1 of 2
# Warmup Iteration   1: 2065.764 ms/op
# Warmup Iteration   2: 402.965 ms/op
Iteration   1: 237.611 ms/op
Iteration   2: 210.007 ms/op
Iteration   3: 201.671 ms/op

# Run progress: 60.42% complete, ETA 00:10:59
# Fork: 2 of 2
# Warmup Iteration   1: 2013.564 ms/op
# Warmup Iteration   2: 305.150 ms/op
Iteration   1: 236.103 ms/op
Iteration   2: 212.296 ms/op
Iteration   3: 208.986 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  217.779 ±(99.9%) 42.645 ms/op [Average]
  (min, avg, max) = (201.671, 217.779, 237.611), stdev = 15.208
  CI (99.9%): [175.135, 260.424] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 61.11% complete, ETA 00:10:47
# Fork: 1 of 2
# Warmup Iteration   1: 2064.292 ms/op
# Warmup Iteration   2: 358.805 ms/op
Iteration   1: 235.728 ms/op
Iteration   2: 202.998 ms/op
Iteration   3: 204.568 ms/op

# Run progress: 61.81% complete, ETA 00:10:35
# Fork: 2 of 2
# Warmup Iteration   1: 2095.147 ms/op
# Warmup Iteration   2: 336.430 ms/op
Iteration   1: 237.590 ms/op
Iteration   2: 213.540 ms/op
Iteration   3: 205.480 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  216.651 ±(99.9%) 44.678 ms/op [Average]
  (min, avg, max) = (202.998, 216.651, 237.590), stdev = 15.933
  CI (99.9%): [171.972, 261.329] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 62.50% complete, ETA 00:10:23
# Fork: 1 of 2
# Warmup Iteration   1: 1196.168 ms/op
# Warmup Iteration   2: 241.716 ms/op
Iteration   1: 177.067 ms/op
Iteration   2: 163.670 ms/op
Iteration   3: 165.108 ms/op

# Run progress: 63.19% complete, ETA 00:10:11
# Fork: 2 of 2
# Warmup Iteration   1: 1176.179 ms/op
# Warmup Iteration   2: 263.035 ms/op
Iteration   1: 178.125 ms/op
Iteration   2: 162.538 ms/op
Iteration   3: 160.737 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  167.874 ±(99.9%) 21.515 ms/op [Average]
  (min, avg, max) = (160.737, 167.874, 178.125), stdev = 7.672
  CI (99.9%): [146.359, 189.389] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 63.89% complete, ETA 00:09:59
# Fork: 1 of 2
# Warmup Iteration   1: 2205.487 ms/op
# Warmup Iteration   2: 403.458 ms/op
Iteration   1: 348.981 ms/op
Iteration   2: 340.559 ms/op
Iteration   3: 337.120 ms/op

# Run progress: 64.58% complete, ETA 00:09:48
# Fork: 2 of 2
# Warmup Iteration   1: 2484.510 ms/op
# Warmup Iteration   2: 460.558 ms/op
Iteration   1: 302.957 ms/op
Iteration   2: 262.661 ms/op
Iteration   3: 253.523 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  307.634 ±(99.9%) 116.538 ms/op [Average]
  (min, avg, max) = (253.523, 307.634, 348.981), stdev = 41.559
  CI (99.9%): [191.096, 424.171] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 65.28% complete, ETA 00:09:36
# Fork: 1 of 2
# Warmup Iteration   1: 1157.217 ms/op
# Warmup Iteration   2: 267.302 ms/op
Iteration   1: 218.037 ms/op
Iteration   2: 200.776 ms/op
Iteration   3: 195.684 ms/op

# Run progress: 65.97% complete, ETA 00:09:24
# Fork: 2 of 2
# Warmup Iteration   1: 1214.454 ms/op
# Warmup Iteration   2: 296.724 ms/op
Iteration   1: 218.603 ms/op
Iteration   2: 199.308 ms/op
Iteration   3: 196.202 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  204.768 ±(99.9%) 29.917 ms/op [Average]
  (min, avg, max) = (195.684, 204.768, 218.603), stdev = 10.669
  CI (99.9%): [174.851, 234.686] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 66.67% complete, ETA 00:09:13
# Fork: 1 of 2
# Warmup Iteration   1: 1142.992 ms/op
# Warmup Iteration   2: 228.910 ms/op
Iteration   1: 168.602 ms/op
Iteration   2: 151.909 ms/op
Iteration   3: 149.236 ms/op

# Run progress: 67.36% complete, ETA 00:09:01
# Fork: 2 of 2
# Warmup Iteration   1: 1107.888 ms/op
# Warmup Iteration   2: 213.460 ms/op
Iteration   1: 169.324 ms/op
Iteration   2: 148.322 ms/op
Iteration   3: 145.440 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  155.472 ±(99.9%) 29.877 ms/op [Average]
  (min, avg, max) = (145.440, 155.472, 169.324), stdev = 10.655
  CI (99.9%): [125.595, 185.350] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 68.06% complete, ETA 00:08:49
# Fork: 1 of 2
# Warmup Iteration   1: 26.150 ms/op
# Warmup Iteration   2: 17.012 ms/op
Iteration   1: 10.880 ms/op
Iteration   2: 9.986 ms/op
Iteration   3: 9.875 ms/op

# Run progress: 68.75% complete, ETA 00:08:38
# Fork: 2 of 2
# Warmup Iteration   1: 30.147 ms/op
# Warmup Iteration   2: 13.836 ms/op
Iteration   1: 10.461 ms/op
Iteration   2: 10.019 ms/op
Iteration   3: 9.755 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  10.163 ±(99.9%) 1.192 ms/op [Average]
  (min, avg, max) = (9.755, 10.163, 10.880), stdev = 0.425
  CI (99.9%): [8.971, 11.355] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 69.44% complete, ETA 00:08:27
# Fork: 1 of 2
# Warmup Iteration   1: 41.033 ms/op
# Warmup Iteration   2: 25.868 ms/op
Iteration   1: 23.767 ms/op
Iteration   2: 23.853 ms/op
Iteration   3: 23.742 ms/op

# Run progress: 70.14% complete, ETA 00:08:15
# Fork: 2 of 2
# Warmup Iteration   1: 38.681 ms/op
# Warmup Iteration   2: 24.312 ms/op
Iteration   1: 23.381 ms/op
Iteration   2: 23.444 ms/op
Iteration   3: 23.433 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  23.603 ±(99.9%) 0.578 ms/op [Average]
  (min, avg, max) = (23.381, 23.603, 23.853), stdev = 0.206
  CI (99.9%): [23.026, 24.181] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 70.83% complete, ETA 00:08:04
# Fork: 1 of 2
# Warmup Iteration   1: 12.407 ms/op
# Warmup Iteration   2: 7.823 ms/op
Iteration   1: 5.359 ms/op
Iteration   2: 5.230 ms/op
Iteration   3: 5.174 ms/op

# Run progress: 71.53% complete, ETA 00:07:53
# Fork: 2 of 2
# Warmup Iteration   1: 14.363 ms/op
# Warmup Iteration   2: 10.022 ms/op
Iteration   1: 6.735 ms/op
Iteration   2: 5.278 ms/op
Iteration   3: 5.215 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  5.499 ±(99.9%) 1.707 ms/op [Average]
  (min, avg, max) = (5.174, 5.499, 6.735), stdev = 0.609
  CI (99.9%): [3.791, 7.206] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 72.22% complete, ETA 00:07:41
# Fork: 1 of 2
# Warmup Iteration   1: 43.550 ms/op
# Warmup Iteration   2: 33.942 ms/op
Iteration   1: 23.450 ms/op
Iteration   2: 21.466 ms/op
Iteration   3: 21.359 ms/op

# Run progress: 72.92% complete, ETA 00:07:30
# Fork: 2 of 2
# Warmup Iteration   1: 39.285 ms/op
# Warmup Iteration   2: 29.710 ms/op
Iteration   1: 24.883 ms/op
Iteration   2: 21.268 ms/op
Iteration   3: 21.137 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  22.261 ±(99.9%) 4.341 ms/op [Average]
  (min, avg, max) = (21.137, 22.261, 24.883), stdev = 1.548
  CI (99.9%): [17.920, 26.602] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 73.61% complete, ETA 00:07:19
# Fork: 1 of 2
# Warmup Iteration   1: 72.890 ms/op
# Warmup Iteration   2: 52.478 ms/op
Iteration   1: 60.133 ms/op
Iteration   2: 44.251 ms/op
Iteration   3: 42.145 ms/op

# Run progress: 74.31% complete, ETA 00:07:07
# Fork: 2 of 2
# Warmup Iteration   1: 72.500 ms/op
# Warmup Iteration   2: 69.451 ms/op
Iteration   1: 49.004 ms/op
Iteration   2: 42.893 ms/op
Iteration   3: 43.324 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  46.958 ±(99.9%) 19.346 ms/op [Average]
  (min, avg, max) = (42.145, 46.958, 60.133), stdev = 6.899
  CI (99.9%): [27.612, 66.304] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 75.00% complete, ETA 00:06:56
# Fork: 1 of 2
# Warmup Iteration   1: 0.092 ms/op
# Warmup Iteration   2: 0.064 ms/op
Iteration   1: 0.061 ms/op
Iteration   2: 0.059 ms/op
Iteration   3: 0.058 ms/op

# Run progress: 75.69% complete, ETA 00:06:45
# Fork: 2 of 2
# Warmup Iteration   1: 0.085 ms/op
# Warmup Iteration   2: 0.060 ms/op
Iteration   1: 0.059 ms/op
Iteration   2: 0.060 ms/op
Iteration   3: 0.059 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.059 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.058, 0.059, 0.061), stdev = 0.001
  CI (99.9%): [0.057, 0.062] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 76.39% complete, ETA 00:06:33
# Fork: 1 of 2
# Warmup Iteration   1: 0.433 ms/op
# Warmup Iteration   2: 0.191 ms/op
Iteration   1: 0.174 ms/op
Iteration   2: 0.172 ms/op
Iteration   3: 0.172 ms/op

# Run progress: 77.08% complete, ETA 00:06:21
# Fork: 2 of 2
# Warmup Iteration   1: 0.440 ms/op
# Warmup Iteration   2: 0.182 ms/op
Iteration   1: 0.174 ms/op
Iteration   2: 0.173 ms/op
Iteration   3: 0.172 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.173 ±(99.9%) 0.002 ms/op [Average]
  (min, avg, max) = (0.172, 0.173, 0.174), stdev = 0.001
  CI (99.9%): [0.171, 0.175] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 77.78% complete, ETA 00:06:10
# Fork: 1 of 2
# Warmup Iteration   1: 0.569 ms/op
# Warmup Iteration   2: 0.308 ms/op
Iteration   1: 0.286 ms/op
Iteration   2: 0.277 ms/op
Iteration   3: 0.275 ms/op

# Run progress: 78.47% complete, ETA 00:05:59
# Fork: 2 of 2
# Warmup Iteration   1: 0.889 ms/op
# Warmup Iteration   2: 0.340 ms/op
Iteration   1: 0.302 ms/op
Iteration   2: 0.319 ms/op
Iteration   3: 0.329 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.298 ±(99.9%) 0.063 ms/op [Average]
  (min, avg, max) = (0.275, 0.298, 0.329), stdev = 0.022
  CI (99.9%): [0.235, 0.361] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 79.17% complete, ETA 00:05:47
# Fork: 1 of 2
# Warmup Iteration   1: 10.778 ms/op
# Warmup Iteration   2: 7.137 ms/op
Iteration   1: 6.459 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     310.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1992967152.000 #

Iteration   2: 5.622 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     357.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998082852.000 #

Iteration   3: 5.468 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     366.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994221889.000 #


# Run progress: 79.86% complete, ETA 00:05:36
# Fork: 2 of 2
# Warmup Iteration   1: 14.684 ms/op
# Warmup Iteration   2: 10.067 ms/op
Iteration   1: 5.703 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     351.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1992820845.000 #

Iteration   2: 5.299 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     378.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997137385.000 #

Iteration   3: 5.222 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     383.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995442184.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  5.629 ±(99.9%) 1.251 ms/op [Average]
  (min, avg, max) = (5.222, 5.629, 6.459), stdev = 0.446
  CI (99.9%): [4.378, 6.880] (assumes normal distribution)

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
  2145.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (310.000, 357.500, 383.000), stdev = 26.235
  CI (99.9%): [2145.000, 2145.000] (assumes normal distribution)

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
  11970672307.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1992820845.000, 1995112051.167, 1998082852.000), stdev = 2176199.864
  CI (99.9%): [11970672307.000, 11970672307.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 80.56% complete, ETA 00:05:24
# Fork: 1 of 2
# Warmup Iteration   1: 61.525 ms/op
# Warmup Iteration   2: 49.496 ms/op
Iteration   1: 23.046 ms/op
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
                 wallNanos:                1998104405.000 #

Iteration   2: 21.335 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     94.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2000421318.000 #

Iteration   3: 21.015 ms/op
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
                 wallNanos:                2012616229.000 #


# Run progress: 81.25% complete, ETA 00:05:13
# Fork: 2 of 2
# Warmup Iteration   1: 32.866 ms/op
# Warmup Iteration   2: 29.101 ms/op
Iteration   1: 23.512 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     86.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2016185948.000 #

Iteration   2: 21.302 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     94.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998037697.000 #

Iteration   3: 21.193 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     95.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2009250849.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  21.900 ±(99.9%) 3.039 ms/op [Average]
  (min, avg, max) = (21.015, 21.900, 23.512), stdev = 1.084
  CI (99.9%): [18.861, 24.939] (assumes normal distribution)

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
  552.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (86.000, 92.000, 96.000), stdev = 4.336
  CI (99.9%): [552.000, 552.000] (assumes normal distribution)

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
  12034616446.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1998037697.000, 2005769407.667, 2016185948.000), stdev = 7932684.129
  CI (99.9%): [12034616446.000, 12034616446.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 81.94% complete, ETA 00:05:01
# Fork: 1 of 2
# Warmup Iteration   1: 112.518 ms/op
# Warmup Iteration   2: 65.913 ms/op
Iteration   1: 44.348 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     46.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2035600039.000 #

Iteration   2: 42.053 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     48.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2015254530.000 #

Iteration   3: 41.399 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     49.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2026280123.000 #


# Run progress: 82.64% complete, ETA 00:04:50
# Fork: 2 of 2
# Warmup Iteration   1: 89.929 ms/op
# Warmup Iteration   2: 66.905 ms/op
Iteration   1: 43.168 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2025155614.000 #

Iteration   2: 41.441 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     49.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2027805934.000 #

Iteration   3: 43.644 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     46.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2005152564.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  42.675 ±(99.9%) 3.439 ms/op [Average]
  (min, avg, max) = (41.399, 42.675, 44.348), stdev = 1.226
  CI (99.9%): [39.236, 46.114] (assumes normal distribution)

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
  285.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (46.000, 47.500, 49.000), stdev = 1.378
  CI (99.9%): [285.000, 285.000] (assumes normal distribution)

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
  12135248804.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (2005152564.000, 2022541467.333, 2035600039.000), stdev = 10719380.832
  CI (99.9%): [12135248804.000, 12135248804.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 83.33% complete, ETA 00:04:39
# Fork: 1 of 2
# Warmup Iteration   1: 0.085 ms/op
# Warmup Iteration   2: 0.061 ms/op
Iteration   1: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33892.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1931036171.000 #

Iteration   2: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33849.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1932487768.000 #

Iteration   3: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33658.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1933801429.000 #


# Run progress: 84.03% complete, ETA 00:04:27
# Fork: 2 of 2
# Warmup Iteration   1: 0.083 ms/op
# Warmup Iteration   2: 0.059 ms/op
Iteration   1: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     34127.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1929619839.000 #

Iteration   2: 0.060 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33583.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1931993103.000 #

Iteration   3: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33658.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1933758421.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.059 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.059, 0.059, 0.060), stdev = 0.001
  CI (99.9%): [0.058, 0.060] (assumes normal distribution)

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
  202767.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (33583.000, 33794.500, 34127.000), stdev = 202.499
  CI (99.9%): [202767.000, 202767.000] (assumes normal distribution)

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
  11592696731.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1929619839.000, 1932116121.833, 1933801429.000), stdev = 1617923.551
  CI (99.9%): [11592696731.000, 11592696731.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 84.72% complete, ETA 00:04:16
# Fork: 1 of 2
# Warmup Iteration   1: 0.405 ms/op
# Warmup Iteration   2: 0.177 ms/op
Iteration   1: 0.173 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11543.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1887831986.000 #

Iteration   2: 0.170 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11756.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1886145016.000 #

Iteration   3: 0.171 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11687.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1887566264.000 #


# Run progress: 85.42% complete, ETA 00:04:04
# Fork: 2 of 2
# Warmup Iteration   1: 0.419 ms/op
# Warmup Iteration   2: 0.184 ms/op
Iteration   1: 0.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11398.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1890062616.000 #

Iteration   2: 0.176 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11340.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1888960262.000 #

Iteration   3: 0.174 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11510.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1887581736.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.173 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.170, 0.173, 0.176), stdev = 0.002
  CI (99.9%): [0.167, 0.180] (assumes normal distribution)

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
  69234.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (11340.000, 11539.000, 11756.000), stdev = 160.830
  CI (99.9%): [69234.000, 69234.000] (assumes normal distribution)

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
  11328147880.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1886145016.000, 1888024646.667, 1890062616.000), stdev = 1342021.547
  CI (99.9%): [11328147880.000, 11328147880.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 86.11% complete, ETA 00:03:53
# Fork: 1 of 2
# Warmup Iteration   1: 0.769 ms/op
# Warmup Iteration   2: 0.297 ms/op
Iteration   1: 0.286 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6990.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1898131679.000 #

Iteration   2: 0.273 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7321.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1899536848.000 #

Iteration   3: 0.276 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     7240.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1899111405.000 #


# Run progress: 86.81% complete, ETA 00:03:41
# Fork: 2 of 2
# Warmup Iteration   1: 0.912 ms/op
# Warmup Iteration   2: 0.344 ms/op
Iteration   1: 0.288 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6951.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1898664073.000 #

Iteration   2: 0.294 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6812.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1905121926.000 #

Iteration   3: 0.329 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6075.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1913709528.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.291 ±(99.9%) 0.057 ms/op [Average]
  (min, avg, max) = (0.273, 0.291, 0.329), stdev = 0.020
  CI (99.9%): [0.235, 0.348] (assumes normal distribution)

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
  41389.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (6075.000, 6898.167, 7321.000), stdev = 445.397
  CI (99.9%): [41389.000, 41389.000] (assumes normal distribution)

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
  11414275459.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1898131679.000, 1902379243.167, 1913709528.000), stdev = 6107371.461
  CI (99.9%): [11414275459.000, 11414275459.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 87.50% complete, ETA 00:03:30
# Fork: 1 of 2
# Warmup Iteration   1: 10693.386 ms/op
# Warmup Iteration   2: 7101.563 ms/op
Iteration   1: 6933.806 ms/op
Iteration   2: 6882.790 ms/op
Iteration   3: 6844.249 ms/op

# Run progress: 88.19% complete, ETA 00:03:22
# Fork: 2 of 2
# Warmup Iteration   1: 11639.553 ms/op
# Warmup Iteration   2: 7156.993 ms/op
Iteration   1: 6878.653 ms/op
Iteration   2: 6959.852 ms/op
Iteration   3: 6848.455 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  6891.301 ±(99.9%) 130.254 ms/op [Average]
  (min, avg, max) = (6844.249, 6891.301, 6959.852), stdev = 46.450
  CI (99.9%): [6761.047, 7021.555] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 88.89% complete, ETA 00:03:13
# Fork: 1 of 2
# Warmup Iteration   1: 1066.532 ms/op
# Warmup Iteration   2: 921.856 ms/op
Iteration   1: 781.664 ms/op
Iteration   2: 791.920 ms/op
Iteration   3: 805.443 ms/op

# Run progress: 89.58% complete, ETA 00:03:06
# Fork: 2 of 2
# Warmup Iteration   1: 1062.474 ms/op
# Warmup Iteration   2: 1004.329 ms/op
Iteration   1: 846.894 ms/op
Iteration   2: 797.285 ms/op
Iteration   3: 804.648 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  804.642 ±(99.9%) 63.077 ms/op [Average]
  (min, avg, max) = (781.664, 804.642, 846.894), stdev = 22.494
  CI (99.9%): [741.566, 867.719] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 4489.719 ms/op
# Warmup Iteration   2: 2375.510 ms/op
Iteration   1: 1974.067 ms/op
Iteration   2: 1828.248 ms/op
Iteration   3: 1806.862 ms/op

# Run progress: 90.97% complete, ETA 00:02:45
# Fork: 2 of 2
# Warmup Iteration   1: 4585.871 ms/op
# Warmup Iteration   2: 2457.604 ms/op
Iteration   1: 2278.939 ms/op
Iteration   2: 1868.154 ms/op
Iteration   3: 1824.668 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1930.156 ±(99.9%) 508.071 ms/op [Average]
  (min, avg, max) = (1806.862, 1930.156, 2278.939), stdev = 181.183
  CI (99.9%): [1422.085, 2438.228] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 91.67% complete, ETA 00:02:33
# Fork: 1 of 2
# Warmup Iteration   1: Dec 19, 2026 8:00:15 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 19, 2026 8:00:15 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
7.124 ms/op
# Warmup Iteration   2: 3.724 ms/op
Iteration   1: 3.670 ms/op
Iteration   2: 3.651 ms/op
Iteration   3: 3.656 ms/op

# Run progress: 92.36% complete, ETA 00:02:20
# Fork: 2 of 2
# Warmup Iteration   1: Dec 19, 2026 8:00:26 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 19, 2026 8:00:26 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
7.002 ms/op
# Warmup Iteration   2: 3.719 ms/op
Iteration   1: 3.708 ms/op
Iteration   2: 3.693 ms/op
Iteration   3: 3.681 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  3.676 ±(99.9%) 0.061 ms/op [Average]
  (min, avg, max) = (3.651, 3.676, 3.708), stdev = 0.022
  CI (99.9%): [3.615, 3.738] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 93.06% complete, ETA 00:02:07
# Fork: 1 of 2
# Warmup Iteration   1: 22.843 ms/op
# Warmup Iteration   2: 20.601 ms/op
Iteration   1: 20.247 ms/op
Iteration   2: 20.195 ms/op
Iteration   3: 20.162 ms/op

# Run progress: 93.75% complete, ETA 00:01:54
# Fork: 2 of 2
# Warmup Iteration   1: 23.945 ms/op
# Warmup Iteration   2: 18.603 ms/op
Iteration   1: 20.034 ms/op
Iteration   2: 20.218 ms/op
Iteration   3: 19.964 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  20.137 ±(99.9%) 0.315 ms/op [Average]
  (min, avg, max) = (19.964, 20.137, 20.247), stdev = 0.112
  CI (99.9%): [19.822, 20.452] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 95.14% complete, ETA 00:01:29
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

# Run progress: 95.83% complete, ETA 00:01:16
# Fork: 1 of 2
# Warmup Iteration   1: 105.437 ms/op
# Warmup Iteration   2: 75.712 ms/op
Iteration   1: 70.652 ms/op
Iteration   2: 69.311 ms/op
Iteration   3: 68.878 ms/op

# Run progress: 96.53% complete, ETA 00:01:03
# Fork: 2 of 2
# Warmup Iteration   1: 102.459 ms/op
# Warmup Iteration   2: 72.830 ms/op
Iteration   1: 70.458 ms/op
Iteration   2: 69.661 ms/op
Iteration   3: 68.681 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  69.607 ±(99.9%) 2.276 ms/op [Average]
  (min, avg, max) = (68.681, 69.607, 70.652), stdev = 0.812
  CI (99.9%): [67.330, 71.883] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 10.185 ms/op
# Warmup Iteration   2: 7.494 ms/op
Iteration   1: 7.244 ms/op
Iteration   2: 6.983 ms/op
Iteration   3: 6.971 ms/op

# Run progress: 97.92% complete, ETA 00:00:38
# Fork: 2 of 2
# Warmup Iteration   1: 11.866 ms/op
# Warmup Iteration   2: 8.111 ms/op
Iteration   1: 7.538 ms/op
Iteration   2: 7.119 ms/op
Iteration   3: 7.061 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  7.153 ±(99.9%) 0.599 ms/op [Average]
  (min, avg, max) = (6.971, 7.153, 7.538), stdev = 0.214
  CI (99.9%): [6.553, 7.752] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 31.887 ms/op
# Warmup Iteration   2: 27.233 ms/op
Iteration   1: 27.034 ms/op
Iteration   2: 27.006 ms/op
Iteration   3: 26.931 ms/op

# Run progress: 99.31% complete, ETA 00:00:12
# Fork: 2 of 2
# Warmup Iteration   1: 32.829 ms/op
# Warmup Iteration   2: 27.301 ms/op
Iteration   1: 26.955 ms/op
Iteration   2: 26.896 ms/op
Iteration   3: 26.740 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  26.927 ±(99.9%) 0.293 ms/op [Average]
  (min, avg, max) = (26.740, 26.927, 27.034), stdev = 0.104
  CI (99.9%): [26.634, 27.220] (assumes normal distribution)


# Run complete. Total time: 00:30:24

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
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           14.928 ±   0.542  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.130 ±   0.037  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            8.102 ±   0.641  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            8.462 ±   0.299  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           14.335 ±   0.855  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          464.444 ±  90.173  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          828.308 ±  53.148  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          484.101 ±  45.276  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1129.493 ±  81.339  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.049 ±   0.001  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            2.897 ±   0.055  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.574 ±   0.007  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.506 ±   0.079  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            8.719 ±   5.535  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          263.409 ±  49.346  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          446.563 ±  55.226  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          442.706 ±  60.118  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          366.036 ±  36.132  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          615.701 ± 175.989  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          448.072 ±  69.329  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          327.018 ±  46.524  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          876.189 ±  96.688  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6         1121.307 ± 136.559  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6         1105.366 ±  89.492  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6         1008.868 ±  71.864  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6         1330.551 ± 358.992  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6         1103.929 ±  86.860  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          961.506 ±  62.058  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           87.040 ±  34.350  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          278.188 ±  42.879  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          272.953 ±  43.984  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          131.510 ±  17.749  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           29.890 ±  23.447  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           53.226 ±  28.792  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           35.863 ±   7.622  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          251.457 ±  90.534  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          391.036 ±  34.269  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          392.066 ±  40.082  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          368.722 ±  46.660  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           40.542 ±  24.743  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          187.119 ± 102.849  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           39.141 ±  13.886  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           99.741 ±  25.966  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          217.779 ±  42.645  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          216.651 ±  44.678  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          167.874 ±  21.515  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          307.634 ± 116.538  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          204.768 ±  29.917  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          155.472 ±  29.877  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           10.163 ±   1.192  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           23.603 ±   0.578  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            5.499 ±   1.707  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           22.261 ±   4.341  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           46.958 ±  19.346  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.059 ±   0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.173 ±   0.002  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.298 ±   0.063  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            5.629 ±   1.251  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         2145.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11970672307.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           21.900 ±   3.039  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          552.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  12034616446.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           42.675 ±   3.439  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          285.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12135248804.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.059 ±   0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       202767.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11592696731.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.173 ±   0.007  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6        69234.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11328147880.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.291 ±   0.057  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        41389.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11414275459.000                #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         6891.301 ± 130.254  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          804.642 ±  63.077  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1930.156 ± 508.071  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            3.676 ±   0.061  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           20.137 ±   0.315  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻⁴            ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           69.607 ±   2.276  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            7.153 ±   0.599  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           26.927 ±   0.293  ms/op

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
# Warmup Iteration   1: 106574.570 ms/op
Iteration   1: 102337.937 ms/op
Iteration   2: 97297.697 ms/op
Iteration   3: 96460.815 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  98698.817 ±(99.9%) 58000.962 ms/op [Average]
  (min, avg, max) = (96460.815, 98698.817, 102337.937), stdev = 3179.228
  CI (99.9%): [40697.855, 156699.778] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:40:18
# Fork: 1 of 1
# Warmup Iteration   1: 162860.474 ms/op
Iteration   1: 157177.785 ms/op
Iteration   2: 158640.765 ms/op
Iteration   3: 158885.881 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  158234.810 ±(99.9%) 16849.510 ms/op [Average]
  (min, avg, max) = (157177.785, 158234.810, 158885.881), stdev = 923.579
  CI (99.9%): [141385.300, 175084.320] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:43:22
# Fork: 1 of 1
# Warmup Iteration   1: 20071.559 ms/op
Iteration   1: 14881.471 ms/op
Iteration   2: 14315.319 ms/op
Iteration   3: 14252.275 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  14483.022 ±(99.9%) 6321.527 ms/op [Average]
  (min, avg, max) = (14252.275, 14483.022, 14881.471), stdev = 346.504
  CI (99.9%): [8161.495, 20804.549] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:24:34
# Fork: 1 of 1
# Warmup Iteration   1: 22198.785 ms/op
Iteration   1: 14940.221 ms/op
Iteration   2: 14763.755 ms/op
Iteration   3: 14762.232 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  14822.069 ±(99.9%) 1866.794 ms/op [Average]
  (min, avg, max) = (14762.232, 14822.069, 14940.221), stdev = 102.325
  CI (99.9%): [12955.275, 16688.863] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:14:40
# Fork: 1 of 1
# Warmup Iteration   1: 25124.357 ms/op
Iteration   1: 19488.261 ms/op
Iteration   2: 19277.916 ms/op
Iteration   3: 19311.056 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  19359.078 ±(99.9%) 2063.299 ms/op [Average]
  (min, avg, max) = (19277.916, 19359.078, 19488.261), stdev = 113.096
  CI (99.9%): [17295.779, 21422.376] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:08:23
# Fork: 1 of 1
# Warmup Iteration   1: 35812.593 ms/op
Iteration   1: 27177.792 ms/op
Iteration   2: 26504.378 ms/op
Iteration   3: 26482.298 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  26721.489 ±(99.9%) 7212.183 ms/op [Average]
  (min, avg, max) = (26482.298, 26721.489, 27177.792), stdev = 395.324
  CI (99.9%): [19509.306, 33933.673] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:03:49
# Fork: 1 of 1
# Warmup Iteration   1: 38238.296 ms/op
Iteration   1: 35872.383 ms/op
Iteration   2: 36044.083 ms/op
Iteration   3: 36037.246 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  35984.571 ±(99.9%) 1773.605 ms/op [Average]
  (min, avg, max) = (35872.383, 35984.571, 36044.083), stdev = 97.217
  CI (99.9%): [34210.966, 37758.175] (assumes normal distribution)


# Run complete. Total time: 00:25:20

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   98698.817 ± 58000.962  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  158234.810 ± 16849.510  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3   14483.022 ±  6321.527  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   14822.069 ±  1866.794  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   19359.078 ±  2063.299  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   26721.489 ±  7212.183  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   35984.571 ±  1773.605  ms/op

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
tpFlashLeanGas                                                 60.0000  (38 ms)
tpFlashWellFluidSrk                                            83.6406  (123 ms)
tpFlashWellFluidPr                                             83.6541  (93 ms)
tpFlashWellFluidWithProperties                                 5445.37  (147 ms)
phAndPsFlashWellFluid                                          2459.22  (63 ms)
Dec 19, 2026 6:31:00 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 19, 2026 6:31:00 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (242 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (134 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.406  (320 ms)
ptPhaseEnvelopeWellFluid                                       638.733  (30 ms)
saturationPointsWellFluid                                      1727.21  (98 ms)
singlePhaseGasPipelineSteadyState                              121.627  (905 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (1350 ms)
levenbergMarquardtAntoine                                      1837.31  (16 ms)
levenbergMarquardtDoubleExponential                            5.57177  (6 ms)
dataReconciliation[20]                                         7.89841  (5 ms)
dataReconciliation[100]                                        37.0132  (19 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 6.229 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 39754 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 39.76 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 18.53 s -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16321.0  (302 ms)
tpPropertyGrid[small]                                          103.077  (392 ms)
separationControlTransient[small]                              158.826  (3518 ms)
processSimulationSweep[SRK, small]                             380.828  (2350 ms)
processSimulationSweep[PR, small]                              382.559  (2024 ms)
processSurrogateDataset[small]                                 1419.23  (4326 ms)
twoFluidTransient[small]                                       685.784  (440 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 15.80 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.092 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 1.476 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 6754 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=1.9984014e-14, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 6.759 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.402 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 54, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:34 min
[INFO] Finished at: 2026-12-19T06:32:30Z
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
$ mvn surefire:test -Dneqsim.version=3.32.0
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
tpFlashLeanGas                                                 60.0000  (41 ms)
tpFlashWellFluidSrk                                            83.6406  (126 ms)
tpFlashWellFluidPr                                             83.6541  (73 ms)
tpFlashWellFluidWithProperties                                 5445.37  (154 ms)
phAndPsFlashWellFluid                                          2459.22  (72 ms)
Dec 19, 2026 7:30:43 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 19, 2026 7:30:43 AM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (232 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (96 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.406  (266 ms)
ptPhaseEnvelopeWellFluid                                       638.733  (28 ms)
saturationPointsWellFluid                                      1727.21  (107 ms)
singlePhaseGasPipelineSteadyState                              121.627  (839 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (1408 ms)
levenbergMarquardtAntoine                                      1837.31  (15 ms)
levenbergMarquardtDoubleExponential                            5.57177  (10 ms)
dataReconciliation[20]                                         7.89841  (6 ms)
dataReconciliation[100]                                        37.0132  (24 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 5.236 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 38648 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 38.66 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 18.73 s -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16326.0  (319 ms)
tpPropertyGrid[small]                                          103.077  (184 ms)
separationControlTransient[small]                              158.826  (3263 ms)
processSimulationSweep[SRK, small]                             380.828  (2159 ms)
processSimulationSweep[PR, small]                              382.559  (2028 ms)
processSurrogateDataset[small]                                 1411.23  (3941 ms)
twoFluidTransient[small]                                       685.784  (474 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 14.24 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.095 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.658 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 4817 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=0.0000000, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 4.822 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.660 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 54, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:27 min
[INFO] Finished at: 2026-12-19T07:32:07Z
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

Largest changes (up to 10). Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| process.Compressor_Benchmark.compressorprocess | 34.8174 | 8.71869 | -74.96% | Separate CIs |
| longrun.MlTrainingDataBenchmark.processSurrogateDataset | 181957 | 158235 | -13.04% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 44.8412 | 39.1408 | -12.71% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 46.1196 | 40.542 | -12.09% | Overlapping CIs |
| process.IndependentTrainsBenchmark.framework (optimized=true, trainCount=8) | 0.270054 | 0.297965 | +10.34% | Overlapping CIs |
| longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep (eos=PR) | 16263.9 | 14822.1 | -8.87% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NAPHTALI_SANDHOLM) | 32.7307 | 29.8897 | -8.68% | Overlapping CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=lean_demethanizer, solver=NAPHTALI_SANDHOLM) | 283.673 | 307.634 | +8.45% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=DIRECT_SUBSTITUTION) | 283.4 | 263.409 | -7.05% | Overlapping CIs |
| process.DistillationSolverBenchmark.deethanizer (solver=AUTO) | 351.797 | 327.018 | -7.04% | Overlapping CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

```
