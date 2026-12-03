# NeqSim 3.30.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.29.0 |
| Current | 3.30.0 |
| Source commit | `bef76c7c0145af0062082ac7ed7fc67f62123e05` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/47131376542) |
| Status | incomplete |


## benchmark-revision.json

```text
{
  "number": 19,
  "label": "B19-d0bcfd4971c2",
  "fingerprint": "d0bcfd4971c2e9a18ba8fc72c6c139e1c5d516836449e0f359918b2cf797e695",
  "source_commit": "bef76c7c0145af0062082ac7ed7fc67f62123e05",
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
    "src/main/java/com/equinor/neqsim/benchmark/process/LargeProcessSteadyStateBenchmark.java": "472298182c68cc3fee95490e6683827584c425d7adfa897813bea71cb4e282e9",
    "src/main/java/com/equinor/neqsim/benchmark/process/OilGasPlatformModel.java": "0a0f4df4c9dd8a00bb43a6ead7a9d8edec2ee337e1e05c21672ed09a0eda7b78",
    "src/main/java/com/equinor/neqsim/benchmark/process/TEGprocess.java": "2e3be31a0adf16c5f7ae5c6854babfd8df641e2e9d241ef8467ff16e1de35602",
    "src/main/java/com/equinor/neqsim/benchmark/thermo/InterfacialTensionBenchmark.java": "8774baa0bf170ed6646a4f67b67cb9d9259b8b765202417a6f16bd0892b3d669",
    "src/main/java/com/equinor/neqsim/benchmark/thermo/PhaseEnvelopeBenchmark.java": "7abf7ec3acdca4a3c1599fa3ee33670b708855c207103f16dc8d3e6bb83ca78c",
    "src/main/java/com/equinor/neqsim/benchmark/util/BenchmarkFluids.java": "87ea44ebc643643e5acffedeadb95d6bba553daaed4a026d076f38646c77fdb0",
    "src/main/resources/fluids/platform_feed.e300": "32f4eb0253f888fa2c96a36fe76d26e085dda3308d5a80b11ce9899993aceb7b"
  },
  "changes": {
    "added": [
      "src/main/java/com/equinor/neqsim/benchmark/process/LargeProcessSteadyStateBenchmark.java"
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
BogoMIPS:                                5192.24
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
[INFO] Total time:  9.749 s
[INFO] Finished at: 2026-12-03T14:51:05Z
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
[INFO] Total time:  13.710 s
[INFO] Finished at: 2026-12-03T14:51:19Z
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
# Warmup Iteration   1: 15.771 ms/op
# Warmup Iteration   2: 12.202 ms/op
Iteration   1: 12.137 ms/op
Iteration   2: 11.942 ms/op
Iteration   3: 11.735 ms/op

# Run progress: 0.69% complete, ETA 00:27:32
# Fork: 2 of 2
# Warmup Iteration   1: 15.168 ms/op
# Warmup Iteration   2: 12.143 ms/op
Iteration   1: 12.202 ms/op
Iteration   2: 12.010 ms/op
Iteration   3: 11.687 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  11.952 ±(99.9%) 0.585 ms/op [Average]
  (min, avg, max) = (11.687, 11.952, 12.202), stdev = 0.208
  CI (99.9%): [11.367, 12.537] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 1.39% complete, ETA 00:27:19
# Fork: 1 of 2
# Warmup Iteration   1: 1.009 ms/op
# Warmup Iteration   2: 0.766 ms/op
Iteration   1: 0.727 ms/op
Iteration   2: 0.740 ms/op
Iteration   3: 0.731 ms/op

# Run progress: 2.08% complete, ETA 00:27:07
# Fork: 2 of 2
# Warmup Iteration   1: 1.060 ms/op
# Warmup Iteration   2: 0.738 ms/op
Iteration   1: 0.727 ms/op
Iteration   2: 0.716 ms/op
Iteration   3: 0.728 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  0.728 ±(99.9%) 0.021 ms/op [Average]
  (min, avg, max) = (0.716, 0.728, 0.740), stdev = 0.008
  CI (99.9%): [0.707, 0.750] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 7.071 ms/op
# Warmup Iteration   2: 5.136 ms/op
Iteration   1: 4.999 ms/op
Iteration   2: 4.995 ms/op
Iteration   3: 4.983 ms/op

# Run progress: 3.47% complete, ETA 00:26:40
# Fork: 2 of 2
# Warmup Iteration   1: 8.312 ms/op
# Warmup Iteration   2: 5.021 ms/op
Iteration   1: 4.949 ms/op
Iteration   2: 4.915 ms/op
Iteration   3: 5.068 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  4.985 ±(99.9%) 0.145 ms/op [Average]
  (min, avg, max) = (4.915, 4.985, 5.068), stdev = 0.052
  CI (99.9%): [4.840, 5.130] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 4.17% complete, ETA 00:26:27
# Fork: 1 of 2
# Warmup Iteration   1: 9.163 ms/op
# Warmup Iteration   2: 5.227 ms/op
Iteration   1: 5.067 ms/op
Iteration   2: 5.428 ms/op
Iteration   3: 5.009 ms/op

# Run progress: 4.86% complete, ETA 00:26:15
# Fork: 2 of 2
# Warmup Iteration   1: 7.035 ms/op
# Warmup Iteration   2: 5.365 ms/op
Iteration   1: 5.186 ms/op
Iteration   2: 5.236 ms/op
Iteration   3: 5.096 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  5.170 ±(99.9%) 0.423 ms/op [Average]
  (min, avg, max) = (5.009, 5.170, 5.428), stdev = 0.151
  CI (99.9%): [4.748, 5.593] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 5.56% complete, ETA 00:26:02
# Fork: 1 of 2
# Warmup Iteration   1: 12.029 ms/op
# Warmup Iteration   2: 8.807 ms/op
Iteration   1: 8.409 ms/op
Iteration   2: 8.400 ms/op
Iteration   3: 8.739 ms/op

# Run progress: 6.25% complete, ETA 00:25:50
# Fork: 2 of 2
# Warmup Iteration   1: 14.454 ms/op
# Warmup Iteration   2: 8.454 ms/op
Iteration   1: 8.402 ms/op
Iteration   2: 8.301 ms/op
Iteration   3: 8.471 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  8.454 ±(99.9%) 0.421 ms/op [Average]
  (min, avg, max) = (8.301, 8.454, 8.739), stdev = 0.150
  CI (99.9%): [8.032, 8.875] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 6.94% complete, ETA 00:25:38
# Fork: 1 of 2
# Warmup Iteration   1: 782.380 ms/op
# Warmup Iteration   2: 298.797 ms/op
Iteration   1: 276.695 ms/op
Iteration   2: 270.099 ms/op
Iteration   3: 262.032 ms/op

# Run progress: 7.64% complete, ETA 00:25:22
# Fork: 2 of 2
# Warmup Iteration   1: 779.998 ms/op
# Warmup Iteration   2: 304.889 ms/op
Iteration   1: 279.073 ms/op
Iteration   2: 265.502 ms/op
Iteration   3: 282.217 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  272.603 ±(99.9%) 22.414 ms/op [Average]
  (min, avg, max) = (262.032, 272.603, 282.217), stdev = 7.993
  CI (99.9%): [250.189, 295.018] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 8.33% complete, ETA 00:25:09
# Fork: 1 of 2
# Warmup Iteration   1: 1060.784 ms/op
# Warmup Iteration   2: 414.806 ms/op
Iteration   1: 345.811 ms/op
Iteration   2: 314.858 ms/op
Iteration   3: 310.380 ms/op

# Run progress: 9.03% complete, ETA 00:24:52
# Fork: 2 of 2
# Warmup Iteration   1: 1128.006 ms/op
# Warmup Iteration   2: 365.868 ms/op
Iteration   1: 363.399 ms/op
Iteration   2: 325.526 ms/op
Iteration   3: 304.683 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  327.443 ±(99.9%) 63.962 ms/op [Average]
  (min, avg, max) = (304.683, 327.443, 363.399), stdev = 22.810
  CI (99.9%): [263.480, 391.405] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 9.72% complete, ETA 00:24:40
# Fork: 1 of 2
# Warmup Iteration   1: 667.330 ms/op
# Warmup Iteration   2: 328.716 ms/op
Iteration   1: 317.472 ms/op
Iteration   2: 323.584 ms/op
Iteration   3: 315.231 ms/op

# Run progress: 10.42% complete, ETA 00:24:27
# Fork: 2 of 2
# Warmup Iteration   1: 588.846 ms/op
# Warmup Iteration   2: 322.184 ms/op
Iteration   1: 314.417 ms/op
Iteration   2: 317.178 ms/op
Iteration   3: 309.963 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  316.307 ±(99.9%) 12.544 ms/op [Average]
  (min, avg, max) = (309.963, 316.307, 323.584), stdev = 4.473
  CI (99.9%): [303.764, 328.851] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 11.11% complete, ETA 00:24:16
# Fork: 1 of 2
# Warmup Iteration   1: 1192.022 ms/op
# Warmup Iteration   2: 722.401 ms/op
Iteration   1: 670.651 ms/op
Iteration   2: 677.645 ms/op
Iteration   3: 670.461 ms/op

# Run progress: 11.81% complete, ETA 00:24:05
# Fork: 2 of 2
# Warmup Iteration   1: 1184.382 ms/op
# Warmup Iteration   2: 717.293 ms/op
Iteration   1: 670.586 ms/op
Iteration   2: 695.079 ms/op
Iteration   3: 681.718 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  677.690 ±(99.9%) 27.212 ms/op [Average]
  (min, avg, max) = (670.461, 677.690, 695.079), stdev = 9.704
  CI (99.9%): [650.478, 704.902] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 0.082 ms/op
# Warmup Iteration   2: 0.063 ms/op
Iteration   1: 0.064 ms/op
Iteration   2: 0.062 ms/op
Iteration   3: 0.062 ms/op

# Run progress: 13.19% complete, ETA 00:23:31
# Fork: 2 of 2
# Warmup Iteration   1: 0.083 ms/op
# Warmup Iteration   2: 0.064 ms/op
Iteration   1: 0.063 ms/op
Iteration   2: 0.066 ms/op
Iteration   3: 0.064 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.063 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.062, 0.063, 0.066), stdev = 0.001
  CI (99.9%): [0.059, 0.067] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 13.89% complete, ETA 00:23:13
# Fork: 1 of 2
# Warmup Iteration   1: 5.778 ms/op
# Warmup Iteration   2: 4.671 ms/op
Iteration   1: 4.750 ms/op
Iteration   2: 4.757 ms/op
Iteration   3: 4.737 ms/op

# Run progress: 14.58% complete, ETA 00:22:56
# Fork: 2 of 2
# Warmup Iteration   1: 5.776 ms/op
# Warmup Iteration   2: 4.662 ms/op
Iteration   1: 4.615 ms/op
Iteration   2: 4.612 ms/op
Iteration   3: 4.589 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  4.677 ±(99.9%) 0.221 ms/op [Average]
  (min, avg, max) = (4.589, 4.677, 4.757), stdev = 0.079
  CI (99.9%): [4.456, 4.898] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 15.28% complete, ETA 00:22:39
# Fork: 1 of 2
# Warmup Iteration   1: 0.433 ms/op
# Warmup Iteration   2: 0.345 ms/op
Iteration   1: 0.352 ms/op
Iteration   2: 0.349 ms/op
Iteration   3: 0.348 ms/op

# Run progress: 15.97% complete, ETA 00:22:23
# Fork: 2 of 2
# Warmup Iteration   1: 0.456 ms/op
# Warmup Iteration   2: 0.339 ms/op
Iteration   1: 0.356 ms/op
Iteration   2: 0.356 ms/op
Iteration   3: 0.338 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.350 ±(99.9%) 0.018 ms/op [Average]
  (min, avg, max) = (0.338, 0.350, 0.356), stdev = 0.007
  CI (99.9%): [0.332, 0.369] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 16.67% complete, ETA 00:22:07
# Fork: 1 of 2
# Warmup Iteration   1: 1.186 ms/op
# Warmup Iteration   2: 0.875 ms/op
Iteration   1: 0.881 ms/op
Iteration   2: 0.891 ms/op
Iteration   3: 0.875 ms/op

# Run progress: 17.36% complete, ETA 00:21:52
# Fork: 2 of 2
# Warmup Iteration   1: 1.101 ms/op
# Warmup Iteration   2: 0.953 ms/op
Iteration   1: 0.892 ms/op
Iteration   2: 0.930 ms/op
Iteration   3: 0.912 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  0.897 ±(99.9%) 0.057 ms/op [Average]
  (min, avg, max) = (0.875, 0.897, 0.930), stdev = 0.020
  CI (99.9%): [0.840, 0.954] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 18.06% complete, ETA 00:21:37
# Fork: 1 of 2
# Warmup Iteration   1: 77.332 ms/op
# Warmup Iteration   2: 23.061 ms/op
Iteration   1: 19.946 ms/op
Iteration   2: 12.336 ms/op
Iteration   3: 12.273 ms/op

# Run progress: 18.75% complete, ETA 00:21:23
# Fork: 2 of 2
# Warmup Iteration   1: 54.725 ms/op
# Warmup Iteration   2: 17.497 ms/op
Iteration   1: 13.634 ms/op
Iteration   2: 11.588 ms/op
Iteration   3: 11.216 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  13.499 ±(99.9%) 9.156 ms/op [Average]
  (min, avg, max) = (11.216, 13.499, 19.946), stdev = 3.265
  CI (99.9%): [4.343, 22.655] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 19.44% complete, ETA 00:21:09
# Fork: 1 of 2
# Warmup Iteration   1: 2102.572 ms/op
# Warmup Iteration   2: 752.438 ms/op
Iteration   1: 668.689 ms/op
Iteration   2: 659.880 ms/op
Iteration   3: 643.670 ms/op

# Run progress: 20.14% complete, ETA 00:21:02
# Fork: 2 of 2
# Warmup Iteration   1: 2070.920 ms/op
# Warmup Iteration   2: 805.993 ms/op
Iteration   1: 663.399 ms/op
Iteration   2: 672.103 ms/op
Iteration   3: 664.799 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  662.090 ±(99.9%) 27.958 ms/op [Average]
  (min, avg, max) = (643.670, 662.090, 672.103), stdev = 9.970
  CI (99.9%): [634.132, 690.048] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 20.83% complete, ETA 00:20:55
# Fork: 1 of 2
# Warmup Iteration   1: 1034.585 ms/op
# Warmup Iteration   2: 388.716 ms/op
Iteration   1: 339.584 ms/op
Iteration   2: 333.527 ms/op
Iteration   3: 337.791 ms/op

# Run progress: 21.53% complete, ETA 00:20:42
# Fork: 2 of 2
# Warmup Iteration   1: 1108.253 ms/op
# Warmup Iteration   2: 418.939 ms/op
Iteration   1: 351.092 ms/op
Iteration   2: 343.209 ms/op
Iteration   3: 342.149 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  341.225 ±(99.9%) 16.631 ms/op [Average]
  (min, avg, max) = (333.527, 341.225, 351.092), stdev = 5.931
  CI (99.9%): [324.594, 357.857] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 22.22% complete, ETA 00:20:31
# Fork: 1 of 2
# Warmup Iteration   1: 1113.784 ms/op
# Warmup Iteration   2: 389.890 ms/op
Iteration   1: 343.400 ms/op
Iteration   2: 337.895 ms/op
Iteration   3: 342.704 ms/op

# Run progress: 22.92% complete, ETA 00:20:19
# Fork: 2 of 2
# Warmup Iteration   1: 1160.897 ms/op
# Warmup Iteration   2: 402.708 ms/op
Iteration   1: 344.732 ms/op
Iteration   2: 353.542 ms/op
Iteration   3: 357.006 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  346.546 ±(99.9%) 20.266 ms/op [Average]
  (min, avg, max) = (337.895, 346.546, 357.006), stdev = 7.227
  CI (99.9%): [326.280, 366.813] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 23.61% complete, ETA 00:20:08
# Fork: 1 of 2
# Warmup Iteration   1: 1029.620 ms/op
# Warmup Iteration   2: 373.598 ms/op
Iteration   1: 324.316 ms/op
Iteration   2: 315.831 ms/op
Iteration   3: 320.119 ms/op

# Run progress: 24.31% complete, ETA 00:19:58
# Fork: 2 of 2
# Warmup Iteration   1: 1120.741 ms/op
# Warmup Iteration   2: 354.411 ms/op
Iteration   1: 321.800 ms/op
Iteration   2: 310.518 ms/op
Iteration   3: 304.031 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  316.102 ±(99.9%) 21.467 ms/op [Average]
  (min, avg, max) = (304.031, 316.102, 324.316), stdev = 7.655
  CI (99.9%): [294.635, 337.570] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 25.00% complete, ETA 00:19:47
# Fork: 1 of 2
# Warmup Iteration   1: 2303.798 ms/op
# Warmup Iteration   2: 713.282 ms/op
Iteration   1: 561.671 ms/op
Iteration   2: 491.373 ms/op
Iteration   3: 476.302 ms/op

# Run progress: 25.69% complete, ETA 00:19:38
# Fork: 2 of 2
# Warmup Iteration   1: 1397.168 ms/op
# Warmup Iteration   2: 608.803 ms/op
Iteration   1: 543.325 ms/op
Iteration   2: 482.702 ms/op
Iteration   3: 484.758 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  506.689 ±(99.9%) 101.723 ms/op [Average]
  (min, avg, max) = (476.302, 506.689, 561.671), stdev = 36.276
  CI (99.9%): [404.965, 608.412] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 26.39% complete, ETA 00:19:32
# Fork: 1 of 2
# Warmup Iteration   1: 1041.923 ms/op
# Warmup Iteration   2: 368.915 ms/op
Iteration   1: 332.753 ms/op
Iteration   2: 329.381 ms/op
Iteration   3: 331.234 ms/op

# Run progress: 27.08% complete, ETA 00:19:22
# Fork: 2 of 2
# Warmup Iteration   1: 1107.820 ms/op
# Warmup Iteration   2: 377.101 ms/op
Iteration   1: 328.488 ms/op
Iteration   2: 330.685 ms/op
Iteration   3: 328.618 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  330.193 ±(99.9%) 4.679 ms/op [Average]
  (min, avg, max) = (328.488, 330.193, 332.753), stdev = 1.669
  CI (99.9%): [325.514, 334.872] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 27.78% complete, ETA 00:19:12
# Fork: 1 of 2
# Warmup Iteration   1: 790.891 ms/op
# Warmup Iteration   2: 290.394 ms/op
Iteration   1: 265.741 ms/op
Iteration   2: 269.568 ms/op
Iteration   3: 262.451 ms/op

# Run progress: 28.47% complete, ETA 00:19:01
# Fork: 2 of 2
# Warmup Iteration   1: 766.397 ms/op
# Warmup Iteration   2: 289.413 ms/op
Iteration   1: 269.865 ms/op
Iteration   2: 260.513 ms/op
Iteration   3: 250.610 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  263.125 ±(99.9%) 20.131 ms/op [Average]
  (min, avg, max) = (250.610, 263.125, 269.865), stdev = 7.179
  CI (99.9%): [242.993, 283.256] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 29.17% complete, ETA 00:18:49
# Fork: 1 of 2
# Warmup Iteration   1: 3362.093 ms/op
# Warmup Iteration   2: 2305.134 ms/op
Iteration   1: 2093.299 ms/op
Iteration   2: 2081.808 ms/op
Iteration   3: 2072.379 ms/op

# Run progress: 29.86% complete, ETA 00:18:40
# Fork: 2 of 2
# Warmup Iteration   1: 3562.718 ms/op
# Warmup Iteration   2: 2261.441 ms/op
Iteration   1: 2087.935 ms/op
Iteration   2: 2050.319 ms/op
Iteration   3: 2077.585 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  2077.221 ±(99.9%) 42.372 ms/op [Average]
  (min, avg, max) = (2050.319, 2077.221, 2093.299), stdev = 15.110
  CI (99.9%): [2034.849, 2119.593] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 30.56% complete, ETA 00:18:32
# Fork: 1 of 2
# Warmup Iteration   1: 2228.474 ms/op
# Warmup Iteration   2: 905.799 ms/op
Iteration   1: 817.329 ms/op
Iteration   2: 801.061 ms/op
Iteration   3: 797.526 ms/op

# Run progress: 31.25% complete, ETA 00:18:23
# Fork: 2 of 2
# Warmup Iteration   1: 2196.451 ms/op
# Warmup Iteration   2: 909.375 ms/op
Iteration   1: 813.484 ms/op
Iteration   2: 790.841 ms/op
Iteration   3: 773.526 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  798.961 ±(99.9%) 44.650 ms/op [Average]
  (min, avg, max) = (773.526, 798.961, 817.329), stdev = 15.923
  CI (99.9%): [754.311, 843.612] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 31.94% complete, ETA 00:18:15
# Fork: 1 of 2
# Warmup Iteration   1: 2172.553 ms/op
# Warmup Iteration   2: 866.158 ms/op
Iteration   1: 794.383 ms/op
Iteration   2: 772.051 ms/op
Iteration   3: 764.752 ms/op

# Run progress: 32.64% complete, ETA 00:18:05
# Fork: 2 of 2
# Warmup Iteration   1: 1502.953 ms/op
# Warmup Iteration   2: 816.834 ms/op
Iteration   1: 801.700 ms/op
Iteration   2: 766.768 ms/op
Iteration   3: 767.465 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  777.853 ±(99.9%) 44.833 ms/op [Average]
  (min, avg, max) = (764.752, 777.853, 801.700), stdev = 15.988
  CI (99.9%): [733.021, 822.686] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 33.33% complete, ETA 00:17:57
# Fork: 1 of 2
# Warmup Iteration   1: 2033.198 ms/op
# Warmup Iteration   2: 827.546 ms/op
Iteration   1: 707.479 ms/op
Iteration   2: 707.980 ms/op
Iteration   3: 697.123 ms/op

# Run progress: 34.03% complete, ETA 00:17:45
# Fork: 2 of 2
# Warmup Iteration   1: 1370.853 ms/op
# Warmup Iteration   2: 753.517 ms/op
Iteration   1: 707.168 ms/op
Iteration   2: 707.857 ms/op
Iteration   3: 703.598 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  705.201 ±(99.9%) 12.007 ms/op [Average]
  (min, avg, max) = (697.123, 705.201, 707.980), stdev = 4.282
  CI (99.9%): [693.194, 717.208] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 34.72% complete, ETA 00:17:34
# Fork: 1 of 2
# Warmup Iteration   1: 4412.343 ms/op
# Warmup Iteration   2: 3252.469 ms/op
Iteration   1: 2905.866 ms/op
Iteration   2: 3809.326 ms/op
Iteration   3: 3193.431 ms/op

# Run progress: 35.42% complete, ETA 00:17:35
# Fork: 2 of 2
# Warmup Iteration   1: 5097.247 ms/op
# Warmup Iteration   2: 3412.563 ms/op
Iteration   1: 3076.770 ms/op
Iteration   2: 3126.545 ms/op
Iteration   3: 3097.130 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  3201.511 ±(99.9%) 876.940 ms/op [Average]
  (min, avg, max) = (2905.866, 3201.511, 3809.326), stdev = 312.725
  CI (99.9%): [2324.572, 4078.451] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 36.11% complete, ETA 00:17:36
# Fork: 1 of 2
# Warmup Iteration   1: 2182.100 ms/op
# Warmup Iteration   2: 889.912 ms/op
Iteration   1: 840.056 ms/op
Iteration   2: 803.783 ms/op
Iteration   3: 814.196 ms/op

# Run progress: 36.81% complete, ETA 00:17:26
# Fork: 2 of 2
# Warmup Iteration   1: 2274.440 ms/op
# Warmup Iteration   2: 900.819 ms/op
Iteration   1: 835.849 ms/op
Iteration   2: 821.370 ms/op
Iteration   3: 804.309 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  819.927 ±(99.9%) 43.409 ms/op [Average]
  (min, avg, max) = (803.783, 819.927, 840.056), stdev = 15.480
  CI (99.9%): [776.519, 863.336] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 37.50% complete, ETA 00:17:16
# Fork: 1 of 2
# Warmup Iteration   1: 2129.399 ms/op
# Warmup Iteration   2: 809.772 ms/op
Iteration   1: 744.161 ms/op
Iteration   2: 737.808 ms/op
Iteration   3: 709.720 ms/op

# Run progress: 38.19% complete, ETA 00:17:04
# Fork: 2 of 2
# Warmup Iteration   1: 2039.991 ms/op
# Warmup Iteration   2: 822.031 ms/op
Iteration   1: 709.793 ms/op
Iteration   2: 712.485 ms/op
Iteration   3: 741.110 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  725.846 ±(99.9%) 47.053 ms/op [Average]
  (min, avg, max) = (709.720, 725.846, 744.161), stdev = 16.779
  CI (99.9%): [678.794, 772.899] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 38.89% complete, ETA 00:16:52
# Fork: 1 of 2
# Warmup Iteration   1: 2284.045 ms/op
# Warmup Iteration   2: 1254.478 ms/op
Iteration   1: 1147.398 ms/op
Iteration   2: 1164.874 ms/op
Iteration   3: 1145.958 ms/op

# Run progress: 39.58% complete, ETA 00:16:41
# Fork: 2 of 2
# Warmup Iteration   1: 2311.554 ms/op
# Warmup Iteration   2: 1193.830 ms/op
Iteration   1: 1139.836 ms/op
Iteration   2: 1120.123 ms/op
Iteration   3: 1144.359 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1143.758 ±(99.9%) 40.410 ms/op [Average]
  (min, avg, max) = (1120.123, 1143.758, 1164.874), stdev = 14.411
  CI (99.9%): [1103.348, 1184.168] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 40.28% complete, ETA 00:16:30
# Fork: 1 of 2
# Warmup Iteration   1: 2553.227 ms/op
# Warmup Iteration   2: 1464.359 ms/op
Iteration   1: 1333.643 ms/op
Iteration   2: 1368.173 ms/op
Iteration   3: 1340.161 ms/op

# Run progress: 40.97% complete, ETA 00:16:22
# Fork: 2 of 2
# Warmup Iteration   1: 2627.594 ms/op
# Warmup Iteration   2: 1434.569 ms/op
Iteration   1: 1323.767 ms/op
Iteration   2: 1314.208 ms/op
Iteration   3: 1334.556 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1335.751 ±(99.9%) 51.466 ms/op [Average]
  (min, avg, max) = (1314.208, 1335.751, 1368.173), stdev = 18.353
  CI (99.9%): [1284.286, 1387.217] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 41.67% complete, ETA 00:16:13
# Fork: 1 of 2
# Warmup Iteration   1: 2599.084 ms/op
# Warmup Iteration   2: 1507.269 ms/op
Iteration   1: 1366.507 ms/op
Iteration   2: 1356.192 ms/op
Iteration   3: 1359.360 ms/op

# Run progress: 42.36% complete, ETA 00:16:05
# Fork: 2 of 2
# Warmup Iteration   1: 2664.859 ms/op
# Warmup Iteration   2: 1429.014 ms/op
Iteration   1: 1376.686 ms/op
Iteration   2: 1383.554 ms/op
Iteration   3: 1336.375 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1363.112 ±(99.9%) 46.763 ms/op [Average]
  (min, avg, max) = (1336.375, 1363.112, 1383.554), stdev = 16.676
  CI (99.9%): [1316.349, 1409.876] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 43.06% complete, ETA 00:15:56
# Fork: 1 of 2
# Warmup Iteration   1: 3044.109 ms/op
# Warmup Iteration   2: 1759.091 ms/op
Iteration   1: 1687.526 ms/op
Iteration   2: 1675.109 ms/op
Iteration   3: 1628.643 ms/op

# Run progress: 43.75% complete, ETA 00:15:51
# Fork: 2 of 2
# Warmup Iteration   1: 3103.316 ms/op
# Warmup Iteration   2: 1766.122 ms/op
Iteration   1: 1659.862 ms/op
Iteration   2: 1622.312 ms/op
Iteration   3: 1606.833 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1646.714 ±(99.9%) 90.060 ms/op [Average]
  (min, avg, max) = (1606.833, 1646.714, 1687.526), stdev = 32.116
  CI (99.9%): [1556.655, 1736.774] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 552.135 ms/op
# Warmup Iteration   2: 213.986 ms/op
Iteration   1: 184.669 ms/op
Iteration   2: 187.497 ms/op
Iteration   3: 167.468 ms/op

# Run progress: 45.14% complete, ETA 00:15:32
# Fork: 2 of 2
# Warmup Iteration   1: 558.953 ms/op
# Warmup Iteration   2: 187.774 ms/op
Iteration   1: 167.471 ms/op
Iteration   2: 158.510 ms/op
Iteration   3: 163.071 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  171.448 ±(99.9%) 33.217 ms/op [Average]
  (min, avg, max) = (158.510, 171.448, 187.497), stdev = 11.846
  CI (99.9%): [138.231, 204.665] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 290.673 ms/op
# Warmup Iteration   2: 81.463 ms/op
Iteration   1: 63.359 ms/op
Iteration   2: 56.878 ms/op
Iteration   3: 56.169 ms/op

# Run progress: 46.53% complete, ETA 00:15:06
# Fork: 2 of 2
# Warmup Iteration   1: 291.668 ms/op
# Warmup Iteration   2: 74.351 ms/op
Iteration   1: 61.166 ms/op
Iteration   2: 59.585 ms/op
Iteration   3: 58.357 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  59.252 ±(99.9%) 7.585 ms/op [Average]
  (min, avg, max) = (56.169, 59.252, 63.359), stdev = 2.705
  CI (99.9%): [51.667, 66.838] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 2795.010 ms/op
# Warmup Iteration   2: 1421.063 ms/op
Iteration   1: 1345.017 ms/op
Iteration   2: 1349.470 ms/op
Iteration   3: 1339.092 ms/op

# Run progress: 47.92% complete, ETA 00:14:43
# Fork: 2 of 2
# Warmup Iteration   1: 2681.898 ms/op
# Warmup Iteration   2: 1489.555 ms/op
Iteration   1: 1378.667 ms/op
Iteration   2: 1332.455 ms/op
Iteration   3: 1340.717 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1347.570 ±(99.9%) 45.640 ms/op [Average]
  (min, avg, max) = (1332.455, 1347.570, 1378.667), stdev = 16.276
  CI (99.9%): [1301.930, 1393.209] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 48.61% complete, ETA 00:14:34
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
  Solve time: 13.264784625 s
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



# Run progress: 49.31% complete, ETA 00:14:24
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
  Solve time: 13.914988883 s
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

# Run progress: 50.00% complete, ETA 00:14:15
# Fork: 1 of 2
# Warmup Iteration   1: 51355.073 ms/op
# Warmup Iteration   2: 50628.415 ms/op
Iteration   1: 50964.719 ms/op
Iteration   2: 50839.635 ms/op
Iteration   3: 50895.883 ms/op

# Run progress: 50.69% complete, ETA 00:18:00
# Fork: 2 of 2
# Warmup Iteration   1: 53689.116 ms/op
# Warmup Iteration   2: 51264.242 ms/op
Iteration   1: 50955.628 ms/op
Iteration   2: 50210.809 ms/op
Iteration   3: 50205.506 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  50678.697 ±(99.9%) 1029.865 ms/op [Average]
  (min, avg, max) = (50205.506, 50678.697, 50964.719), stdev = 367.260
  CI (99.9%): [49648.831, 51708.562] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 51.39% complete, ETA 00:21:33
# Fork: 1 of 2
# Warmup Iteration   1: 52450.240 ms/op
# Warmup Iteration   2: 50630.593 ms/op
Iteration   1: 49756.994 ms/op
Iteration   2: 49544.634 ms/op
Iteration   3: 49624.911 ms/op

# Run progress: 52.08% complete, ETA 00:24:50
# Fork: 2 of 2
# Warmup Iteration   1: 51500.179 ms/op
# Warmup Iteration   2: 50128.988 ms/op
Iteration   1: 50123.506 ms/op
Iteration   2: 49203.403 ms/op
Iteration   3: 49145.030 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  49566.413 ±(99.9%) 1018.742 ms/op [Average]
  (min, avg, max) = (49145.030, 49566.413, 50123.506), stdev = 363.293
  CI (99.9%): [48547.671, 50585.155] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 52.78% complete, ETA 00:27:53
# Fork: 1 of 2
# Warmup Iteration   1: 50504.759 ms/op
# Warmup Iteration   2: 48883.830 ms/op
Iteration   1: 48708.286 ms/op
Iteration   2: 48826.793 ms/op
Iteration   3: 48681.511 ms/op

# Run progress: 53.47% complete, ETA 00:30:40
# Fork: 2 of 2
# Warmup Iteration   1: 51095.879 ms/op
# Warmup Iteration   2: 49838.639 ms/op
Iteration   1: 51208.889 ms/op
Iteration   2: 52492.796 ms/op
Iteration   3: 53041.812 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  50493.348 ±(99.9%) 5643.465 ms/op [Average]
  (min, avg, max) = (48681.511, 50493.348, 53041.812), stdev = 2012.514
  CI (99.9%): [44849.883, 56136.813] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 54.17% complete, ETA 00:33:28
# Fork: 1 of 2
# Warmup Iteration   1: 1229.426 ms/op
# Warmup Iteration   2: 501.861 ms/op
Iteration   1: 541.696 ms/op
Iteration   2: 473.957 ms/op
Iteration   3: 444.405 ms/op

# Run progress: 54.86% complete, ETA 00:32:42
# Fork: 2 of 2
# Warmup Iteration   1: 2005.341 ms/op
# Warmup Iteration   2: 573.787 ms/op
Iteration   1: 514.273 ms/op
Iteration   2: 479.294 ms/op
Iteration   3: 459.915 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  485.590 ±(99.9%) 101.114 ms/op [Average]
  (min, avg, max) = (444.405, 485.590, 541.696), stdev = 36.058
  CI (99.9%): [384.476, 586.704] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 55.56% complete, ETA 00:31:57
# Fork: 1 of 2
# Warmup Iteration   1: 50330.505 ms/op
# Warmup Iteration   2: 48161.217 ms/op
Iteration   1: 46429.163 ms/op
Iteration   2: 45435.572 ms/op
Iteration   3: 45185.948 ms/op

# Run progress: 56.25% complete, ETA 00:34:07
# Fork: 2 of 2
# Warmup Iteration   1: 45938.247 ms/op
# Warmup Iteration   2: 45143.992 ms/op
Iteration   1: 45780.314 ms/op
Iteration   2: 45672.011 ms/op
Iteration   3: 46924.738 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  45904.624 ±(99.9%) 1826.746 ms/op [Average]
  (min, avg, max) = (45185.948, 45904.624, 46924.738), stdev = 651.435
  CI (99.9%): [44077.878, 47731.371] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 56.94% complete, ETA 00:36:03
# Fork: 1 of 2
# Warmup Iteration   1: 100387.501 ms/op
# Warmup Iteration   2: 96457.177 ms/op
Iteration   1: 95884.102 ms/op
Iteration   2: 95965.125 ms/op
Iteration   3: 95966.753 ms/op

# Run progress: 57.64% complete, ETA 00:40:59
# Fork: 2 of 2
# Warmup Iteration   1: 95608.439 ms/op
# Warmup Iteration   2: 93508.576 ms/op
Iteration   1: 92164.215 ms/op
Iteration   2: 90992.815 ms/op
Iteration   3: 91630.594 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  93767.267 ±(99.9%) 6751.284 ms/op [Average]
  (min, avg, max) = (90992.815, 93767.267, 95966.753), stdev = 2407.573
  CI (99.9%): [87015.984, 100518.551] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 58.33% complete, ETA 00:45:22
# Fork: 1 of 2
# Warmup Iteration   1: 428.115 ms/op
# Warmup Iteration   2: 148.118 ms/op
Iteration   1: 132.256 ms/op
Iteration   2: 132.643 ms/op
Iteration   3: 132.499 ms/op

# Run progress: 59.03% complete, ETA 00:44:12
# Fork: 2 of 2
# Warmup Iteration   1: 356.989 ms/op
# Warmup Iteration   2: 145.066 ms/op
Iteration   1: 135.918 ms/op
Iteration   2: 132.271 ms/op
Iteration   3: 133.990 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  133.263 ±(99.9%) 4.072 ms/op [Average]
  (min, avg, max) = (132.256, 133.263, 135.918), stdev = 1.452
  CI (99.9%): [129.191, 137.335] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 59.72% complete, ETA 00:43:04
# Fork: 1 of 2
# Warmup Iteration   1: 514.051 ms/op
# Warmup Iteration   2: 193.059 ms/op
Iteration   1: 172.655 ms/op
Iteration   2: 164.762 ms/op
Iteration   3: 166.918 ms/op

# Run progress: 60.42% complete, ETA 00:41:57
# Fork: 2 of 2
# Warmup Iteration   1: 431.474 ms/op
# Warmup Iteration   2: 183.444 ms/op
Iteration   1: 171.408 ms/op
Iteration   2: 163.946 ms/op
Iteration   3: 165.999 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  167.615 ±(99.9%) 10.070 ms/op [Average]
  (min, avg, max) = (163.946, 167.615, 172.655), stdev = 3.591
  CI (99.9%): [157.544, 177.685] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 61.11% complete, ETA 00:40:52
# Fork: 1 of 2
# Warmup Iteration   1: 516.361 ms/op
# Warmup Iteration   2: 184.858 ms/op
Iteration   1: 167.045 ms/op
Iteration   2: 175.605 ms/op
Iteration   3: 174.357 ms/op

# Run progress: 61.81% complete, ETA 00:39:48
# Fork: 2 of 2
# Warmup Iteration   1: 673.207 ms/op
# Warmup Iteration   2: 206.692 ms/op
Iteration   1: 172.313 ms/op
Iteration   2: 167.893 ms/op
Iteration   3: 164.715 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  170.321 ±(99.9%) 12.303 ms/op [Average]
  (min, avg, max) = (164.715, 170.321, 175.605), stdev = 4.387
  CI (99.9%): [158.019, 182.624] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 62.50% complete, ETA 00:38:44
# Fork: 1 of 2
# Warmup Iteration   1: 420.729 ms/op
# Warmup Iteration   2: 157.597 ms/op
Iteration   1: 141.904 ms/op
Iteration   2: 138.246 ms/op
Iteration   3: 138.674 ms/op

# Run progress: 63.19% complete, ETA 00:37:42
# Fork: 2 of 2
# Warmup Iteration   1: 423.213 ms/op
# Warmup Iteration   2: 156.136 ms/op
Iteration   1: 137.913 ms/op
Iteration   2: 139.031 ms/op
Iteration   3: 139.023 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  139.132 ±(99.9%) 4.003 ms/op [Average]
  (min, avg, max) = (137.913, 139.132, 141.904), stdev = 1.428
  CI (99.9%): [135.128, 143.135] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 63.89% complete, ETA 00:36:42
# Fork: 1 of 2
# Warmup Iteration   1: 765.797 ms/op
# Warmup Iteration   2: 290.602 ms/op
Iteration   1: 293.930 ms/op
Iteration   2: 244.673 ms/op
Iteration   3: 228.406 ms/op

# Run progress: 64.58% complete, ETA 00:35:42
# Fork: 2 of 2
# Warmup Iteration   1: 1032.138 ms/op
# Warmup Iteration   2: 312.749 ms/op
Iteration   1: 269.518 ms/op
Iteration   2: 244.079 ms/op
Iteration   3: 255.606 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  256.035 ±(99.9%) 64.599 ms/op [Average]
  (min, avg, max) = (228.406, 256.035, 293.930), stdev = 23.037
  CI (99.9%): [191.436, 320.634] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 65.28% complete, ETA 00:34:43
# Fork: 1 of 2
# Warmup Iteration   1: 421.424 ms/op
# Warmup Iteration   2: 185.711 ms/op
Iteration   1: 161.085 ms/op
Iteration   2: 161.540 ms/op
Iteration   3: 164.541 ms/op

# Run progress: 65.97% complete, ETA 00:33:46
# Fork: 2 of 2
# Warmup Iteration   1: 503.023 ms/op
# Warmup Iteration   2: 191.303 ms/op
Iteration   1: 167.268 ms/op
Iteration   2: 163.055 ms/op
Iteration   3: 166.209 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  163.950 ±(99.9%) 7.014 ms/op [Average]
  (min, avg, max) = (161.085, 163.950, 167.268), stdev = 2.501
  CI (99.9%): [156.936, 170.963] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 66.67% complete, ETA 00:32:49
# Fork: 1 of 2
# Warmup Iteration   1: 525.125 ms/op
# Warmup Iteration   2: 163.534 ms/op
Iteration   1: 131.517 ms/op
Iteration   2: 130.396 ms/op
Iteration   3: 127.730 ms/op

# Run progress: 67.36% complete, ETA 00:31:53
# Fork: 2 of 2
# Warmup Iteration   1: 424.634 ms/op
# Warmup Iteration   2: 143.837 ms/op
Iteration   1: 129.416 ms/op
Iteration   2: 126.847 ms/op
Iteration   3: 125.301 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  128.535 ±(99.9%) 6.527 ms/op [Average]
  (min, avg, max) = (125.301, 128.535, 131.517), stdev = 2.328
  CI (99.9%): [122.008, 135.061] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 68.06% complete, ETA 00:30:58
# Fork: 1 of 2
# Warmup Iteration   1: 10.061 ms/op
# Warmup Iteration   2: 6.002 ms/op
Iteration   1: 5.719 ms/op
Iteration   2: 5.949 ms/op
Iteration   3: 5.517 ms/op

# Run progress: 68.75% complete, ETA 00:30:05
# Fork: 2 of 2
# Warmup Iteration   1: 14.014 ms/op
# Warmup Iteration   2: 5.852 ms/op
Iteration   1: 6.091 ms/op
Iteration   2: 5.827 ms/op
Iteration   3: 5.819 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  5.820 ±(99.9%) 0.550 ms/op [Average]
  (min, avg, max) = (5.517, 5.820, 6.091), stdev = 0.196
  CI (99.9%): [5.271, 6.370] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 69.44% complete, ETA 00:29:12
# Fork: 1 of 2
# Warmup Iteration   1: 20.325 ms/op
# Warmup Iteration   2: 13.908 ms/op
Iteration   1: 14.196 ms/op
Iteration   2: 13.649 ms/op
Iteration   3: 13.794 ms/op

# Run progress: 70.14% complete, ETA 00:28:21
# Fork: 2 of 2
# Warmup Iteration   1: 19.061 ms/op
# Warmup Iteration   2: 14.208 ms/op
Iteration   1: 13.496 ms/op
Iteration   2: 13.933 ms/op
Iteration   3: 13.536 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  13.767 ±(99.9%) 0.745 ms/op [Average]
  (min, avg, max) = (13.496, 13.767, 14.196), stdev = 0.266
  CI (99.9%): [13.022, 14.512] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 70.83% complete, ETA 00:27:30
# Fork: 1 of 2
# Warmup Iteration   1: 7.558 ms/op
# Warmup Iteration   2: 3.110 ms/op
Iteration   1: 2.861 ms/op
Iteration   2: 2.845 ms/op
Iteration   3: 2.806 ms/op

# Run progress: 71.53% complete, ETA 00:26:39
# Fork: 2 of 2
# Warmup Iteration   1: 7.497 ms/op
# Warmup Iteration   2: 3.435 ms/op
Iteration   1: 2.858 ms/op
Iteration   2: 2.904 ms/op
Iteration   3: 2.948 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  2.870 ±(99.9%) 0.139 ms/op [Average]
  (min, avg, max) = (2.806, 2.870, 2.948), stdev = 0.050
  CI (99.9%): [2.732, 3.009] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 72.22% complete, ETA 00:25:49
# Fork: 1 of 2
# Warmup Iteration   1: 24.229 ms/op
# Warmup Iteration   2: 13.588 ms/op
Iteration   1: 12.142 ms/op
Iteration   2: 11.782 ms/op
Iteration   3: 11.839 ms/op

# Run progress: 72.92% complete, ETA 00:25:00
# Fork: 2 of 2
# Warmup Iteration   1: 26.604 ms/op
# Warmup Iteration   2: 18.610 ms/op
Iteration   1: 11.917 ms/op
Iteration   2: 11.744 ms/op
Iteration   3: 11.674 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  11.849 ±(99.9%) 0.464 ms/op [Average]
  (min, avg, max) = (11.674, 11.849, 12.142), stdev = 0.165
  CI (99.9%): [11.386, 12.313] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 73.61% complete, ETA 00:24:12
# Fork: 1 of 2
# Warmup Iteration   1: 38.607 ms/op
# Warmup Iteration   2: 26.038 ms/op
Iteration   1: 25.715 ms/op
Iteration   2: 23.426 ms/op
Iteration   3: 23.817 ms/op

# Run progress: 74.31% complete, ETA 00:23:25
# Fork: 2 of 2
# Warmup Iteration   1: 50.349 ms/op
# Warmup Iteration   2: 28.307 ms/op
Iteration   1: 23.901 ms/op
Iteration   2: 23.896 ms/op
Iteration   3: 23.519 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  24.046 ±(99.9%) 2.360 ms/op [Average]
  (min, avg, max) = (23.426, 24.046, 25.715), stdev = 0.842
  CI (99.9%): [21.685, 26.406] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 75.00% complete, ETA 00:22:38
# Fork: 1 of 2
# Warmup Iteration   1: 0.049 ms/op
# Warmup Iteration   2: 0.041 ms/op
Iteration   1: 0.043 ms/op
Iteration   2: 0.041 ms/op
Iteration   3: 0.041 ms/op

# Run progress: 75.69% complete, ETA 00:21:52
# Fork: 2 of 2
# Warmup Iteration   1: 0.052 ms/op
# Warmup Iteration   2: 0.041 ms/op
Iteration   1: 0.041 ms/op
Iteration   2: 0.043 ms/op
Iteration   3: 0.041 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.042 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.041, 0.042, 0.043), stdev = 0.001
  CI (99.9%): [0.038, 0.045] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 76.39% complete, ETA 00:21:06
# Fork: 1 of 2
# Warmup Iteration   1: 0.181 ms/op
# Warmup Iteration   2: 0.120 ms/op
Iteration   1: 0.112 ms/op
Iteration   2: 0.113 ms/op
Iteration   3: 0.112 ms/op

# Run progress: 77.08% complete, ETA 00:20:22
# Fork: 2 of 2
# Warmup Iteration   1: 0.168 ms/op
# Warmup Iteration   2: 0.110 ms/op
Iteration   1: 0.109 ms/op
Iteration   2: 0.112 ms/op
Iteration   3: 0.115 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.112 ±(99.9%) 0.005 ms/op [Average]
  (min, avg, max) = (0.109, 0.112, 0.115), stdev = 0.002
  CI (99.9%): [0.107, 0.117] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 77.78% complete, ETA 00:19:37
# Fork: 1 of 2
# Warmup Iteration   1: 0.288 ms/op
# Warmup Iteration   2: 0.185 ms/op
Iteration   1: 0.181 ms/op
Iteration   2: 0.186 ms/op
Iteration   3: 0.183 ms/op

# Run progress: 78.47% complete, ETA 00:18:54
# Fork: 2 of 2
# Warmup Iteration   1: 0.291 ms/op
# Warmup Iteration   2: 0.185 ms/op
Iteration   1: 0.184 ms/op
Iteration   2: 0.190 ms/op
Iteration   3: 0.182 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.184 ±(99.9%) 0.010 ms/op [Average]
  (min, avg, max) = (0.181, 0.184, 0.190), stdev = 0.003
  CI (99.9%): [0.175, 0.194] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 79.17% complete, ETA 00:18:10
# Fork: 1 of 2
# Warmup Iteration   1: 6.476 ms/op
# Warmup Iteration   2: 4.303 ms/op
Iteration   1: 2.995 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     668.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996302951.000 #

Iteration   2: 3.044 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     658.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998147958.000 #

Iteration   3: 3.038 ms/op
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
                 wallNanos:                2001156501.000 #


# Run progress: 79.86% complete, ETA 00:17:28
# Fork: 2 of 2
# Warmup Iteration   1: 6.413 ms/op
# Warmup Iteration   2: 3.333 ms/op
Iteration   1: 2.920 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     686.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998956488.000 #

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
                 wallNanos:                1998694689.000 #

Iteration   3: 2.929 ms/op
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
                 wallNanos:                1999432261.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  2.993 ±(99.9%) 0.158 ms/op [Average]
  (min, avg, max) = (2.920, 2.993, 3.044), stdev = 0.056
  CI (99.9%): [2.836, 3.151] (assumes normal distribution)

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
  4016.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (658.000, 669.333, 686.000), stdev = 12.628
  CI (99.9%): [4016.000, 4016.000] (assumes normal distribution)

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
  11992690848.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1996302951.000, 1998781808.000, 2001156501.000), stdev = 1590399.737
  CI (99.9%): [11992690848.000, 11992690848.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 80.56% complete, ETA 00:16:46
# Fork: 1 of 2
# Warmup Iteration   1: 25.091 ms/op
# Warmup Iteration   2: 16.179 ms/op
Iteration   1: 12.195 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     165.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2004324794.000 #

Iteration   2: 12.451 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     161.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999156751.000 #

Iteration   3: 12.226 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     164.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2000950295.000 #


# Run progress: 81.25% complete, ETA 00:16:04
# Fork: 2 of 2
# Warmup Iteration   1: 23.840 ms/op
# Warmup Iteration   2: 12.820 ms/op
Iteration   1: 12.338 ms/op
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
                 wallNanos:                2004306633.000 #

Iteration   2: 12.116 ms/op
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
                 wallNanos:                2006701183.000 #

Iteration   3: 12.063 ms/op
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
                 wallNanos:                1998530606.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  12.231 ±(99.9%) 0.402 ms/op [Average]
  (min, avg, max) = (12.063, 12.231, 12.451), stdev = 0.143
  CI (99.9%): [11.829, 12.633] (assumes normal distribution)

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
  985.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (161.000, 164.167, 166.000), stdev = 1.941
  CI (99.9%): [985.000, 985.000] (assumes normal distribution)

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
  12013970262.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1998530606.000, 2002328377.000, 2006701183.000), stdev = 3268088.004
  CI (99.9%): [12013970262.000, 12013970262.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 81.94% complete, ETA 00:15:23
# Fork: 1 of 2
# Warmup Iteration   1: 44.948 ms/op
# Warmup Iteration   2: 25.874 ms/op
Iteration   1: 24.466 ms/op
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
                 wallNanos:                2000981503.000 #

Iteration   2: 24.458 ms/op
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
                 wallNanos:                2000160746.000 #

Iteration   3: 25.087 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     80.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2002787037.000 #


# Run progress: 82.64% complete, ETA 00:14:43
# Fork: 2 of 2
# Warmup Iteration   1: 35.149 ms/op
# Warmup Iteration   2: 26.596 ms/op
Iteration   1: 24.328 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     83.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2013733659.000 #

Iteration   2: 24.620 ms/op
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
                 wallNanos:                2013469635.000 #

Iteration   3: 24.065 ms/op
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
                 wallNanos:                2017136734.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  24.504 ±(99.9%) 0.956 ms/op [Average]
  (min, avg, max) = (24.065, 24.504, 25.087), stdev = 0.341
  CI (99.9%): [23.548, 25.460] (assumes normal distribution)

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
  493.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (80.000, 82.167, 84.000), stdev = 1.329
  CI (99.9%): [493.000, 493.000] (assumes normal distribution)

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
  12048269314.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (2000160746.000, 2008044885.667, 2017136734.000), stdev = 7538537.777
  CI (99.9%): [12048269314.000, 12048269314.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 83.33% complete, ETA 00:14:03
# Fork: 1 of 2
# Warmup Iteration   1: 0.053 ms/op
# Warmup Iteration   2: 0.042 ms/op
Iteration   1: 0.042 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47463.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1952532902.000 #

Iteration   2: 0.044 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     45493.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1954510599.000 #

Iteration   3: 0.042 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47167.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1954436951.000 #


# Run progress: 84.03% complete, ETA 00:13:23
# Fork: 2 of 2
# Warmup Iteration   1: 0.053 ms/op
# Warmup Iteration   2: 0.046 ms/op
Iteration   1: 0.044 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     45046.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1958802581.000 #

Iteration   2: 0.044 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     44959.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1959407602.000 #

Iteration   3: 0.045 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     44884.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1959162478.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.044 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.042, 0.044, 0.045), stdev = 0.001
  CI (99.9%): [0.041, 0.047] (assumes normal distribution)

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
  275012.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (44884.000, 45835.333, 47463.000), stdev = 1169.262
  CI (99.9%): [275012.000, 275012.000] (assumes normal distribution)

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
  11738853113.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1952532902.000, 1956475518.833, 1959407602.000), stdev = 2993091.240
  CI (99.9%): [11738853113.000, 11738853113.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 84.72% complete, ETA 00:12:44
# Fork: 1 of 2
# Warmup Iteration   1: 0.164 ms/op
# Warmup Iteration   2: 0.113 ms/op
Iteration   1: 0.112 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17908.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1923859396.000 #

Iteration   2: 0.115 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17378.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1924889946.000 #

Iteration   3: 0.116 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17271.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1926630801.000 #


# Run progress: 85.42% complete, ETA 00:12:05
# Fork: 2 of 2
# Warmup Iteration   1: 0.173 ms/op
# Warmup Iteration   2: 0.115 ms/op
Iteration   1: 0.115 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17325.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1925496832.000 #

Iteration   2: 0.115 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17464.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1926826663.000 #

Iteration   3: 0.116 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17307.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1929143200.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.115 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.112, 0.115, 0.116), stdev = 0.002
  CI (99.9%): [0.110, 0.119] (assumes normal distribution)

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
  104653.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (17271.000, 17442.167, 17908.000), stdev = 237.862
  CI (99.9%): [104653.000, 104653.000] (assumes normal distribution)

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
  11556846838.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1923859396.000, 1926141139.667, 1929143200.000), stdev = 1838969.757
  CI (99.9%): [11556846838.000, 11556846838.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 86.11% complete, ETA 00:11:27
# Fork: 1 of 2
# Warmup Iteration   1: 0.482 ms/op
# Warmup Iteration   2: 0.196 ms/op
Iteration   1: 0.188 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10667.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922952334.000 #

Iteration   2: 0.188 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10653.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1923844898.000 #

Iteration   3: 0.183 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10945.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1923530962.000 #


# Run progress: 86.81% complete, ETA 00:10:50
# Fork: 2 of 2
# Warmup Iteration   1: 0.309 ms/op
# Warmup Iteration   2: 0.185 ms/op
Iteration   1: 0.187 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10671.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922175528.000 #

Iteration   2: 0.184 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10879.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1921165217.000 #

Iteration   3: 0.183 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10937.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922528063.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.185 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.183, 0.185, 0.188), stdev = 0.002
  CI (99.9%): [0.179, 0.192] (assumes normal distribution)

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
  64752.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (10653.000, 10792.000, 10945.000), stdev = 142.541
  CI (99.9%): [64752.000, 64752.000] (assumes normal distribution)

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
  11536197002.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1921165217.000, 1922699500.333, 1923844898.000), stdev = 972126.771
  CI (99.9%): [11536197002.000, 11536197002.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 87.50% complete, ETA 00:10:12
# Fork: 1 of 2
# Warmup Iteration   1: 34538.824 ms/op
# Warmup Iteration   2: 32459.271 ms/op
Iteration   1: 33059.898 ms/op
Iteration   2: 32181.480 ms/op
Iteration   3: 32402.482 ms/op

# Run progress: 88.19% complete, ETA 00:09:56
# Fork: 2 of 2
# Warmup Iteration   1: 35299.884 ms/op
# Warmup Iteration   2: 33121.232 ms/op
Iteration   1: 33056.370 ms/op
Iteration   2: 33228.724 ms/op
Iteration   3: 32695.633 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  32770.765 ±(99.9%) 1165.293 ms/op [Average]
  (min, avg, max) = (32181.480, 32770.765, 33228.724), stdev = 415.555
  CI (99.9%): [31605.472, 33936.058] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 88.89% complete, ETA 00:09:37
# Fork: 1 of 2
# Warmup Iteration   1: 5630.172 ms/op
# Warmup Iteration   2: 3323.348 ms/op
Iteration   1: 5068.628 ms/op
Iteration   2: 2903.606 ms/op
Iteration   3: 3552.783 ms/op

# Run progress: 89.58% complete, ETA 00:09:21
# Fork: 2 of 2
# Warmup Iteration   1: 5473.327 ms/op
# Warmup Iteration   2: 3167.472 ms/op
Iteration   1: 4831.402 ms/op
Iteration   2: 2752.155 ms/op
Iteration   3: 3378.216 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  3747.798 ±(99.9%) 2746.779 ms/op [Average]
  (min, avg, max) = (2752.155, 3747.798, 5068.628), stdev = 979.528
  CI (99.9%): [1001.019, 6494.577] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 90.28% complete, ETA 00:09:02
# Fork: 1 of 2
# Warmup Iteration   1: 3099.305 ms/op
# Warmup Iteration   2: 1527.342 ms/op
Iteration   1: 1276.446 ms/op
Iteration   2: 1237.701 ms/op
Iteration   3: 1223.246 ms/op

# Run progress: 90.97% complete, ETA 00:08:20
# Fork: 2 of 2
# Warmup Iteration   1: 3089.511 ms/op
# Warmup Iteration   2: 1437.763 ms/op
Iteration   1: 1275.289 ms/op
Iteration   2: 1246.485 ms/op
Iteration   3: 1233.533 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1248.783 ±(99.9%) 62.460 ms/op [Average]
  (min, avg, max) = (1223.246, 1248.783, 1276.446), stdev = 22.274
  CI (99.9%): [1186.324, 1311.243] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 91.67% complete, ETA 00:07:40
# Fork: 1 of 2
# Warmup Iteration   1: Dec 03, 2026 4:27:53 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 4:27:53 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
2.996 ms/op
# Warmup Iteration   2: 2.353 ms/op
Iteration   1: 2.237 ms/op
Iteration   2: 2.141 ms/op
Iteration   3: 2.142 ms/op

# Run progress: 92.36% complete, ETA 00:06:59
# Fork: 2 of 2
# Warmup Iteration   1: Dec 03, 2026 4:28:04 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 4:28:04 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.182 ms/op
# Warmup Iteration   2: 2.213 ms/op
Iteration   1: 2.163 ms/op
Iteration   2: 2.262 ms/op
Iteration   3: 2.168 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  2.185 ±(99.9%) 0.144 ms/op [Average]
  (min, avg, max) = (2.141, 2.185, 2.262), stdev = 0.051
  CI (99.9%): [2.042, 2.329] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 93.06% complete, ETA 00:06:19
# Fork: 1 of 2
# Warmup Iteration   1: 13.439 ms/op
# Warmup Iteration   2: 11.974 ms/op
Iteration   1: 11.746 ms/op
Iteration   2: 11.877 ms/op
Iteration   3: 11.535 ms/op

# Run progress: 93.75% complete, ETA 00:05:39
# Fork: 2 of 2
# Warmup Iteration   1: 13.580 ms/op
# Warmup Iteration   2: 11.861 ms/op
Iteration   1: 11.716 ms/op
Iteration   2: 11.716 ms/op
Iteration   3: 11.505 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  11.683 ±(99.9%) 0.392 ms/op [Average]
  (min, avg, max) = (11.505, 11.683, 11.877), stdev = 0.140
  CI (99.9%): [11.291, 12.074] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 94.44% complete, ETA 00:05:00
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op

# Run progress: 95.14% complete, ETA 00:04:21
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

# Run progress: 95.83% complete, ETA 00:03:42
# Fork: 1 of 2
# Warmup Iteration   1: 45.692 ms/op
# Warmup Iteration   2: 38.086 ms/op
Iteration   1: 37.049 ms/op
Iteration   2: 36.974 ms/op
Iteration   3: 36.382 ms/op

# Run progress: 96.53% complete, ETA 00:03:04
# Fork: 2 of 2
# Warmup Iteration   1: 44.196 ms/op
# Warmup Iteration   2: 38.817 ms/op
Iteration   1: 38.142 ms/op
Iteration   2: 38.365 ms/op
Iteration   3: 37.153 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  37.344 ±(99.9%) 2.123 ms/op [Average]
  (min, avg, max) = (36.382, 37.344, 38.365), stdev = 0.757
  CI (99.9%): [35.221, 39.467] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 97.22% complete, ETA 00:02:27
# Fork: 1 of 2
# Warmup Iteration   1: 8.041 ms/op
# Warmup Iteration   2: 6.499 ms/op
Iteration   1: 6.223 ms/op
Iteration   2: 6.159 ms/op
Iteration   3: 6.103 ms/op

# Run progress: 97.92% complete, ETA 00:01:49
# Fork: 2 of 2
# Warmup Iteration   1: 7.664 ms/op
# Warmup Iteration   2: 6.520 ms/op
Iteration   1: 6.242 ms/op
Iteration   2: 6.032 ms/op
Iteration   3: 6.065 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  6.137 ±(99.9%) 0.239 ms/op [Average]
  (min, avg, max) = (6.032, 6.137, 6.242), stdev = 0.085
  CI (99.9%): [5.899, 6.376] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 98.61% complete, ETA 00:01:12
# Fork: 1 of 2
# Warmup Iteration   1: 16.362 ms/op
# Warmup Iteration   2: 14.681 ms/op
Iteration   1: 14.747 ms/op
Iteration   2: 14.986 ms/op
Iteration   3: 14.660 ms/op

# Run progress: 99.31% complete, ETA 00:00:36
# Fork: 2 of 2
# Warmup Iteration   1: 16.800 ms/op
# Warmup Iteration   2: 14.620 ms/op
Iteration   1: 14.881 ms/op
Iteration   2: 14.774 ms/op
Iteration   3: 14.811 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  14.810 ±(99.9%) 0.317 ms/op [Average]
  (min, avg, max) = (14.660, 14.810, 14.986), stdev = 0.113
  CI (99.9%): [14.493, 15.126] (assumes normal distribution)


# Run complete. Total time: 01:26:34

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
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           11.952 ±    0.585  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.728 ±    0.021  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            4.985 ±    0.145  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            5.170 ±    0.423  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            8.454 ±    0.421  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          272.603 ±   22.414  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          327.443 ±   63.962  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          316.307 ±   12.544  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          677.690 ±   27.212  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.063 ±    0.004  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            4.677 ±    0.221  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.350 ±    0.018  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.897 ±    0.057  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           13.499 ±    9.156  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          662.090 ±   27.958  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          341.225 ±   16.631  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          346.546 ±   20.266  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          316.102 ±   21.467  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          506.689 ±  101.723  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          330.193 ±    4.679  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          263.125 ±   20.131  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6         2077.221 ±   42.372  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          798.961 ±   44.650  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          777.853 ±   44.833  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          705.201 ±   12.007  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6         3201.511 ±  876.940  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          819.927 ±   43.409  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          725.846 ±   47.053  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6         1143.758 ±   40.410  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6         1335.751 ±   51.466  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6         1363.112 ±   46.763  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6         1646.714 ±   90.060  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          171.448 ±   33.217  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           59.252 ±    7.585  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6         1347.570 ±   45.640  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6        50678.697 ± 1029.865  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6        49566.413 ± 1018.742  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6        50493.348 ± 5643.465  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          485.590 ±  101.114  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6        45904.624 ± 1826.746  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6        93767.267 ± 6751.284  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          133.263 ±    4.072  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          167.615 ±   10.070  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          170.321 ±   12.303  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          139.132 ±    4.003  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          256.035 ±   64.599  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          163.950 ±    7.014  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          128.535 ±    6.527  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            5.820 ±    0.550  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           13.767 ±    0.745  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            2.870 ±    0.139  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           11.849 ±    0.464  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           24.046 ±    2.360  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.042 ±    0.004  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.112 ±    0.005  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.184 ±    0.010  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            2.993 ±    0.158  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         4016.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11992690848.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           12.231 ±    0.402  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          985.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  12013970262.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           24.504 ±    0.956  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          493.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12048269314.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.044 ±    0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       275012.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11738853113.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.115 ±    0.004  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6       104653.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11556846838.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.185 ±    0.007  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        64752.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11536197002.000                 #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6        32770.765 ± 1165.293  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         3747.798 ± 2746.779  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1248.783 ±   62.460  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            2.185 ±    0.144  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           11.683 ±    0.392  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻³             ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           37.344 ±    2.123  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            6.137 ±    0.239  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           14.810 ±    0.317  ms/op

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
# Warmup Iteration   1: 33459.966 ms/op
Iteration   1: 30974.264 ms/op
Iteration   2: 30501.332 ms/op
Iteration   3: 31061.378 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  30845.658 ±(99.9%) 5497.924 ms/op [Average]
  (min, avg, max) = (30501.332, 30845.658, 31061.378), stdev = 301.360
  CI (99.9%): [25347.734, 36343.582] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:12:37
# Fork: 1 of 1
# Warmup Iteration   1: 118410.116 ms/op
Iteration   1: 119854.081 ms/op
Iteration   2: 116201.624 ms/op
Iteration   3: 111424.652 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  115826.786 ±(99.9%) 77119.812 ms/op [Average]
  (min, avg, max) = (111424.652, 115826.786, 119854.081), stdev = 4227.197
  CI (99.9%): [38706.973, 192946.598] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:24:40
# Fork: 1 of 1
# Warmup Iteration   1: 13283.039 ms/op
Iteration   1: 10474.241 ms/op
Iteration   2: 9677.225 ms/op
Iteration   3: 9347.995 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  9833.154 ±(99.9%) 10564.726 ms/op [Average]
  (min, avg, max) = (9347.995, 9833.154, 10474.241), stdev = 579.088
  CI (99.9%): [≈ 0, 20397.880] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:14:08
# Fork: 1 of 1
# Warmup Iteration   1: 13170.654 ms/op
Iteration   1: 10173.890 ms/op
Iteration   2: 10315.043 ms/op
Iteration   3: 10330.474 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  10273.136 ±(99.9%) 1574.348 ms/op [Average]
  (min, avg, max) = (10173.890, 10273.136, 10330.474), stdev = 86.295
  CI (99.9%): [8698.788, 11847.484] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:08:30
# Fork: 1 of 1
# Warmup Iteration   1: 13572.811 ms/op
Iteration   1: 11063.644 ms/op
Iteration   2: 10915.372 ms/op
Iteration   3: 10894.721 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  10957.912 ±(99.9%) 1681.103 ms/op [Average]
  (min, avg, max) = (10894.721, 10957.912, 11063.644), stdev = 92.147
  CI (99.9%): [9276.809, 12639.016] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:04:51
# Fork: 1 of 1
# Warmup Iteration   1: 19661.581 ms/op
Iteration   1: 16687.211 ms/op
Iteration   2: 17544.385 ms/op
Iteration   3: 17494.218 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  17241.938 ±(99.9%) 8776.366 ms/op [Average]
  (min, avg, max) = (16687.211, 17241.938, 17544.385), stdev = 481.062
  CI (99.9%): [8465.572, 26018.304] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:02:13
# Fork: 1 of 1
# Warmup Iteration   1: 45378.500 ms/op
Iteration   1: 43285.151 ms/op
Iteration   2: 42812.363 ms/op
Iteration   3: 42149.887 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  42749.134 ±(99.9%) 10403.796 ms/op [Average]
  (min, avg, max) = (42149.887, 42749.134, 43285.151), stdev = 570.267
  CI (99.9%): [32345.338, 53152.930] (assumes normal distribution)


# Run complete. Total time: 00:16:13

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   30845.658 ±  5497.924  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  115826.786 ± 77119.812  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3    9833.154 ± 10564.726  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   10273.136 ±  1574.348  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   10957.912 ±  1681.103  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   17241.938 ±  8776.366  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   42749.134 ± 10403.796  ms/op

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
[INFO] Total time:  1.559 s
[INFO] Finished at: 2026-12-03T16:46:22Z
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
[INFO] Total time:  7.868 s
[INFO] Finished at: 2026-12-03T16:46:30Z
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
# Warmup Iteration   1: 15.422 ms/op
# Warmup Iteration   2: 12.197 ms/op
Iteration   1: 12.214 ms/op
Iteration   2: 11.957 ms/op
Iteration   3: 11.926 ms/op

# Run progress: 0.69% complete, ETA 00:27:22
# Fork: 2 of 2
# Warmup Iteration   1: 15.194 ms/op
# Warmup Iteration   2: 12.774 ms/op
Iteration   1: 12.280 ms/op
Iteration   2: 12.444 ms/op
Iteration   3: 12.040 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  12.143 ±(99.9%) 0.570 ms/op [Average]
  (min, avg, max) = (11.926, 12.143, 12.444), stdev = 0.203
  CI (99.9%): [11.574, 12.713] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 1.39% complete, ETA 00:27:03
# Fork: 1 of 2
# Warmup Iteration   1: 1.137 ms/op
# Warmup Iteration   2: 0.749 ms/op
Iteration   1: 0.729 ms/op
Iteration   2: 0.713 ms/op
Iteration   3: 0.708 ms/op

# Run progress: 2.08% complete, ETA 00:26:52
# Fork: 2 of 2
# Warmup Iteration   1: 0.916 ms/op
# Warmup Iteration   2: 0.736 ms/op
Iteration   1: 0.709 ms/op
Iteration   2: 0.699 ms/op
Iteration   3: 0.708 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  0.711 ±(99.9%) 0.028 ms/op [Average]
  (min, avg, max) = (0.699, 0.711, 0.729), stdev = 0.010
  CI (99.9%): [0.683, 0.739] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 2.78% complete, ETA 00:26:36
# Fork: 1 of 2
# Warmup Iteration   1: 7.415 ms/op
# Warmup Iteration   2: 4.833 ms/op
Iteration   1: 4.719 ms/op
Iteration   2: 4.755 ms/op
Iteration   3: 4.763 ms/op

# Run progress: 3.47% complete, ETA 00:26:22
# Fork: 2 of 2
# Warmup Iteration   1: 6.680 ms/op
# Warmup Iteration   2: 4.959 ms/op
Iteration   1: 4.880 ms/op
Iteration   2: 4.842 ms/op
Iteration   3: 4.768 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  4.788 ±(99.9%) 0.170 ms/op [Average]
  (min, avg, max) = (4.719, 4.788, 4.880), stdev = 0.060
  CI (99.9%): [4.618, 4.958] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 4.17% complete, ETA 00:26:07
# Fork: 1 of 2
# Warmup Iteration   1: 7.682 ms/op
# Warmup Iteration   2: 5.066 ms/op
Iteration   1: 4.970 ms/op
Iteration   2: 4.893 ms/op
Iteration   3: 4.892 ms/op

# Run progress: 4.86% complete, ETA 00:25:55
# Fork: 2 of 2
# Warmup Iteration   1: 6.610 ms/op
# Warmup Iteration   2: 5.024 ms/op
Iteration   1: 4.936 ms/op
Iteration   2: 4.882 ms/op
Iteration   3: 4.790 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  4.894 ±(99.9%) 0.171 ms/op [Average]
  (min, avg, max) = (4.790, 4.894, 4.970), stdev = 0.061
  CI (99.9%): [4.723, 5.065] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 5.56% complete, ETA 00:25:42
# Fork: 1 of 2
# Warmup Iteration   1: 11.147 ms/op
# Warmup Iteration   2: 8.163 ms/op
Iteration   1: 8.184 ms/op
Iteration   2: 8.121 ms/op
Iteration   3: 8.201 ms/op

# Run progress: 6.25% complete, ETA 00:25:30
# Fork: 2 of 2
# Warmup Iteration   1: 11.568 ms/op
# Warmup Iteration   2: 8.271 ms/op
Iteration   1: 8.100 ms/op
Iteration   2: 8.261 ms/op
Iteration   3: 8.228 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  8.182 ±(99.9%) 0.174 ms/op [Average]
  (min, avg, max) = (8.100, 8.182, 8.261), stdev = 0.062
  CI (99.9%): [8.009, 8.356] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 6.94% complete, ETA 00:25:18
# Fork: 1 of 2
# Warmup Iteration   1: 560.758 ms/op
# Warmup Iteration   2: 277.509 ms/op
Iteration   1: 263.848 ms/op
Iteration   2: 257.234 ms/op
Iteration   3: 254.312 ms/op

# Run progress: 7.64% complete, ETA 00:25:01
# Fork: 2 of 2
# Warmup Iteration   1: 562.492 ms/op
# Warmup Iteration   2: 279.202 ms/op
Iteration   1: 272.107 ms/op
Iteration   2: 261.180 ms/op
Iteration   3: 257.312 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  260.999 ±(99.9%) 17.913 ms/op [Average]
  (min, avg, max) = (254.312, 260.999, 272.107), stdev = 6.388
  CI (99.9%): [243.086, 278.912] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 8.33% complete, ETA 00:24:47
# Fork: 1 of 2
# Warmup Iteration   1: 1211.767 ms/op
# Warmup Iteration   2: 535.793 ms/op
Iteration   1: 522.561 ms/op
Iteration   2: 505.265 ms/op
Iteration   3: 505.447 ms/op

# Run progress: 9.03% complete, ETA 00:24:32
# Fork: 2 of 2
# Warmup Iteration   1: 1098.658 ms/op
# Warmup Iteration   2: 579.240 ms/op
Iteration   1: 543.883 ms/op
Iteration   2: 507.995 ms/op
Iteration   3: 504.113 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  514.877 ±(99.9%) 44.248 ms/op [Average]
  (min, avg, max) = (504.113, 514.877, 543.883), stdev = 15.779
  CI (99.9%): [470.630, 559.125] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 9.72% complete, ETA 00:24:22
# Fork: 1 of 2
# Warmup Iteration   1: 522.381 ms/op
# Warmup Iteration   2: 306.801 ms/op
Iteration   1: 295.791 ms/op
Iteration   2: 291.034 ms/op
Iteration   3: 295.831 ms/op

# Run progress: 10.42% complete, ETA 00:24:05
# Fork: 2 of 2
# Warmup Iteration   1: 527.396 ms/op
# Warmup Iteration   2: 302.480 ms/op
Iteration   1: 291.895 ms/op
Iteration   2: 294.830 ms/op
Iteration   3: 295.507 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  294.148 ±(99.9%) 5.964 ms/op [Average]
  (min, avg, max) = (291.034, 294.148, 295.831), stdev = 2.127
  CI (99.9%): [288.184, 300.112] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 11.11% complete, ETA 00:23:49
# Fork: 1 of 2
# Warmup Iteration   1: 1123.054 ms/op
# Warmup Iteration   2: 678.940 ms/op
Iteration   1: 673.798 ms/op
Iteration   2: 672.479 ms/op
Iteration   3: 650.266 ms/op

# Run progress: 11.81% complete, ETA 00:23:37
# Fork: 2 of 2
# Warmup Iteration   1: 1080.677 ms/op
# Warmup Iteration   2: 669.862 ms/op
Iteration   1: 644.107 ms/op
Iteration   2: 639.289 ms/op
Iteration   3: 643.554 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  653.915 ±(99.9%) 42.909 ms/op [Average]
  (min, avg, max) = (639.289, 653.915, 673.798), stdev = 15.302
  CI (99.9%): [611.006, 696.824] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 12.50% complete, ETA 00:23:32
# Fork: 1 of 2
# Warmup Iteration   1: 0.078 ms/op
# Warmup Iteration   2: 0.126 ms/op
Iteration   1: 0.063 ms/op
Iteration   2: 0.063 ms/op
Iteration   3: 0.064 ms/op

# Run progress: 13.19% complete, ETA 00:23:14
# Fork: 2 of 2
# Warmup Iteration   1: 0.087 ms/op
# Warmup Iteration   2: 0.066 ms/op
Iteration   1: 0.066 ms/op
Iteration   2: 0.065 ms/op
Iteration   3: 0.064 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.064 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.063, 0.064, 0.066), stdev = 0.001
  CI (99.9%): [0.061, 0.067] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 13.89% complete, ETA 00:22:57
# Fork: 1 of 2
# Warmup Iteration   1: 5.877 ms/op
# Warmup Iteration   2: 4.804 ms/op
Iteration   1: 4.697 ms/op
Iteration   2: 4.631 ms/op
Iteration   3: 4.607 ms/op

# Run progress: 14.58% complete, ETA 00:22:41
# Fork: 2 of 2
# Warmup Iteration   1: 5.690 ms/op
# Warmup Iteration   2: 4.663 ms/op
Iteration   1: 4.618 ms/op
Iteration   2: 4.628 ms/op
Iteration   3: 4.636 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  4.636 ±(99.9%) 0.089 ms/op [Average]
  (min, avg, max) = (4.607, 4.636, 4.697), stdev = 0.032
  CI (99.9%): [4.547, 4.725] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 15.28% complete, ETA 00:22:25
# Fork: 1 of 2
# Warmup Iteration   1: 0.419 ms/op
# Warmup Iteration   2: 0.344 ms/op
Iteration   1: 0.333 ms/op
Iteration   2: 0.324 ms/op
Iteration   3: 0.329 ms/op

# Run progress: 15.97% complete, ETA 00:22:10
# Fork: 2 of 2
# Warmup Iteration   1: 0.416 ms/op
# Warmup Iteration   2: 0.333 ms/op
Iteration   1: 0.341 ms/op
Iteration   2: 0.337 ms/op
Iteration   3: 0.356 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.337 ±(99.9%) 0.032 ms/op [Average]
  (min, avg, max) = (0.324, 0.337, 0.356), stdev = 0.011
  CI (99.9%): [0.305, 0.369] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 16.67% complete, ETA 00:21:55
# Fork: 1 of 2
# Warmup Iteration   1: 1.107 ms/op
# Warmup Iteration   2: 0.857 ms/op
Iteration   1: 0.884 ms/op
Iteration   2: 0.850 ms/op
Iteration   3: 0.842 ms/op

# Run progress: 17.36% complete, ETA 00:21:40
# Fork: 2 of 2
# Warmup Iteration   1: 1.096 ms/op
# Warmup Iteration   2: 0.855 ms/op
Iteration   1: 0.849 ms/op
Iteration   2: 0.859 ms/op
Iteration   3: 0.848 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  0.855 ±(99.9%) 0.041 ms/op [Average]
  (min, avg, max) = (0.842, 0.855, 0.884), stdev = 0.015
  CI (99.9%): [0.814, 0.897] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 18.06% complete, ETA 00:21:26
# Fork: 1 of 2
# Warmup Iteration   1: 41.928 ms/op
# Warmup Iteration   2: 16.176 ms/op
Iteration   1: 13.602 ms/op
Iteration   2: 11.448 ms/op
Iteration   3: 11.736 ms/op

# Run progress: 18.75% complete, ETA 00:21:12
# Fork: 2 of 2
# Warmup Iteration   1: 59.198 ms/op
# Warmup Iteration   2: 24.852 ms/op
Iteration   1: 14.517 ms/op
Iteration   2: 11.669 ms/op
Iteration   3: 11.520 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  12.415 ±(99.9%) 3.674 ms/op [Average]
  (min, avg, max) = (11.448, 12.415, 14.517), stdev = 1.310
  CI (99.9%): [8.742, 16.089] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 19.44% complete, ETA 00:20:58
# Fork: 1 of 2
# Warmup Iteration   1: 501.315 ms/op
# Warmup Iteration   2: 171.374 ms/op
Iteration   1: 152.453 ms/op
Iteration   2: 146.365 ms/op
Iteration   3: 138.500 ms/op

# Run progress: 20.14% complete, ETA 00:20:46
# Fork: 2 of 2
# Warmup Iteration   1: 547.546 ms/op
# Warmup Iteration   2: 167.077 ms/op
Iteration   1: 158.115 ms/op
Iteration   2: 143.599 ms/op
Iteration   3: 138.831 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  146.311 ±(99.9%) 21.771 ms/op [Average]
  (min, avg, max) = (138.500, 146.311, 158.115), stdev = 7.764
  CI (99.9%): [124.540, 168.081] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 20.83% complete, ETA 00:20:35
# Fork: 1 of 2
# Warmup Iteration   1: 1007.688 ms/op
# Warmup Iteration   2: 303.836 ms/op
Iteration   1: 250.964 ms/op
Iteration   2: 246.716 ms/op
Iteration   3: 242.605 ms/op

# Run progress: 21.53% complete, ETA 00:20:24
# Fork: 2 of 2
# Warmup Iteration   1: 1006.044 ms/op
# Warmup Iteration   2: 301.371 ms/op
Iteration   1: 260.600 ms/op
Iteration   2: 265.990 ms/op
Iteration   3: 234.799 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  250.279 ±(99.9%) 32.340 ms/op [Average]
  (min, avg, max) = (234.799, 250.279, 265.990), stdev = 11.533
  CI (99.9%): [217.939, 282.619] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 22.22% complete, ETA 00:20:13
# Fork: 1 of 2
# Warmup Iteration   1: 1052.209 ms/op
# Warmup Iteration   2: 294.480 ms/op
Iteration   1: 241.292 ms/op
Iteration   2: 241.024 ms/op
Iteration   3: 235.850 ms/op

# Run progress: 22.92% complete, ETA 00:20:02
# Fork: 2 of 2
# Warmup Iteration   1: 790.415 ms/op
# Warmup Iteration   2: 269.044 ms/op
Iteration   1: 258.669 ms/op
Iteration   2: 240.065 ms/op
Iteration   3: 238.838 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  242.623 ±(99.9%) 22.731 ms/op [Average]
  (min, avg, max) = (235.850, 242.623, 258.669), stdev = 8.106
  CI (99.9%): [219.892, 265.354] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 23.61% complete, ETA 00:19:52
# Fork: 1 of 2
# Warmup Iteration   1: 709.388 ms/op
# Warmup Iteration   2: 240.615 ms/op
Iteration   1: 211.630 ms/op
Iteration   2: 208.581 ms/op
Iteration   3: 199.381 ms/op

# Run progress: 24.31% complete, ETA 00:19:41
# Fork: 2 of 2
# Warmup Iteration   1: 766.349 ms/op
# Warmup Iteration   2: 246.142 ms/op
Iteration   1: 215.090 ms/op
Iteration   2: 213.212 ms/op
Iteration   3: 204.444 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  208.723 ±(99.9%) 16.578 ms/op [Average]
  (min, avg, max) = (199.381, 208.723, 215.090), stdev = 5.912
  CI (99.9%): [192.145, 225.301] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 25.00% complete, ETA 00:19:31
# Fork: 1 of 2
# Warmup Iteration   1: 1141.019 ms/op
# Warmup Iteration   2: 433.243 ms/op
Iteration   1: 383.656 ms/op
Iteration   2: 334.614 ms/op
Iteration   3: 314.205 ms/op

# Run progress: 25.69% complete, ETA 00:19:21
# Fork: 2 of 2
# Warmup Iteration   1: 1231.204 ms/op
# Warmup Iteration   2: 433.124 ms/op
Iteration   1: 360.825 ms/op
Iteration   2: 352.958 ms/op
Iteration   3: 326.968 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  345.537 ±(99.9%) 70.804 ms/op [Average]
  (min, avg, max) = (314.205, 345.537, 383.656), stdev = 25.249
  CI (99.9%): [274.733, 416.342] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 26.39% complete, ETA 00:19:12
# Fork: 1 of 2
# Warmup Iteration   1: 1050.241 ms/op
# Warmup Iteration   2: 313.480 ms/op
Iteration   1: 264.689 ms/op
Iteration   2: 255.163 ms/op
Iteration   3: 240.138 ms/op

# Run progress: 27.08% complete, ETA 00:19:01
# Fork: 2 of 2
# Warmup Iteration   1: 1025.561 ms/op
# Warmup Iteration   2: 295.283 ms/op
Iteration   1: 256.450 ms/op
Iteration   2: 252.464 ms/op
Iteration   3: 240.675 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  251.596 ±(99.9%) 26.868 ms/op [Average]
  (min, avg, max) = (240.138, 251.596, 264.689), stdev = 9.581
  CI (99.9%): [224.728, 278.464] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 27.78% complete, ETA 00:18:49
# Fork: 1 of 2
# Warmup Iteration   1: 745.540 ms/op
# Warmup Iteration   2: 230.247 ms/op
Iteration   1: 204.173 ms/op
Iteration   2: 196.165 ms/op
Iteration   3: 195.305 ms/op

# Run progress: 28.47% complete, ETA 00:18:39
# Fork: 2 of 2
# Warmup Iteration   1: 741.704 ms/op
# Warmup Iteration   2: 227.202 ms/op
Iteration   1: 206.773 ms/op
Iteration   2: 199.223 ms/op
Iteration   3: 194.989 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  199.438 ±(99.9%) 13.957 ms/op [Average]
  (min, avg, max) = (194.989, 199.438, 206.773), stdev = 4.977
  CI (99.9%): [185.481, 213.395] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 29.17% complete, ETA 00:18:28
# Fork: 1 of 2
# Warmup Iteration   1: 2005.729 ms/op
# Warmup Iteration   2: 721.089 ms/op
Iteration   1: 531.462 ms/op
Iteration   2: 497.705 ms/op
Iteration   3: 481.705 ms/op

# Run progress: 29.86% complete, ETA 00:18:18
# Fork: 2 of 2
# Warmup Iteration   1: 1300.091 ms/op
# Warmup Iteration   2: 566.349 ms/op
Iteration   1: 489.098 ms/op
Iteration   2: 485.503 ms/op
Iteration   3: 479.942 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  494.236 ±(99.9%) 54.112 ms/op [Average]
  (min, avg, max) = (479.942, 494.236, 531.462), stdev = 19.297
  CI (99.9%): [440.124, 548.347] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 30.56% complete, ETA 00:18:11
# Fork: 1 of 2
# Warmup Iteration   1: 2141.414 ms/op
# Warmup Iteration   2: 727.953 ms/op
Iteration   1: 631.948 ms/op
Iteration   2: 616.920 ms/op
Iteration   3: 620.051 ms/op

# Run progress: 31.25% complete, ETA 00:18:02
# Fork: 2 of 2
# Warmup Iteration   1: 1344.952 ms/op
# Warmup Iteration   2: 666.257 ms/op
Iteration   1: 632.984 ms/op
Iteration   2: 614.691 ms/op
Iteration   3: 605.100 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  620.282 ±(99.9%) 29.955 ms/op [Average]
  (min, avg, max) = (605.100, 620.282, 632.984), stdev = 10.682
  CI (99.9%): [590.327, 650.237] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 31.94% complete, ETA 00:17:56
# Fork: 1 of 2
# Warmup Iteration   1: 1373.384 ms/op
# Warmup Iteration   2: 706.172 ms/op
Iteration   1: 636.986 ms/op
Iteration   2: 614.133 ms/op
Iteration   3: 633.070 ms/op

# Run progress: 32.64% complete, ETA 00:17:48
# Fork: 2 of 2
# Warmup Iteration   1: 2190.978 ms/op
# Warmup Iteration   2: 731.840 ms/op
Iteration   1: 651.281 ms/op
Iteration   2: 610.112 ms/op
Iteration   3: 607.049 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  625.438 ±(99.9%) 49.537 ms/op [Average]
  (min, avg, max) = (607.049, 625.438, 651.281), stdev = 17.665
  CI (99.9%): [575.902, 674.975] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 33.33% complete, ETA 00:17:39
# Fork: 1 of 2
# Warmup Iteration   1: 2008.967 ms/op
# Warmup Iteration   2: 700.485 ms/op
Iteration   1: 579.566 ms/op
Iteration   2: 562.424 ms/op
Iteration   3: 576.378 ms/op

# Run progress: 34.03% complete, ETA 00:17:29
# Fork: 2 of 2
# Warmup Iteration   1: 2142.949 ms/op
# Warmup Iteration   2: 742.195 ms/op
Iteration   1: 594.468 ms/op
Iteration   2: 575.974 ms/op
Iteration   3: 560.758 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  574.928 ±(99.9%) 34.656 ms/op [Average]
  (min, avg, max) = (560.758, 574.928, 594.468), stdev = 12.359
  CI (99.9%): [540.272, 609.584] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 2374.431 ms/op
# Warmup Iteration   2: 889.902 ms/op
Iteration   1: 717.958 ms/op
Iteration   2: 678.035 ms/op
Iteration   3: 676.619 ms/op

# Run progress: 35.42% complete, ETA 00:17:08
# Fork: 2 of 2
# Warmup Iteration   1: 2229.349 ms/op
# Warmup Iteration   2: 901.475 ms/op
Iteration   1: 828.358 ms/op
Iteration   2: 696.688 ms/op
Iteration   3: 687.143 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  714.133 ±(99.9%) 162.571 ms/op [Average]
  (min, avg, max) = (676.619, 714.133, 828.358), stdev = 57.974
  CI (99.9%): [551.562, 876.704] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 36.11% complete, ETA 00:16:59
# Fork: 1 of 2
# Warmup Iteration   1: 2367.526 ms/op
# Warmup Iteration   2: 809.509 ms/op
Iteration   1: 687.585 ms/op
Iteration   2: 662.514 ms/op
Iteration   3: 638.662 ms/op

# Run progress: 36.81% complete, ETA 00:16:50
# Fork: 2 of 2
# Warmup Iteration   1: 2218.946 ms/op
# Warmup Iteration   2: 779.803 ms/op
Iteration   1: 647.091 ms/op
Iteration   2: 636.799 ms/op
Iteration   3: 624.202 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  649.475 ±(99.9%) 63.258 ms/op [Average]
  (min, avg, max) = (624.202, 649.475, 687.585), stdev = 22.558
  CI (99.9%): [586.217, 712.733] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 37.50% complete, ETA 00:16:41
# Fork: 1 of 2
# Warmup Iteration   1: 1386.722 ms/op
# Warmup Iteration   2: 629.978 ms/op
Iteration   1: 614.614 ms/op
Iteration   2: 584.581 ms/op
Iteration   3: 593.503 ms/op

# Run progress: 38.19% complete, ETA 00:16:32
# Fork: 2 of 2
# Warmup Iteration   1: 1430.448 ms/op
# Warmup Iteration   2: 660.471 ms/op
Iteration   1: 594.927 ms/op
Iteration   2: 592.397 ms/op
Iteration   3: 596.127 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  596.025 ±(99.9%) 27.965 ms/op [Average]
  (min, avg, max) = (584.581, 596.025, 614.614), stdev = 9.973
  CI (99.9%): [568.060, 623.990] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 38.89% complete, ETA 00:16:24
# Fork: 1 of 2
# Warmup Iteration   1: 255.415 ms/op
# Warmup Iteration   2: 67.833 ms/op
Iteration   1: 58.553 ms/op
Iteration   2: 53.361 ms/op
Iteration   3: 53.457 ms/op

# Run progress: 39.58% complete, ETA 00:16:11
# Fork: 2 of 2
# Warmup Iteration   1: 290.526 ms/op
# Warmup Iteration   2: 76.556 ms/op
Iteration   1: 58.875 ms/op
Iteration   2: 53.695 ms/op
Iteration   3: 51.220 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  54.860 ±(99.9%) 8.741 ms/op [Average]
  (min, avg, max) = (51.220, 54.860, 58.875), stdev = 3.117
  CI (99.9%): [46.120, 63.601] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 40.28% complete, ETA 00:15:59
# Fork: 1 of 2
# Warmup Iteration   1: 713.343 ms/op
# Warmup Iteration   2: 210.741 ms/op
Iteration   1: 191.548 ms/op
Iteration   2: 181.499 ms/op
Iteration   3: 189.833 ms/op

# Run progress: 40.97% complete, ETA 00:15:48
# Fork: 2 of 2
# Warmup Iteration   1: 1010.692 ms/op
# Warmup Iteration   2: 240.924 ms/op
Iteration   1: 193.633 ms/op
Iteration   2: 189.076 ms/op
Iteration   3: 181.609 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  187.866 ±(99.9%) 14.400 ms/op [Average]
  (min, avg, max) = (181.499, 187.866, 193.633), stdev = 5.135
  CI (99.9%): [173.466, 202.266] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 41.67% complete, ETA 00:15:37
# Fork: 1 of 2
# Warmup Iteration   1: 680.948 ms/op
# Warmup Iteration   2: 261.569 ms/op
Iteration   1: 187.913 ms/op
Iteration   2: 180.920 ms/op
Iteration   3: 184.194 ms/op

# Run progress: 42.36% complete, ETA 00:15:25
# Fork: 2 of 2
# Warmup Iteration   1: 718.387 ms/op
# Warmup Iteration   2: 236.012 ms/op
Iteration   1: 198.512 ms/op
Iteration   2: 186.692 ms/op
Iteration   3: 195.496 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  188.955 ±(99.9%) 18.917 ms/op [Average]
  (min, avg, max) = (180.920, 188.955, 198.512), stdev = 6.746
  CI (99.9%): [170.037, 207.872] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 43.06% complete, ETA 00:15:14
# Fork: 1 of 2
# Warmup Iteration   1: 344.429 ms/op
# Warmup Iteration   2: 114.018 ms/op
Iteration   1: 91.360 ms/op
Iteration   2: 92.838 ms/op
Iteration   3: 93.435 ms/op

# Run progress: 43.75% complete, ETA 00:15:02
# Fork: 2 of 2
# Warmup Iteration   1: 308.287 ms/op
# Warmup Iteration   2: 105.970 ms/op
Iteration   1: 94.899 ms/op
Iteration   2: 95.452 ms/op
Iteration   3: 93.258 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  93.540 ±(99.9%) 4.129 ms/op [Average]
  (min, avg, max) = (91.360, 93.540, 95.452), stdev = 1.472
  CI (99.9%): [89.411, 97.669] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 44.44% complete, ETA 00:14:50
# Fork: 1 of 2
# Warmup Iteration   1: 100.700 ms/op
# Warmup Iteration   2: 29.660 ms/op
Iteration   1: 24.587 ms/op
Iteration   2: 22.909 ms/op
Iteration   3: 21.053 ms/op

# Run progress: 45.14% complete, ETA 00:14:38
# Fork: 2 of 2
# Warmup Iteration   1: 80.380 ms/op
# Warmup Iteration   2: 20.952 ms/op
Iteration   1: 20.610 ms/op
Iteration   2: 20.838 ms/op
Iteration   3: 17.632 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  21.271 ±(99.9%) 6.587 ms/op [Average]
  (min, avg, max) = (17.632, 21.271, 24.587), stdev = 2.349
  CI (99.9%): [14.684, 27.859] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 45.83% complete, ETA 00:14:26
# Fork: 1 of 2
# Warmup Iteration   1: 145.153 ms/op
# Warmup Iteration   2: 39.450 ms/op
Iteration   1: 31.120 ms/op
Iteration   2: 28.759 ms/op
Iteration   3: 26.779 ms/op

# Run progress: 46.53% complete, ETA 00:14:14
# Fork: 2 of 2
# Warmup Iteration   1: 184.990 ms/op
# Warmup Iteration   2: 43.046 ms/op
Iteration   1: 32.430 ms/op
Iteration   2: 29.163 ms/op
Iteration   3: 27.145 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  29.233 ±(99.9%) 6.194 ms/op [Average]
  (min, avg, max) = (26.779, 29.233, 32.430), stdev = 2.209
  CI (99.9%): [23.039, 35.426] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 47.22% complete, ETA 00:14:02
# Fork: 1 of 2
# Warmup Iteration   1: 81.146 ms/op
# Warmup Iteration   2: 24.953 ms/op
Iteration   1: 21.106 ms/op
Iteration   2: 20.972 ms/op
Iteration   3: 18.360 ms/op

# Run progress: 47.92% complete, ETA 00:13:50
# Fork: 2 of 2
# Warmup Iteration   1: 88.008 ms/op
# Warmup Iteration   2: 27.529 ms/op
Iteration   1: 25.202 ms/op
Iteration   2: 17.895 ms/op
Iteration   3: 16.155 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  19.948 ±(99.9%) 8.966 ms/op [Average]
  (min, avg, max) = (16.155, 19.948, 25.202), stdev = 3.197
  CI (99.9%): [10.982, 28.914] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 48.61% complete, ETA 00:13:38
# Fork: 1 of 2
# Warmup Iteration   1: 571.454 ms/op
# Warmup Iteration   2: 187.752 ms/op
Iteration   1: 168.838 ms/op
Iteration   2: 165.442 ms/op
Iteration   3: 172.193 ms/op

# Run progress: 49.31% complete, ETA 00:13:27
# Fork: 2 of 2
# Warmup Iteration   1: 670.740 ms/op
# Warmup Iteration   2: 187.997 ms/op
Iteration   1: 163.884 ms/op
Iteration   2: 166.386 ms/op
Iteration   3: 177.480 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  169.037 ±(99.9%) 14.177 ms/op [Average]
  (min, avg, max) = (163.884, 169.037, 177.480), stdev = 5.056
  CI (99.9%): [154.860, 183.214] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 50.00% complete, ETA 00:13:16
# Fork: 1 of 2
# Warmup Iteration   1: 1095.728 ms/op
# Warmup Iteration   2: 342.172 ms/op
Iteration   1: 274.681 ms/op
Iteration   2: 262.677 ms/op
Iteration   3: 262.684 ms/op

# Run progress: 50.69% complete, ETA 00:13:05
# Fork: 2 of 2
# Warmup Iteration   1: 1045.484 ms/op
# Warmup Iteration   2: 307.048 ms/op
Iteration   1: 263.546 ms/op
Iteration   2: 257.741 ms/op
Iteration   3: 254.294 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  262.604 ±(99.9%) 19.406 ms/op [Average]
  (min, avg, max) = (254.294, 262.604, 274.681), stdev = 6.920
  CI (99.9%): [243.198, 282.010] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 51.39% complete, ETA 00:12:54
# Fork: 1 of 2
# Warmup Iteration   1: 760.490 ms/op
# Warmup Iteration   2: 295.100 ms/op
Iteration   1: 261.627 ms/op
Iteration   2: 268.941 ms/op
Iteration   3: 256.377 ms/op

# Run progress: 52.08% complete, ETA 00:12:43
# Fork: 2 of 2
# Warmup Iteration   1: 1027.874 ms/op
# Warmup Iteration   2: 301.966 ms/op
Iteration   1: 265.246 ms/op
Iteration   2: 259.003 ms/op
Iteration   3: 256.953 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  261.358 ±(99.9%) 13.877 ms/op [Average]
  (min, avg, max) = (256.377, 261.358, 268.941), stdev = 4.949
  CI (99.9%): [247.481, 275.235] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 52.78% complete, ETA 00:12:32
# Fork: 1 of 2
# Warmup Iteration   1: 747.645 ms/op
# Warmup Iteration   2: 278.578 ms/op
Iteration   1: 255.244 ms/op
Iteration   2: 255.106 ms/op
Iteration   3: 259.784 ms/op

# Run progress: 53.47% complete, ETA 00:12:21
# Fork: 2 of 2
# Warmup Iteration   1: 1026.152 ms/op
# Warmup Iteration   2: 308.057 ms/op
Iteration   1: 265.605 ms/op
Iteration   2: 253.062 ms/op
Iteration   3: 251.517 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  256.720 ±(99.9%) 14.494 ms/op [Average]
  (min, avg, max) = (251.517, 256.720, 265.605), stdev = 5.169
  CI (99.9%): [242.226, 271.214] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 105.511 ms/op
# Warmup Iteration   2: 26.761 ms/op
Iteration   1: 22.917 ms/op
Iteration   2: 19.541 ms/op
Iteration   3: 18.779 ms/op

# Run progress: 54.86% complete, ETA 00:11:58
# Fork: 2 of 2
# Warmup Iteration   1: 84.383 ms/op
# Warmup Iteration   2: 29.164 ms/op
Iteration   1: 24.587 ms/op
Iteration   2: 23.275 ms/op
Iteration   3: 18.810 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  21.318 ±(99.9%) 7.201 ms/op [Average]
  (min, avg, max) = (18.779, 21.318, 24.587), stdev = 2.568
  CI (99.9%): [14.117, 28.519] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 416.059 ms/op
# Warmup Iteration   2: 148.333 ms/op
Iteration   1: 112.153 ms/op
Iteration   2: 111.155 ms/op
Iteration   3: 106.553 ms/op

# Run progress: 56.25% complete, ETA 00:11:35
# Fork: 2 of 2
# Warmup Iteration   1: 428.368 ms/op
# Warmup Iteration   2: 142.904 ms/op
Iteration   1: 110.441 ms/op
Iteration   2: 101.151 ms/op
Iteration   3: 105.328 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  107.797 ±(99.9%) 11.835 ms/op [Average]
  (min, avg, max) = (101.151, 107.797, 112.153), stdev = 4.220
  CI (99.9%): [95.962, 119.631] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 56.94% complete, ETA 00:11:23
# Fork: 1 of 2
# Warmup Iteration   1: 101.707 ms/op
# Warmup Iteration   2: 28.088 ms/op
Iteration   1: 27.907 ms/op
Iteration   2: 25.392 ms/op
Iteration   3: 19.260 ms/op

# Run progress: 57.64% complete, ETA 00:11:12
# Fork: 2 of 2
# Warmup Iteration   1: 101.072 ms/op
# Warmup Iteration   2: 36.774 ms/op
Iteration   1: 28.946 ms/op
Iteration   2: 28.749 ms/op
Iteration   3: 25.902 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  26.026 ±(99.9%) 10.163 ms/op [Average]
  (min, avg, max) = (19.260, 26.026, 28.946), stdev = 3.624
  CI (99.9%): [15.863, 36.189] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 58.33% complete, ETA 00:11:00
# Fork: 1 of 2
# Warmup Iteration   1: 171.482 ms/op
# Warmup Iteration   2: 64.918 ms/op
Iteration   1: 60.752 ms/op
Iteration   2: 55.014 ms/op
Iteration   3: 53.840 ms/op

# Run progress: 59.03% complete, ETA 00:10:49
# Fork: 2 of 2
# Warmup Iteration   1: 206.489 ms/op
# Warmup Iteration   2: 64.871 ms/op
Iteration   1: 56.293 ms/op
Iteration   2: 50.927 ms/op
Iteration   3: 54.060 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  55.148 ±(99.9%) 9.168 ms/op [Average]
  (min, avg, max) = (50.927, 55.148, 60.752), stdev = 3.269
  CI (99.9%): [45.980, 64.316] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 343.801 ms/op
# Warmup Iteration   2: 128.774 ms/op
Iteration   1: 123.235 ms/op
Iteration   2: 119.416 ms/op
Iteration   3: 118.766 ms/op

# Run progress: 60.42% complete, ETA 00:10:26
# Fork: 2 of 2
# Warmup Iteration   1: 418.319 ms/op
# Warmup Iteration   2: 139.275 ms/op
Iteration   1: 121.872 ms/op
Iteration   2: 118.226 ms/op
Iteration   3: 118.078 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  119.932 ±(99.9%) 5.967 ms/op [Average]
  (min, avg, max) = (118.078, 119.932, 123.235), stdev = 2.128
  CI (99.9%): [113.964, 125.899] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 410.970 ms/op
# Warmup Iteration   2: 131.204 ms/op
Iteration   1: 116.960 ms/op
Iteration   2: 116.330 ms/op
Iteration   3: 119.949 ms/op

# Run progress: 61.81% complete, ETA 00:10:04
# Fork: 2 of 2
# Warmup Iteration   1: 341.739 ms/op
# Warmup Iteration   2: 130.918 ms/op
Iteration   1: 118.884 ms/op
Iteration   2: 116.878 ms/op
Iteration   3: 117.098 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  117.683 ±(99.9%) 3.950 ms/op [Average]
  (min, avg, max) = (116.330, 117.683, 119.949), stdev = 1.409
  CI (99.9%): [113.733, 121.633] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 304.665 ms/op
# Warmup Iteration   2: 113.492 ms/op
Iteration   1: 101.023 ms/op
Iteration   2: 101.100 ms/op
Iteration   3: 96.989 ms/op

# Run progress: 63.19% complete, ETA 00:09:41
# Fork: 2 of 2
# Warmup Iteration   1: 300.237 ms/op
# Warmup Iteration   2: 114.494 ms/op
Iteration   1: 99.647 ms/op
Iteration   2: 101.203 ms/op
Iteration   3: 98.676 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  99.773 ±(99.9%) 4.748 ms/op [Average]
  (min, avg, max) = (96.989, 99.773, 101.203), stdev = 1.693
  CI (99.9%): [95.025, 104.521] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 569.345 ms/op
# Warmup Iteration   2: 184.401 ms/op
Iteration   1: 178.882 ms/op
Iteration   2: 152.899 ms/op
Iteration   3: 154.406 ms/op

# Run progress: 64.58% complete, ETA 00:09:19
# Fork: 2 of 2
# Warmup Iteration   1: 548.806 ms/op
# Warmup Iteration   2: 185.482 ms/op
Iteration   1: 206.939 ms/op
Iteration   2: 158.031 ms/op
Iteration   3: 149.215 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  166.728 ±(99.9%) 62.579 ms/op [Average]
  (min, avg, max) = (149.215, 166.728, 206.939), stdev = 22.316
  CI (99.9%): [104.150, 229.307] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 410.874 ms/op
# Warmup Iteration   2: 138.242 ms/op
Iteration   1: 120.507 ms/op
Iteration   2: 118.310 ms/op
Iteration   3: 121.073 ms/op

# Run progress: 65.97% complete, ETA 00:08:57
# Fork: 2 of 2
# Warmup Iteration   1: 404.546 ms/op
# Warmup Iteration   2: 132.070 ms/op
Iteration   1: 119.929 ms/op
Iteration   2: 117.693 ms/op
Iteration   3: 119.448 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  119.493 ±(99.9%) 3.625 ms/op [Average]
  (min, avg, max) = (117.693, 119.493, 121.073), stdev = 1.293
  CI (99.9%): [115.869, 123.118] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 66.67% complete, ETA 00:08:45
# Fork: 1 of 2
# Warmup Iteration   1: 338.342 ms/op
# Warmup Iteration   2: 108.727 ms/op
Iteration   1: 95.478 ms/op
Iteration   2: 93.929 ms/op
Iteration   3: 92.835 ms/op

# Run progress: 67.36% complete, ETA 00:08:34
# Fork: 2 of 2
# Warmup Iteration   1: 413.811 ms/op
# Warmup Iteration   2: 111.720 ms/op
Iteration   1: 93.252 ms/op
Iteration   2: 94.123 ms/op
Iteration   3: 95.632 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  94.208 ±(99.9%) 3.203 ms/op [Average]
  (min, avg, max) = (92.835, 94.208, 95.632), stdev = 1.142
  CI (99.9%): [91.005, 97.411] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 68.06% complete, ETA 00:08:23
# Fork: 1 of 2
# Warmup Iteration   1: 12.026 ms/op
# Warmup Iteration   2: 6.084 ms/op
Iteration   1: 5.874 ms/op
Iteration   2: 6.270 ms/op
Iteration   3: 5.742 ms/op

# Run progress: 68.75% complete, ETA 00:08:12
# Fork: 2 of 2
# Warmup Iteration   1: 13.750 ms/op
# Warmup Iteration   2: 6.053 ms/op
Iteration   1: 5.685 ms/op
Iteration   2: 6.107 ms/op
Iteration   3: 5.617 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  5.882 ±(99.9%) 0.721 ms/op [Average]
  (min, avg, max) = (5.617, 5.882, 6.270), stdev = 0.257
  CI (99.9%): [5.162, 6.603] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 69.44% complete, ETA 00:08:02
# Fork: 1 of 2
# Warmup Iteration   1: 20.380 ms/op
# Warmup Iteration   2: 13.634 ms/op
Iteration   1: 13.416 ms/op
Iteration   2: 13.418 ms/op
Iteration   3: 13.283 ms/op

# Run progress: 70.14% complete, ETA 00:07:51
# Fork: 2 of 2
# Warmup Iteration   1: 18.942 ms/op
# Warmup Iteration   2: 13.243 ms/op
Iteration   1: 13.494 ms/op
Iteration   2: 13.224 ms/op
Iteration   3: 13.258 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  13.349 ±(99.9%) 0.303 ms/op [Average]
  (min, avg, max) = (13.224, 13.349, 13.494), stdev = 0.108
  CI (99.9%): [13.046, 13.652] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 70.83% complete, ETA 00:07:41
# Fork: 1 of 2
# Warmup Iteration   1: 7.879 ms/op
# Warmup Iteration   2: 3.881 ms/op
Iteration   1: 2.860 ms/op
Iteration   2: 2.792 ms/op
Iteration   3: 2.739 ms/op

# Run progress: 71.53% complete, ETA 00:07:30
# Fork: 2 of 2
# Warmup Iteration   1: 9.411 ms/op
# Warmup Iteration   2: 3.988 ms/op
Iteration   1: 2.876 ms/op
Iteration   2: 2.885 ms/op
Iteration   3: 2.862 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  2.836 ±(99.9%) 0.161 ms/op [Average]
  (min, avg, max) = (2.739, 2.836, 2.885), stdev = 0.058
  CI (99.9%): [2.674, 2.997] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 72.22% complete, ETA 00:07:19
# Fork: 1 of 2
# Warmup Iteration   1: 19.539 ms/op
# Warmup Iteration   2: 14.445 ms/op
Iteration   1: 11.728 ms/op
Iteration   2: 11.593 ms/op
Iteration   3: 11.664 ms/op

# Run progress: 72.92% complete, ETA 00:07:08
# Fork: 2 of 2
# Warmup Iteration   1: 26.429 ms/op
# Warmup Iteration   2: 14.253 ms/op
Iteration   1: 11.984 ms/op
Iteration   2: 11.742 ms/op
Iteration   3: 11.430 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  11.690 ±(99.9%) 0.514 ms/op [Average]
  (min, avg, max) = (11.430, 11.690, 11.984), stdev = 0.183
  CI (99.9%): [11.176, 12.204] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 73.61% complete, ETA 00:06:57
# Fork: 1 of 2
# Warmup Iteration   1: 50.503 ms/op
# Warmup Iteration   2: 28.451 ms/op
Iteration   1: 22.966 ms/op
Iteration   2: 22.736 ms/op
Iteration   3: 22.783 ms/op

# Run progress: 74.31% complete, ETA 00:06:47
# Fork: 2 of 2
# Warmup Iteration   1: 43.036 ms/op
# Warmup Iteration   2: 25.045 ms/op
Iteration   1: 40.832 ms/op
Iteration   2: 26.536 ms/op
Iteration   3: 23.497 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  26.558 ±(99.9%) 20.021 ms/op [Average]
  (min, avg, max) = (22.736, 26.558, 40.832), stdev = 7.140
  CI (99.9%): [6.537, 46.580] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 75.00% complete, ETA 00:06:36
# Fork: 1 of 2
# Warmup Iteration   1: 0.058 ms/op
# Warmup Iteration   2: 0.046 ms/op
Iteration   1: 0.045 ms/op
Iteration   2: 0.044 ms/op
Iteration   3: 0.043 ms/op

# Run progress: 75.69% complete, ETA 00:06:25
# Fork: 2 of 2
# Warmup Iteration   1: 0.054 ms/op
# Warmup Iteration   2: 0.042 ms/op
Iteration   1: 0.042 ms/op
Iteration   2: 0.042 ms/op
Iteration   3: 0.042 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.043 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.042, 0.043, 0.045), stdev = 0.001
  CI (99.9%): [0.040, 0.046] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 76.39% complete, ETA 00:06:14
# Fork: 1 of 2
# Warmup Iteration   1: 0.165 ms/op
# Warmup Iteration   2: 0.112 ms/op
Iteration   1: 0.111 ms/op
Iteration   2: 0.124 ms/op
Iteration   3: 0.112 ms/op

# Run progress: 77.08% complete, ETA 00:06:03
# Fork: 2 of 2
# Warmup Iteration   1: 0.170 ms/op
# Warmup Iteration   2: 0.115 ms/op
Iteration   1: 0.114 ms/op
Iteration   2: 0.114 ms/op
Iteration   3: 0.112 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.115 ±(99.9%) 0.013 ms/op [Average]
  (min, avg, max) = (0.111, 0.115, 0.124), stdev = 0.005
  CI (99.9%): [0.102, 0.127] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 77.78% complete, ETA 00:05:52
# Fork: 1 of 2
# Warmup Iteration   1: 0.292 ms/op
# Warmup Iteration   2: 0.201 ms/op
Iteration   1: 0.182 ms/op
Iteration   2: 0.185 ms/op
Iteration   3: 0.190 ms/op

# Run progress: 78.47% complete, ETA 00:05:42
# Fork: 2 of 2
# Warmup Iteration   1: 0.300 ms/op
# Warmup Iteration   2: 0.192 ms/op
Iteration   1: 0.191 ms/op
Iteration   2: 0.190 ms/op
Iteration   3: 0.192 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.189 ±(99.9%) 0.011 ms/op [Average]
  (min, avg, max) = (0.182, 0.189, 0.192), stdev = 0.004
  CI (99.9%): [0.178, 0.199] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 79.17% complete, ETA 00:05:31
# Fork: 1 of 2
# Warmup Iteration   1: 7.033 ms/op
# Warmup Iteration   2: 3.249 ms/op
Iteration   1: 3.001 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     667.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995904297.000 #

Iteration   2: 2.988 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     670.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997040744.000 #

Iteration   3: 2.951 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     678.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995995547.000 #


# Run progress: 79.86% complete, ETA 00:05:20
# Fork: 2 of 2
# Warmup Iteration   1: 5.383 ms/op
# Warmup Iteration   2: 3.462 ms/op
Iteration   1: 2.960 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     676.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995812274.000 #

Iteration   2: 2.906 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     689.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997249384.000 #

Iteration   3: 2.978 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     672.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1997054433.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  2.964 ±(99.9%) 0.094 ms/op [Average]
  (min, avg, max) = (2.906, 2.964, 3.001), stdev = 0.034
  CI (99.9%): [2.870, 3.058] (assumes normal distribution)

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
  4052.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (667.000, 675.333, 689.000), stdev = 7.789
  CI (99.9%): [4052.000, 4052.000] (assumes normal distribution)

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
  11979056679.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1995812274.000, 1996509446.500, 1997249384.000), stdev = 669797.422
  CI (99.9%): [11979056679.000, 11979056679.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 80.56% complete, ETA 00:05:09
# Fork: 1 of 2
# Warmup Iteration   1: 22.167 ms/op
# Warmup Iteration   2: 14.538 ms/op
Iteration   1: 12.286 ms/op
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
                 wallNanos:                1994340465.000 #

Iteration   2: 12.308 ms/op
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
                 wallNanos:                2000979697.000 #

Iteration   3: 12.054 ms/op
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
                 wallNanos:                1996466427.000 #


# Run progress: 81.25% complete, ETA 00:04:58
# Fork: 2 of 2
# Warmup Iteration   1: 26.836 ms/op
# Warmup Iteration   2: 16.904 ms/op
Iteration   1: 12.451 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     161.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995529423.000 #

Iteration   2: 12.254 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     164.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2003490052.000 #

Iteration   3: 12.162 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     165.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2001862577.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  12.253 ±(99.9%) 0.378 ms/op [Average]
  (min, avg, max) = (12.054, 12.253, 12.451), stdev = 0.135
  CI (99.9%): [11.875, 12.630] (assumes normal distribution)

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
  982.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (161.000, 163.667, 166.000), stdev = 1.751
  CI (99.9%): [982.000, 982.000] (assumes normal distribution)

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
  11992668641.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1994340465.000, 1998778106.833, 2003490052.000), stdev = 3798785.545
  CI (99.9%): [11992668641.000, 11992668641.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 81.94% complete, ETA 00:04:47
# Fork: 1 of 2
# Warmup Iteration   1: 37.863 ms/op
# Warmup Iteration   2: 27.852 ms/op
Iteration   1: 25.114 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     80.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2003330845.000 #

Iteration   2: 25.172 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     80.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2007453461.000 #

Iteration   3: 24.309 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     83.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2012847779.000 #


# Run progress: 82.64% complete, ETA 00:04:36
# Fork: 2 of 2
# Warmup Iteration   1: 34.212 ms/op
# Warmup Iteration   2: 25.577 ms/op
Iteration   1: 26.140 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     77.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2007161851.000 #

Iteration   2: 24.321 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     83.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2012837711.000 #

Iteration   3: 24.235 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     83.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2007089660.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  24.882 ±(99.9%) 2.092 ms/op [Average]
  (min, avg, max) = (24.235, 24.882, 26.140), stdev = 0.746
  CI (99.9%): [22.790, 26.974] (assumes normal distribution)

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
  486.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (77.000, 81.000, 83.000), stdev = 2.449
  CI (99.9%): [486.000, 486.000] (assumes normal distribution)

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
  12050721307.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (2003330845.000, 2008453551.167, 2012847779.000), stdev = 3722931.182
  CI (99.9%): [12050721307.000, 12050721307.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 83.33% complete, ETA 00:04:26
# Fork: 1 of 2
# Warmup Iteration   1: 0.052 ms/op
# Warmup Iteration   2: 0.042 ms/op
Iteration   1: 0.042 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     48104.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1952226773.000 #

Iteration   2: 0.043 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     46894.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1955274080.000 #

Iteration   3: 0.042 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47404.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1952867421.000 #


# Run progress: 84.03% complete, ETA 00:04:15
# Fork: 2 of 2
# Warmup Iteration   1: 0.055 ms/op
# Warmup Iteration   2: 0.042 ms/op
Iteration   1: 0.042 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     47220.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1952030097.000 #

Iteration   2: 0.043 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     46162.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1952594819.000 #

Iteration   3: 0.043 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     46349.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1953394693.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.043 ±(99.9%) 0.002 ms/op [Average]
  (min, avg, max) = (0.042, 0.043, 0.043), stdev = 0.001
  CI (99.9%): [0.041, 0.044] (assumes normal distribution)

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
  282133.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (46162.000, 47022.167, 48104.000), stdev = 716.207
  CI (99.9%): [282133.000, 282133.000] (assumes normal distribution)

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
  11718387883.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1952030097.000, 1953064647.167, 1955274080.000), stdev = 1185114.976
  CI (99.9%): [11718387883.000, 11718387883.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 84.72% complete, ETA 00:04:04
# Fork: 1 of 2
# Warmup Iteration   1: 0.190 ms/op
# Warmup Iteration   2: 0.118 ms/op
Iteration   1: 0.118 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     16934.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922976427.000 #

Iteration   2: 0.115 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17402.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1923888345.000 #

Iteration   3: 0.117 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17135.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1927569108.000 #


# Run progress: 85.42% complete, ETA 00:03:53
# Fork: 2 of 2
# Warmup Iteration   1: 0.184 ms/op
# Warmup Iteration   2: 0.116 ms/op
Iteration   1: 0.115 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17458.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1921384413.000 #

Iteration   2: 0.115 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17461.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922911373.000 #

Iteration   3: 0.115 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     17414.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1924930297.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.116 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.115, 0.116, 0.118), stdev = 0.001
  CI (99.9%): [0.112, 0.120] (assumes normal distribution)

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
  103804.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (16934.000, 17300.667, 17461.000), stdev = 217.008
  CI (99.9%): [103804.000, 103804.000] (assumes normal distribution)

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
  11543659963.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1921384413.000, 1923943327.167, 1927569108.000), stdev = 2129379.543
  CI (99.9%): [11543659963.000, 11543659963.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 86.11% complete, ETA 00:03:42
# Fork: 1 of 2
# Warmup Iteration   1: 0.364 ms/op
# Warmup Iteration   2: 0.201 ms/op
Iteration   1: 0.184 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10893.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922733585.000 #

Iteration   2: 0.190 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10534.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1923254605.000 #

Iteration   3: 0.185 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10792.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922234988.000 #


# Run progress: 86.81% complete, ETA 00:03:31
# Fork: 2 of 2
# Warmup Iteration   1: 0.555 ms/op
# Warmup Iteration   2: 0.203 ms/op
Iteration   1: 0.187 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10688.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1921656170.000 #

Iteration   2: 0.188 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10647.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922243446.000 #

Iteration   3: 0.188 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     10664.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1922104202.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.187 ±(99.9%) 0.006 ms/op [Average]
  (min, avg, max) = (0.184, 0.187, 0.190), stdev = 0.002
  CI (99.9%): [0.181, 0.193] (assumes normal distribution)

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
  64218.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (10534.000, 10703.000, 10893.000), stdev = 124.470
  CI (99.9%): [64218.000, 64218.000] (assumes normal distribution)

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
  11534226996.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1921656170.000, 1922371166.000, 1923254605.000), stdev = 553020.416
  CI (99.9%): [11534226996.000, 11534226996.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 87.50% complete, ETA 00:03:20
# Fork: 1 of 2
# Warmup Iteration   1: 7629.108 ms/op
# Warmup Iteration   2: 4895.882 ms/op
Iteration   1: 4747.547 ms/op
Iteration   2: 4881.292 ms/op
Iteration   3: 4818.444 ms/op

# Run progress: 88.19% complete, ETA 00:03:11
# Fork: 2 of 2
# Warmup Iteration   1: 7544.615 ms/op
# Warmup Iteration   2: 4913.532 ms/op
Iteration   1: 4789.703 ms/op
Iteration   2: 4763.841 ms/op
Iteration   3: 4808.734 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  4801.593 ±(99.9%) 132.567 ms/op [Average]
  (min, avg, max) = (4747.547, 4801.593, 4881.292), stdev = 47.275
  CI (99.9%): [4669.026, 4934.160] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 88.89% complete, ETA 00:03:02
# Fork: 1 of 2
# Warmup Iteration   1: 788.830 ms/op
# Warmup Iteration   2: 583.164 ms/op
Iteration   1: 570.455 ms/op
Iteration   2: 582.638 ms/op
Iteration   3: 582.230 ms/op

# Run progress: 89.58% complete, ETA 00:02:54
# Fork: 2 of 2
# Warmup Iteration   1: 841.112 ms/op
# Warmup Iteration   2: 632.095 ms/op
Iteration   1: 585.929 ms/op
Iteration   2: 598.159 ms/op
Iteration   3: 586.165 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  584.263 ±(99.9%) 24.985 ms/op [Average]
  (min, avg, max) = (570.455, 584.263, 598.159), stdev = 8.910
  CI (99.9%): [559.278, 609.247] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 90.28% complete, ETA 00:02:45
# Fork: 1 of 2
# Warmup Iteration   1: 3016.266 ms/op
# Warmup Iteration   2: 1394.529 ms/op
Iteration   1: 1287.949 ms/op
Iteration   2: 1200.358 ms/op
Iteration   3: 1203.235 ms/op

# Run progress: 90.97% complete, ETA 00:02:33
# Fork: 2 of 2
# Warmup Iteration   1: 3263.299 ms/op
# Warmup Iteration   2: 1423.281 ms/op
Iteration   1: 1279.931 ms/op
Iteration   2: 1211.224 ms/op
Iteration   3: 1201.584 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1230.714 ±(99.9%) 116.320 ms/op [Average]
  (min, avg, max) = (1200.358, 1230.714, 1287.949), stdev = 41.481
  CI (99.9%): [1114.394, 1347.033] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: Dec 03, 2026 5:13:48 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 5:13:48 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.074 ms/op
# Warmup Iteration   2: 2.309 ms/op
Iteration   1: 2.291 ms/op
Iteration   2: 2.292 ms/op
Iteration   3: 2.268 ms/op

# Run progress: 92.36% complete, ETA 00:02:10
# Fork: 2 of 2
# Warmup Iteration   1: Dec 03, 2026 5:13:59 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 5:13:59 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.178 ms/op
# Warmup Iteration   2: 2.319 ms/op
Iteration   1: 2.289 ms/op
Iteration   2: 2.276 ms/op
Iteration   3: 2.272 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  2.281 ±(99.9%) 0.030 ms/op [Average]
  (min, avg, max) = (2.268, 2.281, 2.292), stdev = 0.011
  CI (99.9%): [2.252, 2.311] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 14.978 ms/op
# Warmup Iteration   2: 12.526 ms/op
Iteration   1: 12.235 ms/op
Iteration   2: 11.917 ms/op
Iteration   3: 11.813 ms/op

# Run progress: 93.75% complete, ETA 00:01:46
# Fork: 2 of 2
# Warmup Iteration   1: 14.497 ms/op
# Warmup Iteration   2: 12.538 ms/op
Iteration   1: 12.230 ms/op
Iteration   2: 12.045 ms/op
Iteration   3: 12.278 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  12.087 ±(99.9%) 0.539 ms/op [Average]
  (min, avg, max) = (11.813, 12.087, 12.278), stdev = 0.192
  CI (99.9%): [11.548, 12.625] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 94.44% complete, ETA 00:01:34
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   1: ≈ 10⁻⁴ ms/op
Iteration   2: ≈ 10⁻⁴ ms/op
Iteration   3: ≈ 10⁻⁴ ms/op

# Run progress: 95.14% complete, ETA 00:01:22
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

# Run progress: 95.83% complete, ETA 00:01:10
# Fork: 1 of 2
# Warmup Iteration   1: 50.835 ms/op
# Warmup Iteration   2: 40.878 ms/op
Iteration   1: 39.590 ms/op
Iteration   2: 38.781 ms/op
Iteration   3: 39.101 ms/op

# Run progress: 96.53% complete, ETA 00:00:59
# Fork: 2 of 2
# Warmup Iteration   1: 49.621 ms/op
# Warmup Iteration   2: 41.693 ms/op
Iteration   1: 40.254 ms/op
Iteration   2: 39.565 ms/op
Iteration   3: 39.535 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  39.471 ±(99.9%) 1.404 ms/op [Average]
  (min, avg, max) = (38.781, 39.471, 40.254), stdev = 0.501
  CI (99.9%): [38.067, 40.875] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 8.539 ms/op
# Warmup Iteration   2: 6.910 ms/op
Iteration   1: 6.855 ms/op
Iteration   2: 6.733 ms/op
Iteration   3: 6.720 ms/op

# Run progress: 97.92% complete, ETA 00:00:35
# Fork: 2 of 2
# Warmup Iteration   1: 8.706 ms/op
# Warmup Iteration   2: 6.956 ms/op
Iteration   1: 6.634 ms/op
Iteration   2: 6.598 ms/op
Iteration   3: 6.571 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  6.685 ±(99.9%) 0.296 ms/op [Average]
  (min, avg, max) = (6.571, 6.685, 6.855), stdev = 0.106
  CI (99.9%): [6.389, 6.981] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 18.127 ms/op
# Warmup Iteration   2: 16.125 ms/op
Iteration   1: 15.719 ms/op
Iteration   2: 15.640 ms/op
Iteration   3: 15.331 ms/op

# Run progress: 99.31% complete, ETA 00:00:11
# Fork: 2 of 2
# Warmup Iteration   1: 17.404 ms/op
# Warmup Iteration   2: 15.291 ms/op
Iteration   1: 15.477 ms/op
Iteration   2: 15.222 ms/op
Iteration   3: 15.585 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  15.496 ±(99.9%) 0.533 ms/op [Average]
  (min, avg, max) = (15.222, 15.496, 15.719), stdev = 0.190
  CI (99.9%): [14.962, 16.029] (assumes normal distribution)


# Run complete. Total time: 00:28:16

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
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           12.143 ±   0.570  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.711 ±   0.028  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            4.788 ±   0.170  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            4.894 ±   0.171  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            8.182 ±   0.174  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          260.999 ±  17.913  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          514.877 ±  44.248  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          294.148 ±   5.964  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          653.915 ±  42.909  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.064 ±   0.003  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            4.636 ±   0.089  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.337 ±   0.032  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.855 ±   0.041  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           12.415 ±   3.674  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          146.311 ±  21.771  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          250.279 ±  32.340  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          242.623 ±  22.731  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          208.723 ±  16.578  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          345.537 ±  70.804  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          251.596 ±  26.868  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          199.438 ±  13.957  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          494.236 ±  54.112  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          620.282 ±  29.955  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          625.438 ±  49.537  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          574.928 ±  34.656  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          714.133 ± 162.571  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          649.475 ±  63.258  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          596.025 ±  27.965  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           54.860 ±   8.741  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          187.866 ±  14.400  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          188.955 ±  18.917  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6           93.540 ±   4.129  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           21.271 ±   6.587  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           29.233 ±   6.194  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           19.948 ±   8.966  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          169.037 ±  14.177  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          262.604 ±  19.406  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          261.358 ±  13.877  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          256.720 ±  14.494  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           21.318 ±   7.201  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          107.797 ±  11.835  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           26.026 ±  10.163  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           55.148 ±   9.168  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          119.932 ±   5.967  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          117.683 ±   3.950  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6           99.773 ±   4.748  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          166.728 ±  62.579  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          119.493 ±   3.625  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           94.208 ±   3.203  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            5.882 ±   0.721  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           13.349 ±   0.303  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            2.836 ±   0.161  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           11.690 ±   0.514  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           26.558 ±  20.021  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.043 ±   0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.115 ±   0.013  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.189 ±   0.011  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            2.964 ±   0.094  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         4052.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11979056679.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           12.253 ±   0.378  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          982.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  11992668641.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           24.882 ±   2.092  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          486.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12050721307.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.043 ±   0.002  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       282133.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11718387883.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.116 ±   0.004  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6       103804.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11543659963.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.187 ±   0.006  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        64218.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11534226996.000                #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         4801.593 ± 132.567  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          584.263 ±  24.985  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1230.714 ± 116.320  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            2.281 ±   0.030  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           12.087 ±   0.539  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻⁴            ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           39.471 ±   1.404  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            6.685 ±   0.296  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           15.496 ±   0.533  ms/op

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
# Warmup Iteration   1: 73858.708 ms/op
Iteration   1: 70125.738 ms/op
Iteration   2: 69652.349 ms/op
Iteration   3: 69141.424 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  69639.837 ±(99.9%) 8980.955 ms/op [Average]
  (min, avg, max) = (69141.424, 69639.837, 70125.738), stdev = 492.276
  CI (99.9%): [60658.882, 78620.792] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:28:18
# Fork: 1 of 1
# Warmup Iteration   1: 117184.323 ms/op
Iteration   1: 114217.523 ms/op
Iteration   2: 113533.189 ms/op
Iteration   3: 114620.688 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  114123.800 ±(99.9%) 10029.917 ms/op [Average]
  (min, avg, max) = (113533.189, 114123.800, 114620.688), stdev = 549.774
  CI (99.9%): [104093.883, 124153.717] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:30:57
# Fork: 1 of 1
# Warmup Iteration   1: 13604.840 ms/op
Iteration   1: 9854.288 ms/op
Iteration   2: 9794.543 ms/op
Iteration   3: 9671.590 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  9773.474 ±(99.9%) 1699.463 ms/op [Average]
  (min, avg, max) = (9671.590, 9773.474, 9854.288), stdev = 93.153
  CI (99.9%): [8074.011, 11472.937] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:17:29
# Fork: 1 of 1
# Warmup Iteration   1: 12684.896 ms/op
Iteration   1: 10008.727 ms/op
Iteration   2: 9904.742 ms/op
Iteration   3: 9841.589 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  9918.352 ±(99.9%) 1539.705 ms/op [Average]
  (min, avg, max) = (9841.589, 9918.352, 10008.727), stdev = 84.396
  CI (99.9%): [8378.647, 11458.058] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:10:22
# Fork: 1 of 1
# Warmup Iteration   1: 14250.537 ms/op
Iteration   1: 11509.777 ms/op
Iteration   2: 11362.593 ms/op
Iteration   3: 11304.994 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  11392.455 ±(99.9%) 1926.658 ms/op [Average]
  (min, avg, max) = (11304.994, 11392.455, 11509.777), stdev = 105.607
  CI (99.9%): [9465.797, 13319.112] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:05:51
# Fork: 1 of 1
# Warmup Iteration   1: 19609.797 ms/op
Iteration   1: 16054.782 ms/op
Iteration   2: 16175.198 ms/op
Iteration   3: 16089.353 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  16106.444 ±(99.9%) 1131.123 ms/op [Average]
  (min, avg, max) = (16054.782, 16106.444, 16175.198), stdev = 62.001
  CI (99.9%): [14975.321, 17237.567] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:02:37
# Fork: 1 of 1
# Warmup Iteration   1: 24584.810 ms/op
Iteration   1: 23339.451 ms/op
Iteration   2: 23259.778 ms/op
Iteration   3: 23413.493 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  23337.574 ±(99.9%) 1402.483 ms/op [Average]
  (min, avg, max) = (23259.778, 23337.574, 23413.493), stdev = 76.875
  CI (99.9%): [21935.091, 24740.057] (assumes normal distribution)


# Run complete. Total time: 00:17:21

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   69639.837 ±  8980.955  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  114123.800 ± 10029.917  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3    9773.474 ±  1699.463  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3    9918.352 ±  1539.705  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   11392.455 ±  1926.658  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   16106.444 ±  1131.123  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   23337.574 ±  1402.483  ms/op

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
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.722 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 2549 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=1.9984014e-14, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.554 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 308860 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 308.9 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[ERROR] Tests run: 36, Failures: 0, Errors: 1, Skipped: 0, Time elapsed: 404.2 s <<< FAILURE! -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[ERROR] com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[22] -- Time elapsed: 15.38 s <<< ERROR!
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
  Solve time: 15.337436787 s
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.048 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (267 ms)
tpPropertyGrid[small]                                          103.077  (198 ms)
separationControlTransient[small]                              158.784  (1146 ms)
processSimulationSweep[SRK, small]                             380.828  (1143 ms)
processSimulationSweep[PR, small]                              382.559  (1091 ms)
processSurrogateDataset[small]                                 1419.23  (1893 ms)
twoFluidTransient[small]                                       688.187  (221 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 7.348 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (3 ms)
tpFlashWellFluidSrk                                            83.6406  (21 ms)
tpFlashWellFluidPr                                             83.6541  (19 ms)
tpFlashWellFluidWithProperties                                 5445.37  (19 ms)
phAndPsFlashWellFluid                                          2459.22  (31 ms)
Dec 03, 2026 3:03:28 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 3:03:28 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (237 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (66 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (172 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (30 ms)
saturationPointsWellFluid                                      1601.32  (90 ms)
singlePhaseGasPipelineSteadyState                              121.629  (508 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (941 ms)
levenbergMarquardtAntoine                                      1837.31  (6 ms)
levenbergMarquardtDoubleExponential                            5.57177  (3 ms)
dataReconciliation[20]                                         7.89841  (0 ms)
dataReconciliation[100]                                        37.0132  (7 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.677 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.631 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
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
  Solve time: 15.337436787 s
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
[INFO] Total time:  12:10 min
[INFO] Finished at: 2026-12-03T15:03:31Z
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
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.230 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 2742 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=0.0000000, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.746 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 39351 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 39.36 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 13.35 s -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.030 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (306 ms)
tpPropertyGrid[small]                                          103.077  (179 ms)
separationControlTransient[small]                              158.826  (2362 ms)
processSimulationSweep[SRK, small]                             380.828  (1218 ms)
processSimulationSweep[PR, small]                              382.559  (1267 ms)
processSurrogateDataset[small]                                 1419.23  (2211 ms)
twoFluidTransient[small]                                       685.784  (233 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 9.144 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (2 ms)
tpFlashWellFluidSrk                                            83.6406  (16 ms)
tpFlashWellFluidPr                                             83.6541  (16 ms)
tpFlashWellFluidWithProperties                                 5445.37  (21 ms)
phAndPsFlashWellFluid                                          2459.22  (29 ms)
Dec 03, 2026 4:47:41 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 03, 2026 4:47:41 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (131 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (62 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (193 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (35 ms)
saturationPointsWellFluid                                      1601.32  (105 ms)
singlePhaseGasPipelineSteadyState                              121.599  (507 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (934 ms)
levenbergMarquardtAntoine                                      1837.31  (6 ms)
levenbergMarquardtDoubleExponential                            5.57177  (3 ms)
dataReconciliation[20]                                         7.89841  (0 ms)
dataReconciliation[100]                                        37.0132  (6 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.548 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.702 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 54, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:12 min
[INFO] Finished at: 2026-12-03T16:47:44Z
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

Largest changes (up to 10). Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| longrun.DynamicProcessBenchmark.separationControlTransient | 30845.7 | 69639.8 | +125.77% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 93767.3 | 26.0261 | -99.97% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 45904.6 | 107.797 | -99.77% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NEWTON) | 50493.3 | 256.72 | -99.49% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=INSIDE_OUT) | 50678.7 | 262.604 | -99.48% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MATRIX_INSIDE_OUT) | 49566.4 | 261.358 | -99.47% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 1347.57 | 19.9481 | -98.52% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 485.59 | 21.3182 | -95.61% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 1143.76 | 54.8601 | -95.20% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 1646.71 | 93.5402 | -94.32% | Separate CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

**Incomplete comparison: some benchmarks did not produce results.**
1 benchmark/parameter cases could not be matched across versions.
**Incomplete comparison: JMH reported individual benchmark failures. See the run logs.**
Benchmark comparison failed or is incomplete. See the build and JMH logs for details.

```
