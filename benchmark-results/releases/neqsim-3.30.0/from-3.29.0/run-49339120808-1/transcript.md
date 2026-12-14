# NeqSim 3.30.0 Benchmark Results

| Field | Value |
| --- | --- |
| Baseline | 3.29.0 |
| Current | 3.30.0 |
| Source commit | `bd4130a7ffe322bb6a5794ed64bc857c755d1ef6` |
| Run | [Actions run](https://github.com/equinor/neqsim-benchmark/actions/runs/49339120808) |
| Status | incomplete |


## benchmark-revision.json

```text
{
  "number": 20,
  "label": "B20-89e933a40a69",
  "fingerprint": "89e933a40a69eb3d27bec86557233fa124f224608dde7873c686bab5c638449f",
  "source_commit": "bd4130a7ffe322bb6a5794ed64bc857c755d1ef6",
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
OS name: "linux", version: "7.0.0-1020-azure", arch: "amd64", family: "unix"
Linux runnervm5g69j 7.0.0-1020-azure #21-Ubuntu SMP PREEMPT Tue Oct 27 22:34:38 UTC 2026 x86_64 GNU/Linux
Architecture:                            x86_64
CPU op-mode(s):                          32-bit, 64-bit
Address sizes:                           48 bits physical, 57 bits virtual
Byte Order:                              Little Endian
CPU(s):                                  4
On-line CPU(s) list:                     0-3
Vendor ID:                               GenuineIntel
Model name:                              Intel(R) Xeon(R) 6973P-C
CPU family:                              6
Model:                                   173
Thread(s) per core:                      2
Core(s) per socket:                      2
Socket(s):                               1
Stepping:                                1
CPU(s) scaling MHz:                      155%
CPU max MHz:                             2600.0000
CPU min MHz:                             800.0000
BogoMIPS:                                5200.00
Flags:                                   fpu vme de pse tsc msr pae mce cx8 apic sep mtrr pge mca cmov pat pse36 clflush mmx fxsr sse sse2 ss ht syscall nx pdpe1gb rdtscp lm constant_tsc rep_good nopl xtopology tsc_reliable nonstop_tsc cpuid aperfmperf tsc_known_freq pni pclmulqdq vmx ssse3 fma cx16 pcid sse4_1 sse4_2 x2apic movbe popcnt tsc_deadline_timer aes xsave avx f16c rdrand hypervisor lahf_lm abm 3dnowprefetch tpr_shadow ept vpid ept_ad fsgsbase tsc_adjust bmi1 hle avx2 smep bmi2 erms invpcid rtm avx512f avx512dq rdseed adx smap avx512ifma clflushopt clwb avx512cd sha_ni avx512bw avx512vl xsaveopt xsavec xgetbv1 xsaves user_shstk avx_vnni avx512_bf16 vnmi avx512vbmi umip waitpkg avx512_vbmi2 gfni vaes vpclmulqdq avx512_vnni avx512_bitalg avx512_vpopcntdq la57 rdpid cldemote movdiri movdir64b fsrm serialize tsxldtrk ibt amx_bf16 avx512_fp16 amx_tile amx_int8 arch_capabilities
Virtualization:                          VT-x
Hypervisor vendor:                       Microsoft
Virtualization type:                     full
L1d cache:                               96 KiB (2 instances)
L1i cache:                               128 KiB (2 instances)
L2 cache:                                4 MiB (2 instances)
L3 cache:                                480 MiB (1 instance)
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
[INFO] Total time:  14.199 s
[INFO] Finished at: 2026-12-14T16:46:51Z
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
[INFO] Total time:  14.995 s
[INFO] Finished at: 2026-12-14T16:47:07Z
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
# Warmup Iteration   1: 15.765 ms/op
# Warmup Iteration   2: 12.654 ms/op
Iteration   1: 12.733 ms/op
Iteration   2: 12.454 ms/op
Iteration   3: 12.856 ms/op

# Run progress: 0.69% complete, ETA 00:27:37
# Fork: 2 of 2
# Warmup Iteration   1: 16.775 ms/op
# Warmup Iteration   2: 13.107 ms/op
Iteration   1: 13.113 ms/op
Iteration   2: 12.671 ms/op
Iteration   3: 12.661 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  12.748 ±(99.9%) 0.621 ms/op [Average]
  (min, avg, max) = (12.454, 12.748, 13.113), stdev = 0.221
  CI (99.9%): [12.127, 13.369] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 0.974 ms/op
# Warmup Iteration   2: 0.827 ms/op
Iteration   1: 0.771 ms/op
Iteration   2: 0.789 ms/op
Iteration   3: 0.798 ms/op

# Run progress: 2.08% complete, ETA 00:27:08
# Fork: 2 of 2
# Warmup Iteration   1: 1.072 ms/op
# Warmup Iteration   2: 0.816 ms/op
Iteration   1: 0.756 ms/op
Iteration   2: 0.755 ms/op
Iteration   3: 0.771 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  0.773 ±(99.9%) 0.048 ms/op [Average]
  (min, avg, max) = (0.755, 0.773, 0.798), stdev = 0.017
  CI (99.9%): [0.725, 0.822] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 8.906 ms/op
# Warmup Iteration   2: 5.759 ms/op
Iteration   1: 5.127 ms/op
Iteration   2: 5.711 ms/op
Iteration   3: 5.191 ms/op

# Run progress: 3.47% complete, ETA 00:26:41
# Fork: 2 of 2
# Warmup Iteration   1: 6.959 ms/op
# Warmup Iteration   2: 5.384 ms/op
Iteration   1: 5.061 ms/op
Iteration   2: 5.065 ms/op
Iteration   3: 5.186 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  5.224 ±(99.9%) 0.688 ms/op [Average]
  (min, avg, max) = (5.061, 5.224, 5.711), stdev = 0.245
  CI (99.9%): [4.535, 5.912] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 7.625 ms/op
# Warmup Iteration   2: 5.573 ms/op
Iteration   1: 5.283 ms/op
Iteration   2: 5.245 ms/op
Iteration   3: 5.169 ms/op

# Run progress: 4.86% complete, ETA 00:26:16
# Fork: 2 of 2
# Warmup Iteration   1: 9.431 ms/op
# Warmup Iteration   2: 5.335 ms/op
Iteration   1: 5.408 ms/op
Iteration   2: 5.258 ms/op
Iteration   3: 5.306 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  5.278 ±(99.9%) 0.221 ms/op [Average]
  (min, avg, max) = (5.169, 5.278, 5.408), stdev = 0.079
  CI (99.9%): [5.057, 5.500] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 5.56% complete, ETA 00:26:04
# Fork: 1 of 2
# Warmup Iteration   1: 12.290 ms/op
# Warmup Iteration   2: 9.403 ms/op
Iteration   1: 8.993 ms/op
Iteration   2: 8.725 ms/op
Iteration   3: 8.514 ms/op

# Run progress: 6.25% complete, ETA 00:25:52
# Fork: 2 of 2
# Warmup Iteration   1: 12.952 ms/op
# Warmup Iteration   2: 8.820 ms/op
Iteration   1: 9.297 ms/op
Iteration   2: 8.792 ms/op
Iteration   3: 8.698 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  8.837 ±(99.9%) 0.767 ms/op [Average]
  (min, avg, max) = (8.514, 8.837, 9.297), stdev = 0.274
  CI (99.9%): [8.069, 9.604] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 760.497 ms/op
# Warmup Iteration   2: 316.458 ms/op
Iteration   1: 282.360 ms/op
Iteration   2: 287.428 ms/op
Iteration   3: 315.424 ms/op

# Run progress: 7.64% complete, ETA 00:25:29
# Fork: 2 of 2
# Warmup Iteration   1: 749.632 ms/op
# Warmup Iteration   2: 325.802 ms/op
Iteration   1: 297.494 ms/op
Iteration   2: 277.132 ms/op
Iteration   3: 275.295 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  289.189 ±(99.9%) 42.442 ms/op [Average]
  (min, avg, max) = (275.295, 289.189, 315.424), stdev = 15.135
  CI (99.9%): [246.747, 331.631] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 8.33% complete, ETA 00:25:15
# Fork: 1 of 2
# Warmup Iteration   1: 1183.508 ms/op
# Warmup Iteration   2: 401.659 ms/op
Iteration   1: 353.900 ms/op
Iteration   2: 344.616 ms/op
Iteration   3: 334.421 ms/op

# Run progress: 9.03% complete, ETA 00:25:00
# Fork: 2 of 2
# Warmup Iteration   1: 1161.987 ms/op
# Warmup Iteration   2: 379.699 ms/op
Iteration   1: 377.171 ms/op
Iteration   2: 333.907 ms/op
Iteration   3: 358.254 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  350.378 ±(99.9%) 46.101 ms/op [Average]
  (min, avg, max) = (333.907, 350.378, 377.171), stdev = 16.440
  CI (99.9%): [304.277, 396.480] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 9.72% complete, ETA 00:24:46
# Fork: 1 of 2
# Warmup Iteration   1: 578.206 ms/op
# Warmup Iteration   2: 357.633 ms/op
Iteration   1: 349.544 ms/op
Iteration   2: 344.460 ms/op
Iteration   3: 345.382 ms/op

# Run progress: 10.42% complete, ETA 00:24:30
# Fork: 2 of 2
# Warmup Iteration   1: 694.189 ms/op
# Warmup Iteration   2: 359.294 ms/op
Iteration   1: 342.991 ms/op
Iteration   2: 340.749 ms/op
Iteration   3: 346.769 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  344.982 ±(99.9%) 8.535 ms/op [Average]
  (min, avg, max) = (340.749, 344.982, 349.544), stdev = 3.044
  CI (99.9%): [336.448, 353.517] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 11.11% complete, ETA 00:24:13
# Fork: 1 of 2
# Warmup Iteration   1: 1250.323 ms/op
# Warmup Iteration   2: 776.691 ms/op
Iteration   1: 747.545 ms/op
Iteration   2: 734.717 ms/op
Iteration   3: 797.708 ms/op

# Run progress: 11.81% complete, ETA 00:24:05
# Fork: 2 of 2
# Warmup Iteration   1: 1236.283 ms/op
# Warmup Iteration   2: 785.659 ms/op
Iteration   1: 737.534 ms/op
Iteration   2: 748.357 ms/op
Iteration   3: 717.467 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  747.221 ±(99.9%) 76.136 ms/op [Average]
  (min, avg, max) = (717.467, 747.221, 797.708), stdev = 27.151
  CI (99.9%): [671.086, 823.357] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 12.50% complete, ETA 00:23:56
# Fork: 1 of 2
# Warmup Iteration   1: 0.123 ms/op
# Warmup Iteration   2: 0.087 ms/op
Iteration   1: 0.086 ms/op
Iteration   2: 0.086 ms/op
Iteration   3: 0.086 ms/op

# Run progress: 13.19% complete, ETA 00:23:36
# Fork: 2 of 2
# Warmup Iteration   1: 0.115 ms/op
# Warmup Iteration   2: 0.091 ms/op
Iteration   1: 0.096 ms/op
Iteration   2: 0.095 ms/op
Iteration   3: 0.094 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.090 ±(99.9%) 0.014 ms/op [Average]
  (min, avg, max) = (0.086, 0.090, 0.096), stdev = 0.005
  CI (99.9%): [0.077, 0.104] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 13.89% complete, ETA 00:23:18
# Fork: 1 of 2
# Warmup Iteration   1: 8.570 ms/op
# Warmup Iteration   2: 6.604 ms/op
Iteration   1: 6.698 ms/op
Iteration   2: 6.505 ms/op
Iteration   3: 6.504 ms/op

# Run progress: 14.58% complete, ETA 00:23:00
# Fork: 2 of 2
# Warmup Iteration   1: 7.829 ms/op
# Warmup Iteration   2: 6.444 ms/op
Iteration   1: 6.455 ms/op
Iteration   2: 6.482 ms/op
Iteration   3: 7.131 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  6.629 ±(99.9%) 0.731 ms/op [Average]
  (min, avg, max) = (6.455, 6.629, 7.131), stdev = 0.261
  CI (99.9%): [5.898, 7.360] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 15.28% complete, ETA 00:22:43
# Fork: 1 of 2
# Warmup Iteration   1: 0.840 ms/op
# Warmup Iteration   2: 0.609 ms/op
Iteration   1: 0.612 ms/op
Iteration   2: 0.592 ms/op
Iteration   3: 0.566 ms/op

# Run progress: 15.97% complete, ETA 00:22:27
# Fork: 2 of 2
# Warmup Iteration   1: 0.731 ms/op
# Warmup Iteration   2: 0.556 ms/op
Iteration   1: 0.579 ms/op
Iteration   2: 0.552 ms/op
Iteration   3: 0.563 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.577 ±(99.9%) 0.062 ms/op [Average]
  (min, avg, max) = (0.552, 0.577, 0.612), stdev = 0.022
  CI (99.9%): [0.516, 0.639] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 16.67% complete, ETA 00:22:11
# Fork: 1 of 2
# Warmup Iteration   1: 1.716 ms/op
# Warmup Iteration   2: 1.348 ms/op
Iteration   1: 1.337 ms/op
Iteration   2: 1.327 ms/op
Iteration   3: 1.327 ms/op

# Run progress: 17.36% complete, ETA 00:21:56
# Fork: 2 of 2
# Warmup Iteration   1: 1.665 ms/op
# Warmup Iteration   2: 1.335 ms/op
Iteration   1: 1.506 ms/op
Iteration   2: 1.474 ms/op
Iteration   3: 1.477 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  1.408 ±(99.9%) 0.241 ms/op [Average]
  (min, avg, max) = (1.327, 1.408, 1.506), stdev = 0.086
  CI (99.9%): [1.167, 1.649] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 18.06% complete, ETA 00:21:41
# Fork: 1 of 2
# Warmup Iteration   1: 72.279 ms/op
# Warmup Iteration   2: 31.696 ms/op
Iteration   1: 20.241 ms/op
Iteration   2: 14.063 ms/op
Iteration   3: 13.350 ms/op

# Run progress: 18.75% complete, ETA 00:21:26
# Fork: 2 of 2
# Warmup Iteration   1: 54.290 ms/op
# Warmup Iteration   2: 17.884 ms/op
Iteration   1: 16.434 ms/op
Iteration   2: 15.120 ms/op
Iteration   3: 12.782 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  15.332 ±(99.9%) 7.669 ms/op [Average]
  (min, avg, max) = (12.782, 15.332, 20.241), stdev = 2.735
  CI (99.9%): [7.663, 23.001] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 2370.282 ms/op
# Warmup Iteration   2: 1047.518 ms/op
Iteration   1: 811.195 ms/op
Iteration   2: 803.955 ms/op
Iteration   3: 781.037 ms/op

# Run progress: 20.14% complete, ETA 00:21:05
# Fork: 2 of 2
# Warmup Iteration   1: 2363.381 ms/op
# Warmup Iteration   2: 926.523 ms/op
Iteration   1: 829.105 ms/op
Iteration   2: 806.307 ms/op
Iteration   3: 782.779 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  802.396 ±(99.9%) 50.933 ms/op [Average]
  (min, avg, max) = (781.037, 802.396, 829.105), stdev = 18.163
  CI (99.9%): [751.463, 853.330] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 20.83% complete, ETA 00:21:00
# Fork: 1 of 2
# Warmup Iteration   1: 1363.818 ms/op
# Warmup Iteration   2: 500.366 ms/op
Iteration   1: 422.518 ms/op
Iteration   2: 411.860 ms/op
Iteration   3: 403.177 ms/op

# Run progress: 21.53% complete, ETA 00:20:51
# Fork: 2 of 2
# Warmup Iteration   1: 1289.247 ms/op
# Warmup Iteration   2: 479.909 ms/op
Iteration   1: 416.054 ms/op
Iteration   2: 398.920 ms/op
Iteration   3: 392.076 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  407.434 ±(99.9%) 31.920 ms/op [Average]
  (min, avg, max) = (392.076, 407.434, 422.518), stdev = 11.383
  CI (99.9%): [375.514, 439.355] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 22.22% complete, ETA 00:20:43
# Fork: 1 of 2
# Warmup Iteration   1: 1188.266 ms/op
# Warmup Iteration   2: 461.314 ms/op
Iteration   1: 414.064 ms/op
Iteration   2: 394.203 ms/op
Iteration   3: 396.640 ms/op

# Run progress: 22.92% complete, ETA 00:20:34
# Fork: 2 of 2
# Warmup Iteration   1: 1362.933 ms/op
# Warmup Iteration   2: 472.800 ms/op
Iteration   1: 400.206 ms/op
Iteration   2: 428.275 ms/op
Iteration   3: 395.170 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  404.760 ±(99.9%) 38.236 ms/op [Average]
  (min, avg, max) = (394.203, 404.760, 428.275), stdev = 13.635
  CI (99.9%): [366.524, 442.995] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 23.61% complete, ETA 00:20:25
# Fork: 1 of 2
# Warmup Iteration   1: 1122.649 ms/op
# Warmup Iteration   2: 415.827 ms/op
Iteration   1: 366.603 ms/op
Iteration   2: 358.280 ms/op
Iteration   3: 350.186 ms/op

# Run progress: 24.31% complete, ETA 00:20:13
# Fork: 2 of 2
# Warmup Iteration   1: 1253.931 ms/op
# Warmup Iteration   2: 417.148 ms/op
Iteration   1: 371.062 ms/op
Iteration   2: 349.649 ms/op
Iteration   3: 363.156 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  359.822 ±(99.9%) 24.515 ms/op [Average]
  (min, avg, max) = (349.649, 359.822, 371.062), stdev = 8.742
  CI (99.9%): [335.307, 384.338] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 25.00% complete, ETA 00:20:03
# Fork: 1 of 2
# Warmup Iteration   1: 2358.063 ms/op
# Warmup Iteration   2: 871.522 ms/op
Iteration   1: 733.823 ms/op
Iteration   2: 684.169 ms/op
Iteration   3: 636.549 ms/op

# Run progress: 25.69% complete, ETA 00:19:54
# Fork: 2 of 2
# Warmup Iteration   1: 2368.068 ms/op
# Warmup Iteration   2: 906.648 ms/op
Iteration   1: 701.803 ms/op
Iteration   2: 650.377 ms/op
Iteration   3: 616.401 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  670.520 ±(99.9%) 123.262 ms/op [Average]
  (min, avg, max) = (616.401, 670.520, 733.823), stdev = 43.956
  CI (99.9%): [547.259, 793.782] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 26.39% complete, ETA 00:19:46
# Fork: 1 of 2
# Warmup Iteration   1: 1367.118 ms/op
# Warmup Iteration   2: 483.319 ms/op
Iteration   1: 405.437 ms/op
Iteration   2: 424.751 ms/op
Iteration   3: 396.298 ms/op

# Run progress: 27.08% complete, ETA 00:19:37
# Fork: 2 of 2
# Warmup Iteration   1: 1240.045 ms/op
# Warmup Iteration   2: 466.251 ms/op
Iteration   1: 402.302 ms/op
Iteration   2: 409.426 ms/op
Iteration   3: 391.142 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  404.893 ±(99.9%) 32.819 ms/op [Average]
  (min, avg, max) = (391.142, 404.893, 424.751), stdev = 11.703
  CI (99.9%): [372.074, 437.711] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 27.78% complete, ETA 00:19:26
# Fork: 1 of 2
# Warmup Iteration   1: 1149.673 ms/op
# Warmup Iteration   2: 383.647 ms/op
Iteration   1: 320.951 ms/op
Iteration   2: 317.650 ms/op
Iteration   3: 301.941 ms/op

# Run progress: 28.47% complete, ETA 00:19:16
# Fork: 2 of 2
# Warmup Iteration   1: 1068.418 ms/op
# Warmup Iteration   2: 382.926 ms/op
Iteration   1: 327.640 ms/op
Iteration   2: 331.212 ms/op
Iteration   3: 322.350 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  320.291 ±(99.9%) 28.642 ms/op [Average]
  (min, avg, max) = (301.941, 320.291, 331.212), stdev = 10.214
  CI (99.9%): [291.649, 348.933] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 29.17% complete, ETA 00:19:05
# Fork: 1 of 2
# Warmup Iteration   1: 4381.233 ms/op
# Warmup Iteration   2: 2826.461 ms/op
Iteration   1: 2554.811 ms/op
Iteration   2: 2533.016 ms/op
Iteration   3: 2478.737 ms/op

# Run progress: 29.86% complete, ETA 00:19:03
# Fork: 2 of 2
# Warmup Iteration   1: 4271.374 ms/op
# Warmup Iteration   2: 3037.591 ms/op
Iteration   1: 2510.338 ms/op
Iteration   2: 2549.765 ms/op
Iteration   3: 2550.536 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  2529.534 ±(99.9%) 83.659 ms/op [Average]
  (min, avg, max) = (2478.737, 2529.534, 2554.811), stdev = 29.834
  CI (99.9%): [2445.875, 2613.193] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 30.56% complete, ETA 00:19:00
# Fork: 1 of 2
# Warmup Iteration   1: 2328.728 ms/op
# Warmup Iteration   2: 1091.823 ms/op
Iteration   1: 976.098 ms/op
Iteration   2: 963.026 ms/op
Iteration   3: 949.517 ms/op

# Run progress: 31.25% complete, ETA 00:18:53
# Fork: 2 of 2
# Warmup Iteration   1: 2331.775 ms/op
# Warmup Iteration   2: 1081.980 ms/op
Iteration   1: 1002.973 ms/op
Iteration   2: 953.951 ms/op
Iteration   3: 984.488 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  971.676 ±(99.9%) 56.686 ms/op [Average]
  (min, avg, max) = (949.517, 971.676, 1002.973), stdev = 20.215
  CI (99.9%): [914.990, 1028.361] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 2701.275 ms/op
# Warmup Iteration   2: 1222.008 ms/op
Iteration   1: 980.873 ms/op
Iteration   2: 995.519 ms/op
Iteration   3: 932.956 ms/op

# Run progress: 32.64% complete, ETA 00:18:38
# Fork: 2 of 2
# Warmup Iteration   1: 2734.679 ms/op
# Warmup Iteration   2: 1098.447 ms/op
Iteration   1: 973.620 ms/op
Iteration   2: 949.306 ms/op
Iteration   3: 935.797 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  961.345 ±(99.9%) 72.079 ms/op [Average]
  (min, avg, max) = (932.956, 961.345, 995.519), stdev = 25.704
  CI (99.9%): [889.266, 1033.424] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 33.33% complete, ETA 00:18:30
# Fork: 1 of 2
# Warmup Iteration   1: 2329.648 ms/op
# Warmup Iteration   2: 988.420 ms/op
Iteration   1: 899.771 ms/op
Iteration   2: 861.484 ms/op
Iteration   3: 850.792 ms/op

# Run progress: 34.03% complete, ETA 00:18:22
# Fork: 2 of 2
# Warmup Iteration   1: 2337.023 ms/op
# Warmup Iteration   2: 1060.102 ms/op
Iteration   1: 924.549 ms/op
Iteration   2: 863.516 ms/op
Iteration   3: 858.943 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  876.509 ±(99.9%) 81.404 ms/op [Average]
  (min, avg, max) = (850.792, 876.509, 924.549), stdev = 29.030
  CI (99.9%): [795.105, 957.913] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 34.72% complete, ETA 00:18:12
# Fork: 1 of 2
# Warmup Iteration   1: 5963.226 ms/op
# Warmup Iteration   2: 4249.220 ms/op
Iteration   1: 4025.368 ms/op
Iteration   2: 4045.939 ms/op
Iteration   3: 3883.743 ms/op

# Run progress: 35.42% complete, ETA 00:18:20
# Fork: 2 of 2
# Warmup Iteration   1: 5935.491 ms/op
# Warmup Iteration   2: 4216.365 ms/op
Iteration   1: 4083.342 ms/op
Iteration   2: 4211.660 ms/op
Iteration   3: 4025.030 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  4045.847 ±(99.9%) 296.848 ms/op [Average]
  (min, avg, max) = (3883.743, 4045.847, 4211.660), stdev = 105.859
  CI (99.9%): [3749.000, 4342.695] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 36.11% complete, ETA 00:18:28
# Fork: 1 of 2
# Warmup Iteration   1: 2612.530 ms/op
# Warmup Iteration   2: 1090.899 ms/op
Iteration   1: 980.417 ms/op
Iteration   2: 945.022 ms/op
Iteration   3: 927.688 ms/op

# Run progress: 36.81% complete, ETA 00:18:18
# Fork: 2 of 2
# Warmup Iteration   1: 2487.630 ms/op
# Warmup Iteration   2: 1201.986 ms/op
Iteration   1: 1086.963 ms/op
Iteration   2: 935.254 ms/op
Iteration   3: 934.997 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  968.390 ±(99.9%) 171.124 ms/op [Average]
  (min, avg, max) = (927.688, 968.390, 1086.963), stdev = 61.025
  CI (99.9%): [797.266, 1139.514] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 37.50% complete, ETA 00:18:08
# Fork: 1 of 2
# Warmup Iteration   1: 2383.337 ms/op
# Warmup Iteration   2: 929.789 ms/op
Iteration   1: 931.249 ms/op
Iteration   2: 855.509 ms/op
Iteration   3: 815.441 ms/op

# Run progress: 38.19% complete, ETA 00:17:57
# Fork: 2 of 2
# Warmup Iteration   1: 2410.880 ms/op
# Warmup Iteration   2: 1027.972 ms/op
Iteration   1: 853.664 ms/op
Iteration   2: 869.476 ms/op
Iteration   3: 817.292 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  857.105 ±(99.9%) 118.877 ms/op [Average]
  (min, avg, max) = (815.441, 857.105, 931.249), stdev = 42.393
  CI (99.9%): [738.228, 975.983] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 38.89% complete, ETA 00:17:45
# Fork: 1 of 2
# Warmup Iteration   1: 2424.985 ms/op
# Warmup Iteration   2: 1404.235 ms/op
Iteration   1: 1273.887 ms/op
Iteration   2: 1276.349 ms/op
Iteration   3: 1267.229 ms/op

# Run progress: 39.58% complete, ETA 00:17:35
# Fork: 2 of 2
# Warmup Iteration   1: 2551.805 ms/op
# Warmup Iteration   2: 1333.605 ms/op
Iteration   1: 1265.315 ms/op
Iteration   2: 1246.143 ms/op
Iteration   3: 1238.533 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1261.243 ±(99.9%) 43.156 ms/op [Average]
  (min, avg, max) = (1238.533, 1261.243, 1276.349), stdev = 15.390
  CI (99.9%): [1218.086, 1304.399] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 40.28% complete, ETA 00:17:24
# Fork: 1 of 2
# Warmup Iteration   1: 2822.482 ms/op
# Warmup Iteration   2: 1581.109 ms/op
Iteration   1: 1608.273 ms/op
Iteration   2: 1670.194 ms/op
Iteration   3: 1482.274 ms/op

# Run progress: 40.97% complete, ETA 00:17:17
# Fork: 2 of 2
# Warmup Iteration   1: 2968.545 ms/op
# Warmup Iteration   2: 1605.410 ms/op
Iteration   1: 1498.463 ms/op
Iteration   2: 1505.727 ms/op
Iteration   3: 1525.624 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1548.426 ±(99.9%) 208.434 ms/op [Average]
  (min, avg, max) = (1482.274, 1548.426, 1670.194), stdev = 74.330
  CI (99.9%): [1339.992, 1756.860] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 41.67% complete, ETA 00:17:09
# Fork: 1 of 2
# Warmup Iteration   1: 2874.239 ms/op
# Warmup Iteration   2: 1556.733 ms/op
Iteration   1: 1511.913 ms/op
Iteration   2: 1454.560 ms/op
Iteration   3: 1505.213 ms/op

# Run progress: 42.36% complete, ETA 00:17:01
# Fork: 2 of 2
# Warmup Iteration   1: 2775.191 ms/op
# Warmup Iteration   2: 1573.011 ms/op
Iteration   1: 1473.096 ms/op
Iteration   2: 1532.215 ms/op
Iteration   3: 1658.122 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1522.520 ±(99.9%) 202.038 ms/op [Average]
  (min, avg, max) = (1454.560, 1522.520, 1658.122), stdev = 72.049
  CI (99.9%): [1320.481, 1724.558] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 43.06% complete, ETA 00:16:53
# Fork: 1 of 2
# Warmup Iteration   1: 3181.407 ms/op
# Warmup Iteration   2: 1834.724 ms/op
Iteration   1: 1878.734 ms/op
Iteration   2: 1810.602 ms/op
Iteration   3: 1761.261 ms/op

# Run progress: 43.75% complete, ETA 00:16:47
# Fork: 2 of 2
# Warmup Iteration   1: 3159.296 ms/op
# Warmup Iteration   2: 1861.872 ms/op
Iteration   1: 2038.572 ms/op
Iteration   2: 2014.162 ms/op
Iteration   3: 1951.177 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1909.085 ±(99.9%) 312.391 ms/op [Average]
  (min, avg, max) = (1761.261, 1909.085, 2038.572), stdev = 111.402
  CI (99.9%): [1596.693, 2221.476] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 44.44% complete, ETA 00:16:38
# Fork: 1 of 2
# Warmup Iteration   1: 667.233 ms/op
# Warmup Iteration   2: 276.238 ms/op
Iteration   1: 250.515 ms/op
Iteration   2: 240.917 ms/op
Iteration   3: 220.511 ms/op

# Run progress: 45.14% complete, ETA 00:16:24
# Fork: 2 of 2
# Warmup Iteration   1: 714.216 ms/op
# Warmup Iteration   2: 266.876 ms/op
Iteration   1: 243.026 ms/op
Iteration   2: 240.183 ms/op
Iteration   3: 223.340 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  236.415 ±(99.9%) 33.200 ms/op [Average]
  (min, avg, max) = (220.511, 236.415, 250.515), stdev = 11.840
  CI (99.9%): [203.215, 269.616] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 45.83% complete, ETA 00:16:09
# Fork: 1 of 2
# Warmup Iteration   1: 292.058 ms/op
# Warmup Iteration   2: 89.885 ms/op
Iteration   1: 72.008 ms/op
Iteration   2: 69.485 ms/op
Iteration   3: 71.363 ms/op

# Run progress: 46.53% complete, ETA 00:15:55
# Fork: 2 of 2
# Warmup Iteration   1: 293.810 ms/op
# Warmup Iteration   2: 92.011 ms/op
Iteration   1: 72.022 ms/op
Iteration   2: 66.477 ms/op
Iteration   3: 68.798 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  70.025 ±(99.9%) 6.156 ms/op [Average]
  (min, avg, max) = (66.477, 70.025, 72.022), stdev = 2.195
  CI (99.9%): [63.869, 76.182] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 47.22% complete, ETA 00:15:40
# Fork: 1 of 2
# Warmup Iteration   1: 2703.346 ms/op
# Warmup Iteration   2: 1555.102 ms/op
Iteration   1: 1548.409 ms/op
Iteration   2: 1469.207 ms/op
Iteration   3: 1485.630 ms/op

# Run progress: 47.92% complete, ETA 00:15:31
# Fork: 2 of 2
# Warmup Iteration   1: 2783.577 ms/op
# Warmup Iteration   2: 1554.392 ms/op
Iteration   1: 1482.265 ms/op
Iteration   2: 1469.217 ms/op
Iteration   3: 1485.288 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  1490.003 ±(99.9%) 82.969 ms/op [Average]
  (min, avg, max) = (1469.207, 1490.003, 1548.409), stdev = 29.587
  CI (99.9%): [1407.034, 1572.971] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 48.61% complete, ETA 00:15:21
# Fork: 1 of 2
# Warmup Iteration   1: 6681.292 ms/op
# Warmup Iteration   2: 5319.118 ms/op
Iteration   1: 5291.028 ms/op
Iteration   2: 5107.670 ms/op
Iteration   3: 5212.886 ms/op

# Run progress: 49.31% complete, ETA 00:15:24
# Fork: 2 of 2
# Warmup Iteration   1: 6745.705 ms/op
# Warmup Iteration   2: 5439.298 ms/op
Iteration   1: 5276.374 ms/op
Iteration   2: 5220.972 ms/op
Iteration   3: 5248.593 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  5226.254 ±(99.9%) 183.778 ms/op [Average]
  (min, avg, max) = (5107.670, 5226.254, 5291.028), stdev = 65.537
  CI (99.9%): [5042.476, 5410.031] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 50.00% complete, ETA 00:15:27
# Fork: 1 of 2
# Warmup Iteration   1: <failure>

java.lang.IllegalStateException: debutanizer/INSIDE_OUT: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: INSIDE_OUT
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Inside-out required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 65.975560182 s
  Inside-out model:
    outer flash sweeps: 6
    inner loop iterations: 5
    k-value residual: 0.1669385834805039
    surrogate residual: 0.0
    surrogate resets: 0
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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



# Run progress: 50.69% complete, ETA 00:16:07
# Fork: 2 of 2
# Warmup Iteration   1: <failure>

java.lang.IllegalStateException: debutanizer/INSIDE_OUT: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: INSIDE_OUT
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Inside-out required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 65.324560713 s
  Inside-out model:
    outer flash sweeps: 6
    inner loop iterations: 5
    k-value residual: 0.1669385834805039
    surrogate residual: 0.0
    surrogate resets: 0
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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
# Parameters: (caseName = debutanizer, solver = MATRIX_INSIDE_OUT)

# Run progress: 51.39% complete, ETA 00:16:43
# Fork: 1 of 2
# Warmup Iteration   1: <failure>

java.lang.IllegalStateException: debutanizer/MATRIX_INSIDE_OUT: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: MATRIX_INSIDE_OUT
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Matrix inside-out required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 65.35323485 s
  Inside-out model:
    outer flash sweeps: 6
    inner loop iterations: 5
    k-value residual: 0.1669385834805039
    surrogate residual: 0.0
    surrogate resets: 0
  Matrix inside-out:
    warm start used: false
    warm start bypassed: true
    matrix iterations: 0
    matrix temperature residual: NaN K
    matrix time: 0.0 s
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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



# Run progress: 52.08% complete, ETA 00:17:16
# Fork: 2 of 2
# Warmup Iteration   1: <failure>

java.lang.IllegalStateException: debutanizer/MATRIX_INSIDE_OUT: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: MATRIX_INSIDE_OUT
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Matrix inside-out required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 66.141607921 s
  Inside-out model:
    outer flash sweeps: 6
    inner loop iterations: 5
    k-value residual: 0.1669385834805039
    surrogate residual: 0.0
    surrogate resets: 0
  Matrix inside-out:
    warm start used: false
    warm start bypassed: true
    matrix iterations: 0
    matrix temperature residual: NaN K
    matrix time: 0.0 s
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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
# Parameters: (caseName = debutanizer, solver = NEWTON)

# Run progress: 52.78% complete, ETA 00:17:48
# Fork: 1 of 2
# Warmup Iteration   1: <failure>

java.lang.IllegalStateException: debutanizer/NEWTON: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: NEWTON
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Newton required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 66.87098392 s
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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



# Run progress: 53.47% complete, ETA 00:18:17
# Fork: 2 of 2
# Warmup Iteration   1: <failure>

java.lang.IllegalStateException: debutanizer/NEWTON: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: NEWTON
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Newton required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 66.122249995 s
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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
# Parameters: (caseName = debutanizer, solver = NAPHTALI_SANDHOLM)

# Run progress: 54.17% complete, ETA 00:18:44
# Fork: 1 of 2
# Warmup Iteration   1: 1281.677 ms/op
# Warmup Iteration   2: 673.520 ms/op
Iteration   1: 685.043 ms/op
Iteration   2: 637.378 ms/op
Iteration   3: 619.571 ms/op

# Run progress: 54.86% complete, ETA 00:18:23
# Fork: 2 of 2
# Warmup Iteration   1: 1337.383 ms/op
# Warmup Iteration   2: 692.474 ms/op
Iteration   1: 647.498 ms/op
Iteration   2: 622.100 ms/op
Iteration   3: 616.936 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  638.088 ±(99.9%) 72.473 ms/op [Average]
  (min, avg, max) = (616.936, 638.088, 685.043), stdev = 25.845
  CI (99.9%): [565.615, 710.561] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 55.56% complete, ETA 00:18:02
# Fork: 1 of 2
# Warmup Iteration   1: 49865.192 ms/op
# Warmup Iteration   2: 48656.271 ms/op
Iteration   1: 48644.711 ms/op
Iteration   2: 48686.450 ms/op
Iteration   3: 47614.805 ms/op

# Run progress: 56.25% complete, ETA 00:20:41
# Fork: 2 of 2
# Warmup Iteration   1: 49882.408 ms/op
# Warmup Iteration   2: 48475.273 ms/op
Iteration   1: 48457.074 ms/op
Iteration   2: 48068.818 ms/op
Iteration   3: 48148.653 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  48270.085 ±(99.9%) 1144.792 ms/op [Average]
  (min, avg, max) = (47614.805, 48270.085, 48686.450), stdev = 408.244
  CI (99.9%): [47125.293, 49414.877] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 56.94% complete, ETA 00:23:11
# Fork: 1 of 2
# Warmup Iteration   1: 103167.298 ms/op
# Warmup Iteration   2: 102518.389 ms/op
Iteration   1: 102955.420 ms/op
Iteration   2: 101445.503 ms/op
Iteration   3: 102321.308 ms/op

# Run progress: 57.64% complete, ETA 00:28:49
# Fork: 2 of 2
# Warmup Iteration   1: 101565.790 ms/op
# Warmup Iteration   2: 100239.102 ms/op
Iteration   1: 100146.453 ms/op
Iteration   2: 100983.972 ms/op
Iteration   3: 100905.423 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  101459.680 ±(99.9%) 2870.125 ms/op [Average]
  (min, avg, max) = (100146.453, 101459.680, 102955.420), stdev = 1023.514
  CI (99.9%): [98589.554, 104329.805] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 58.33% complete, ETA 00:34:00
# Fork: 1 of 2
# Warmup Iteration   1: 439.932 ms/op
# Warmup Iteration   2: 188.165 ms/op
Iteration   1: 155.771 ms/op
Iteration   2: 152.097 ms/op
Iteration   3: 160.355 ms/op

# Run progress: 59.03% complete, ETA 00:33:10
# Fork: 2 of 2
# Warmup Iteration   1: 561.042 ms/op
# Warmup Iteration   2: 185.684 ms/op
Iteration   1: 160.230 ms/op
Iteration   2: 155.076 ms/op
Iteration   3: 151.627 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  155.859 ±(99.9%) 10.642 ms/op [Average]
  (min, avg, max) = (151.627, 155.859, 160.355), stdev = 3.795
  CI (99.9%): [145.218, 166.501] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 59.72% complete, ETA 00:32:20
# Fork: 1 of 2
# Warmup Iteration   1: 690.044 ms/op
# Warmup Iteration   2: 222.458 ms/op
Iteration   1: 190.583 ms/op
Iteration   2: 184.201 ms/op
Iteration   3: 185.087 ms/op

# Run progress: 60.42% complete, ETA 00:31:32
# Fork: 2 of 2
# Warmup Iteration   1: 524.655 ms/op
# Warmup Iteration   2: 207.620 ms/op
Iteration   1: 211.972 ms/op
Iteration   2: 210.960 ms/op
Iteration   3: 201.705 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  197.418 ±(99.9%) 35.182 ms/op [Average]
  (min, avg, max) = (184.201, 197.418, 211.972), stdev = 12.546
  CI (99.9%): [162.236, 232.600] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 61.11% complete, ETA 00:30:44
# Fork: 1 of 2
# Warmup Iteration   1: 730.309 ms/op
# Warmup Iteration   2: 216.764 ms/op
Iteration   1: 190.134 ms/op
Iteration   2: 195.280 ms/op
Iteration   3: 186.321 ms/op

# Run progress: 61.81% complete, ETA 00:29:58
# Fork: 2 of 2
# Warmup Iteration   1: 692.371 ms/op
# Warmup Iteration   2: 217.688 ms/op
Iteration   1: 193.663 ms/op
Iteration   2: 187.229 ms/op
Iteration   3: 184.524 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  189.525 ±(99.9%) 11.974 ms/op [Average]
  (min, avg, max) = (184.524, 189.525, 195.280), stdev = 4.270
  CI (99.9%): [177.551, 201.499] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 62.50% complete, ETA 00:29:12
# Fork: 1 of 2
# Warmup Iteration   1: 533.816 ms/op
# Warmup Iteration   2: 188.530 ms/op
Iteration   1: 177.885 ms/op
Iteration   2: 178.759 ms/op
Iteration   3: 155.733 ms/op

# Run progress: 63.19% complete, ETA 00:28:27
# Fork: 2 of 2
# Warmup Iteration   1: 540.146 ms/op
# Warmup Iteration   2: 176.636 ms/op
Iteration   1: 156.926 ms/op
Iteration   2: 176.149 ms/op
Iteration   3: 175.881 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  170.222 ±(99.9%) 30.344 ms/op [Average]
  (min, avg, max) = (155.733, 170.222, 178.759), stdev = 10.821
  CI (99.9%): [139.878, 200.566] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 63.89% complete, ETA 00:27:42
# Fork: 1 of 2
# Warmup Iteration   1: 1002.016 ms/op
# Warmup Iteration   2: 427.120 ms/op
Iteration   1: 324.155 ms/op
Iteration   2: 302.528 ms/op
Iteration   3: 283.813 ms/op

# Run progress: 64.58% complete, ETA 00:26:59
# Fork: 2 of 2
# Warmup Iteration   1: 1076.288 ms/op
# Warmup Iteration   2: 420.190 ms/op
Iteration   1: 309.625 ms/op
Iteration   2: 292.829 ms/op
Iteration   3: 284.722 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  299.612 ±(99.9%) 43.955 ms/op [Average]
  (min, avg, max) = (283.813, 299.612, 324.155), stdev = 15.675
  CI (99.9%): [255.657, 343.567] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 65.28% complete, ETA 00:26:16
# Fork: 1 of 2
# Warmup Iteration   1: 539.039 ms/op
# Warmup Iteration   2: 228.674 ms/op
Iteration   1: 192.899 ms/op
Iteration   2: 192.388 ms/op
Iteration   3: 189.094 ms/op

# Run progress: 65.97% complete, ETA 00:25:34
# Fork: 2 of 2
# Warmup Iteration   1: 703.306 ms/op
# Warmup Iteration   2: 225.387 ms/op
Iteration   1: 206.004 ms/op
Iteration   2: 213.622 ms/op
Iteration   3: 203.631 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  199.606 ±(99.9%) 26.931 ms/op [Average]
  (min, avg, max) = (189.094, 199.606, 213.622), stdev = 9.604
  CI (99.9%): [172.676, 226.537] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 66.67% complete, ETA 00:24:52
# Fork: 1 of 2
# Warmup Iteration   1: 506.162 ms/op
# Warmup Iteration   2: 200.986 ms/op
Iteration   1: 164.298 ms/op
Iteration   2: 151.421 ms/op
Iteration   3: 155.333 ms/op

# Run progress: 67.36% complete, ETA 00:24:11
# Fork: 2 of 2
# Warmup Iteration   1: 553.410 ms/op
# Warmup Iteration   2: 185.065 ms/op
Iteration   1: 171.836 ms/op
Iteration   2: 156.746 ms/op
Iteration   3: 149.978 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  158.269 ±(99.9%) 23.360 ms/op [Average]
  (min, avg, max) = (149.978, 158.269, 171.836), stdev = 8.331
  CI (99.9%): [134.908, 181.629] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 68.06% complete, ETA 00:23:31
# Fork: 1 of 2
# Warmup Iteration   1: 17.606 ms/op
# Warmup Iteration   2: 6.835 ms/op
Iteration   1: 6.533 ms/op
Iteration   2: 7.019 ms/op
Iteration   3: 6.391 ms/op

# Run progress: 68.75% complete, ETA 00:22:52
# Fork: 2 of 2
# Warmup Iteration   1: 22.243 ms/op
# Warmup Iteration   2: 7.075 ms/op
Iteration   1: 6.715 ms/op
Iteration   2: 6.828 ms/op
Iteration   3: 6.386 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  6.645 ±(99.9%) 0.712 ms/op [Average]
  (min, avg, max) = (6.386, 6.645, 7.019), stdev = 0.254
  CI (99.9%): [5.933, 7.358] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 69.44% complete, ETA 00:22:13
# Fork: 1 of 2
# Warmup Iteration   1: 20.647 ms/op
# Warmup Iteration   2: 15.931 ms/op
Iteration   1: 15.080 ms/op
Iteration   2: 15.507 ms/op
Iteration   3: 15.050 ms/op

# Run progress: 70.14% complete, ETA 00:21:35
# Fork: 2 of 2
# Warmup Iteration   1: 18.875 ms/op
# Warmup Iteration   2: 15.122 ms/op
Iteration   1: 16.060 ms/op
Iteration   2: 15.024 ms/op
Iteration   3: 14.978 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  15.283 ±(99.9%) 1.197 ms/op [Average]
  (min, avg, max) = (14.978, 15.283, 16.060), stdev = 0.427
  CI (99.9%): [14.087, 16.480] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 70.83% complete, ETA 00:20:57
# Fork: 1 of 2
# Warmup Iteration   1: 8.481 ms/op
# Warmup Iteration   2: 3.902 ms/op
Iteration   1: 3.304 ms/op
Iteration   2: 3.235 ms/op
Iteration   3: 3.230 ms/op

# Run progress: 71.53% complete, ETA 00:20:20
# Fork: 2 of 2
# Warmup Iteration   1: 6.207 ms/op
# Warmup Iteration   2: 3.480 ms/op
Iteration   1: 3.253 ms/op
Iteration   2: 3.243 ms/op
Iteration   3: 3.410 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  3.279 ±(99.9%) 0.195 ms/op [Average]
  (min, avg, max) = (3.230, 3.279, 3.410), stdev = 0.069
  CI (99.9%): [3.085, 3.474] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 72.22% complete, ETA 00:19:43
# Fork: 1 of 2
# Warmup Iteration   1: 34.591 ms/op
# Warmup Iteration   2: 15.829 ms/op
Iteration   1: 13.735 ms/op
Iteration   2: 13.081 ms/op
Iteration   3: 13.066 ms/op

# Run progress: 72.92% complete, ETA 00:19:07
# Fork: 2 of 2
# Warmup Iteration   1: 28.669 ms/op
# Warmup Iteration   2: 15.368 ms/op
Iteration   1: 13.265 ms/op
Iteration   2: 13.645 ms/op
Iteration   3: 14.788 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  13.597 ±(99.9%) 1.816 ms/op [Average]
  (min, avg, max) = (13.066, 13.597, 14.788), stdev = 0.648
  CI (99.9%): [11.780, 15.413] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 73.61% complete, ETA 00:18:31
# Fork: 1 of 2
# Warmup Iteration   1: 45.650 ms/op
# Warmup Iteration   2: 30.622 ms/op
Iteration   1: 27.797 ms/op
Iteration   2: 25.993 ms/op
Iteration   3: 27.341 ms/op

# Run progress: 74.31% complete, ETA 00:17:56
# Fork: 2 of 2
# Warmup Iteration   1: 39.902 ms/op
# Warmup Iteration   2: 31.310 ms/op
Iteration   1: 27.847 ms/op
Iteration   2: 27.518 ms/op
Iteration   3: 26.157 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  27.109 ±(99.9%) 2.310 ms/op [Average]
  (min, avg, max) = (25.993, 27.109, 27.847), stdev = 0.824
  CI (99.9%): [24.799, 29.419] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 75.00% complete, ETA 00:17:21
# Fork: 1 of 2
# Warmup Iteration   1: 0.071 ms/op
# Warmup Iteration   2: 0.059 ms/op
Iteration   1: 0.059 ms/op
Iteration   2: 0.059 ms/op
Iteration   3: 0.059 ms/op

# Run progress: 75.69% complete, ETA 00:16:47
# Fork: 2 of 2
# Warmup Iteration   1: 0.072 ms/op
# Warmup Iteration   2: 0.061 ms/op
Iteration   1: 0.059 ms/op
Iteration   2: 0.059 ms/op
Iteration   3: 0.059 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.059 ±(99.9%) 0.001 ms/op [Average]
  (min, avg, max) = (0.059, 0.059, 0.059), stdev = 0.001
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

# Run progress: 76.39% complete, ETA 00:16:12
# Fork: 1 of 2
# Warmup Iteration   1: 0.257 ms/op
# Warmup Iteration   2: 0.173 ms/op
Iteration   1: 0.170 ms/op
Iteration   2: 0.171 ms/op
Iteration   3: 0.177 ms/op

# Run progress: 77.08% complete, ETA 00:15:39
# Fork: 2 of 2
# Warmup Iteration   1: 0.280 ms/op
# Warmup Iteration   2: 0.173 ms/op
Iteration   1: 0.177 ms/op
Iteration   2: 0.181 ms/op
Iteration   3: 0.173 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.175 ±(99.9%) 0.012 ms/op [Average]
  (min, avg, max) = (0.170, 0.175, 0.181), stdev = 0.004
  CI (99.9%): [0.163, 0.186] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 77.78% complete, ETA 00:15:05
# Fork: 1 of 2
# Warmup Iteration   1: 0.450 ms/op
# Warmup Iteration   2: 0.307 ms/op
Iteration   1: 0.290 ms/op
Iteration   2: 0.296 ms/op
Iteration   3: 0.297 ms/op

# Run progress: 78.47% complete, ETA 00:14:33
# Fork: 2 of 2
# Warmup Iteration   1: 0.427 ms/op
# Warmup Iteration   2: 0.301 ms/op
Iteration   1: 0.294 ms/op
Iteration   2: 0.297 ms/op
Iteration   3: 0.294 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.295 ±(99.9%) 0.008 ms/op [Average]
  (min, avg, max) = (0.290, 0.295, 0.297), stdev = 0.003
  CI (99.9%): [0.287, 0.303] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 79.17% complete, ETA 00:14:00
# Fork: 1 of 2
# Warmup Iteration   1: 9.248 ms/op
# Warmup Iteration   2: 4.933 ms/op
Iteration   1: 3.354 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     597.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994190754.000 #

Iteration   2: 3.393 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     590.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1995625286.000 #

Iteration   3: 3.286 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     609.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1992403141.000 #


# Run progress: 79.86% complete, ETA 00:13:28
# Fork: 2 of 2
# Warmup Iteration   1: 7.851 ms/op
# Warmup Iteration   2: 3.813 ms/op
Iteration   1: 3.416 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     586.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994054467.000 #

Iteration   2: 3.380 ms/op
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
                 wallNanos:                1997580054.000 #

Iteration   3: 3.429 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     584.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994362443.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  3.376 ±(99.9%) 0.145 ms/op [Average]
  (min, avg, max) = (3.286, 3.376, 3.429), stdev = 0.052
  CI (99.9%): [3.231, 3.522] (assumes normal distribution)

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
  3559.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (584.000, 593.167, 609.000), stdev = 9.065
  CI (99.9%): [3559.000, 3559.000] (assumes normal distribution)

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
  11968216145.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1992403141.000, 1994702690.833, 1997580054.000), stdev = 1744498.330
  CI (99.9%): [11968216145.000, 11968216145.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 80.56% complete, ETA 00:12:56
# Fork: 1 of 2
# Warmup Iteration   1: 20.699 ms/op
# Warmup Iteration   2: 20.674 ms/op
Iteration   1: 13.450 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     149.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1998732392.000 #

Iteration   2: 13.504 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     149.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2007626168.000 #

Iteration   3: 13.517 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     149.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2010710018.000 #


# Run progress: 81.25% complete, ETA 00:12:25
# Fork: 2 of 2
# Warmup Iteration   1: 29.322 ms/op
# Warmup Iteration   2: 16.717 ms/op
Iteration   1: 13.475 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     149.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2002361416.000 #

Iteration   2: 13.461 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     149.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2001514086.000 #

Iteration   3: 13.186 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     152.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2001180461.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  13.432 ±(99.9%) 0.346 ms/op [Average]
  (min, avg, max) = (13.186, 13.432, 13.517), stdev = 0.123
  CI (99.9%): [13.086, 13.778] (assumes normal distribution)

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
  897.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (149.000, 149.500, 152.000), stdev = 1.225
  CI (99.9%): [897.000, 897.000] (assumes normal distribution)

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
  12022124541.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1998732392.000, 2003687423.500, 2010710018.000), stdev = 4519943.178
  CI (99.9%): [12022124541.000, 12022124541.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 81.94% complete, ETA 00:11:54
# Fork: 1 of 2
# Warmup Iteration   1: 39.254 ms/op
# Warmup Iteration   2: 30.595 ms/op
Iteration   1: 26.545 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     76.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2013704184.000 #

Iteration   2: 29.818 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     68.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2019330927.000 #

Iteration   3: 30.341 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     66.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999531099.000 #


# Run progress: 82.64% complete, ETA 00:11:23
# Fork: 2 of 2
# Warmup Iteration   1: 56.753 ms/op
# Warmup Iteration   2: 30.730 ms/op
Iteration   1: 26.872 ms/op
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
                 wallNanos:                2011658688.000 #

Iteration   2: 27.791 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     72.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996548300.000 #

Iteration   3: 27.353 ms/op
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
                 wallNanos:                2020163294.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  28.120 ±(99.9%) 4.443 ms/op [Average]
  (min, avg, max) = (26.545, 28.120, 30.341), stdev = 1.584
  CI (99.9%): [23.677, 32.563] (assumes normal distribution)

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
  431.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (66.000, 71.833, 76.000), stdev = 4.021
  CI (99.9%): [431.000, 431.000] (assumes normal distribution)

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
  12060936492.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1996548300.000, 2010156082.000, 2020163294.000), stdev = 9972270.755
  CI (99.9%): [12060936492.000, 12060936492.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 83.33% complete, ETA 00:10:53
# Fork: 1 of 2
# Warmup Iteration   1: 0.071 ms/op
# Warmup Iteration   2: 0.059 ms/op
Iteration   1: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33927.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1962412435.000 #

Iteration   2: 0.060 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33606.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1961147276.000 #

Iteration   3: 0.058 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     34607.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1962933811.000 #


# Run progress: 84.03% complete, ETA 00:10:23
# Fork: 2 of 2
# Warmup Iteration   1: 0.068 ms/op
# Warmup Iteration   2: 0.058 ms/op
Iteration   1: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33724.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1960489048.000 #

Iteration   2: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33854.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1963268888.000 #

Iteration   3: 0.060 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33419.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1962736663.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.059 ±(99.9%) 0.002 ms/op [Average]
  (min, avg, max) = (0.058, 0.059, 0.060), stdev = 0.001
  CI (99.9%): [0.057, 0.061] (assumes normal distribution)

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
  203137.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (33419.000, 33856.167, 34607.000), stdev = 409.863
  CI (99.9%): [203137.000, 203137.000] (assumes normal distribution)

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
  11772988121.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1960489048.000, 1962164686.833, 1963268888.000), stdev = 1099294.173
  CI (99.9%): [11772988121.000, 11772988121.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 84.72% complete, ETA 00:09:53
# Fork: 1 of 2
# Warmup Iteration   1: 0.284 ms/op
# Warmup Iteration   2: 0.176 ms/op
Iteration   1: 0.179 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11198.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1888415465.000 #

Iteration   2: 0.181 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11080.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1886262756.000 #

Iteration   3: 0.178 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11262.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1887134639.000 #


# Run progress: 85.42% complete, ETA 00:09:23
# Fork: 2 of 2
# Warmup Iteration   1: 0.278 ms/op
# Warmup Iteration   2: 0.175 ms/op
Iteration   1: 0.173 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11538.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1880382139.000 #

Iteration   2: 0.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11405.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1879676282.000 #

Iteration   3: 0.175 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11407.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1880417070.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.177 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.173, 0.177, 0.181), stdev = 0.003
  CI (99.9%): [0.170, 0.184] (assumes normal distribution)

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
  67890.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (11080.000, 11315.000, 11538.000), stdev = 166.142
  CI (99.9%): [67890.000, 67890.000] (assumes normal distribution)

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
  11302288351.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1879676282.000, 1883714725.167, 1888415465.000), stdev = 3964212.661
  CI (99.9%): [11302288351.000, 11302288351.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 86.11% complete, ETA 00:08:54
# Fork: 1 of 2
# Warmup Iteration   1: 0.463 ms/op
# Warmup Iteration   2: 0.325 ms/op
Iteration   1: 0.291 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6870.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1878710732.000 #

Iteration   2: 0.295 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6781.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1879413672.000 #

Iteration   3: 0.292 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6855.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1879797696.000 #


# Run progress: 86.81% complete, ETA 00:08:25
# Fork: 2 of 2
# Warmup Iteration   1: 0.515 ms/op
# Warmup Iteration   2: 0.312 ms/op
Iteration   1: 0.291 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6883.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1881827449.000 #

Iteration   2: 0.295 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6780.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1882514551.000 #

Iteration   3: 0.289 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6918.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1882438599.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.292 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.289, 0.292, 0.295), stdev = 0.002
  CI (99.9%): [0.285, 0.299] (assumes normal distribution)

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
  41087.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (6780.000, 6847.833, 6918.000), stdev = 56.162
  CI (99.9%): [41087.000, 41087.000] (assumes normal distribution)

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
  11284702699.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1878710732.000, 1880783783.167, 1882514551.000), stdev = 1671545.677
  CI (99.9%): [11284702699.000, 11284702699.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 87.50% complete, ETA 00:07:57
# Fork: 1 of 2
# Warmup Iteration   1: 37772.906 ms/op
# Warmup Iteration   2: 35198.530 ms/op
Iteration   1: 34886.094 ms/op
Iteration   2: 34743.214 ms/op
Iteration   3: 34429.223 ms/op

# Run progress: 88.19% complete, ETA 00:07:50
# Fork: 2 of 2
# Warmup Iteration   1: 37496.913 ms/op
# Warmup Iteration   2: 35266.031 ms/op
Iteration   1: 34969.760 ms/op
Iteration   2: 35306.670 ms/op
Iteration   3: 35257.966 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  34932.155 ±(99.9%) 920.346 ms/op [Average]
  (min, avg, max) = (34429.223, 34932.155, 35306.670), stdev = 328.204
  CI (99.9%): [34011.809, 35852.501] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 88.89% complete, ETA 00:07:42
# Fork: 1 of 2
# Warmup Iteration   1: 5861.133 ms/op
# Warmup Iteration   2: 3423.228 ms/op
Iteration   1: 5220.874 ms/op
Iteration   2: 2972.881 ms/op
Iteration   3: 3856.550 ms/op

# Run progress: 89.58% complete, ETA 00:07:35
# Fork: 2 of 2
# Warmup Iteration   1: 5844.241 ms/op
# Warmup Iteration   2: 3508.222 ms/op
Iteration   1: 5484.775 ms/op
Iteration   2: 2932.024 ms/op
Iteration   3: 3641.442 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  4018.091 ±(99.9%) 3081.498 ms/op [Average]
  (min, avg, max) = (2932.024, 4018.091, 5484.775), stdev = 1098.892
  CI (99.9%): [936.593, 7099.589] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 90.28% complete, ETA 00:07:25
# Fork: 1 of 2
# Warmup Iteration   1: 3265.488 ms/op
# Warmup Iteration   2: 1637.122 ms/op
Iteration   1: 1445.801 ms/op
Iteration   2: 1467.290 ms/op
Iteration   3: 1462.469 ms/op

# Run progress: 90.97% complete, ETA 00:06:52
# Fork: 2 of 2
# Warmup Iteration   1: 3475.336 ms/op
# Warmup Iteration   2: 1600.293 ms/op
Iteration   1: 1573.112 ms/op
Iteration   2: 1415.159 ms/op
Iteration   3: 1415.148 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1463.163 ±(99.9%) 163.595 ms/op [Average]
  (min, avg, max) = (1415.148, 1463.163, 1573.112), stdev = 58.340
  CI (99.9%): [1299.568, 1626.758] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 91.67% complete, ETA 00:06:19
# Fork: 1 of 2
# Warmup Iteration   1: Dec 14, 2026 6:09:41 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 14, 2026 6:09:41 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.874 ms/op
# Warmup Iteration   2: 2.664 ms/op
Iteration   1: 2.672 ms/op
Iteration   2: 2.639 ms/op
Iteration   3: 2.646 ms/op

# Run progress: 92.36% complete, ETA 00:05:45
# Fork: 2 of 2
# Warmup Iteration   1: Dec 14, 2026 6:09:52 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 14, 2026 6:09:52 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
4.139 ms/op
# Warmup Iteration   2: 3.021 ms/op
Iteration   1: 2.904 ms/op
Iteration   2: 2.717 ms/op
Iteration   3: 2.712 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  2.715 ±(99.9%) 0.275 ms/op [Average]
  (min, avg, max) = (2.639, 2.715, 2.904), stdev = 0.098
  CI (99.9%): [2.440, 2.990] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 93.06% complete, ETA 00:05:12
# Fork: 1 of 2
# Warmup Iteration   1: 13.713 ms/op
# Warmup Iteration   2: 12.618 ms/op
Iteration   1: 13.226 ms/op
Iteration   2: 13.746 ms/op
Iteration   3: 13.845 ms/op

# Run progress: 93.75% complete, ETA 00:04:40
# Fork: 2 of 2
# Warmup Iteration   1: 16.194 ms/op
# Warmup Iteration   2: 13.097 ms/op
Iteration   1: 12.423 ms/op
Iteration   2: 12.447 ms/op
Iteration   3: 12.482 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  13.028 ±(99.9%) 1.871 ms/op [Average]
  (min, avg, max) = (12.423, 13.028, 13.845), stdev = 0.667
  CI (99.9%): [11.157, 14.899] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 94.44% complete, ETA 00:04:07
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻³ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op

# Run progress: 95.14% complete, ETA 00:03:35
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

# Run progress: 95.83% complete, ETA 00:03:04
# Fork: 1 of 2
# Warmup Iteration   1: 45.845 ms/op
# Warmup Iteration   2: 38.862 ms/op
Iteration   1: 40.542 ms/op
Iteration   2: 42.760 ms/op
Iteration   3: 41.356 ms/op

# Run progress: 96.53% complete, ETA 00:02:32
# Fork: 2 of 2
# Warmup Iteration   1: 49.639 ms/op
# Warmup Iteration   2: 39.609 ms/op
Iteration   1: 40.659 ms/op
Iteration   2: 38.226 ms/op
Iteration   3: 39.295 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  40.473 ±(99.9%) 4.431 ms/op [Average]
  (min, avg, max) = (38.226, 40.473, 42.760), stdev = 1.580
  CI (99.9%): [36.041, 44.904] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 97.22% complete, ETA 00:02:01
# Fork: 1 of 2
# Warmup Iteration   1: 7.844 ms/op
# Warmup Iteration   2: 6.759 ms/op
Iteration   1: 6.249 ms/op
Iteration   2: 6.228 ms/op
Iteration   3: 6.341 ms/op

# Run progress: 97.92% complete, ETA 00:01:30
# Fork: 2 of 2
# Warmup Iteration   1: 7.884 ms/op
# Warmup Iteration   2: 6.707 ms/op
Iteration   1: 6.367 ms/op
Iteration   2: 6.745 ms/op
Iteration   3: 6.335 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  6.377 ±(99.9%) 0.528 ms/op [Average]
  (min, avg, max) = (6.228, 6.377, 6.745), stdev = 0.188
  CI (99.9%): [5.850, 6.905] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 98.61% complete, ETA 00:01:00
# Fork: 1 of 2
# Warmup Iteration   1: 82.469 ms/op
# Warmup Iteration   2: 70.569 ms/op
Iteration   1: 72.352 ms/op
Iteration   2: 71.920 ms/op
Iteration   3: 71.464 ms/op

# Run progress: 99.31% complete, ETA 00:00:30
# Fork: 2 of 2
# Warmup Iteration   1: 78.274 ms/op
# Warmup Iteration   2: 74.902 ms/op
Iteration   1: 74.255 ms/op
Iteration   2: 82.369 ms/op
Iteration   3: 79.373 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  75.289 ±(99.9%) 12.695 ms/op [Average]
  (min, avg, max) = (71.464, 75.289, 82.369), stdev = 4.527
  CI (99.9%): [62.594, 87.984] (assumes normal distribution)


# Run complete. Total time: 01:11:45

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
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           12.748 ±    0.621  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.773 ±    0.048  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            5.224 ±    0.688  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            5.278 ±    0.221  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            8.837 ±    0.767  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          289.189 ±   42.442  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          350.378 ±   46.101  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          344.982 ±    8.535  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          747.221 ±   76.136  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.090 ±    0.014  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            6.629 ±    0.731  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.577 ±    0.062  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.408 ±    0.241  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           15.332 ±    7.669  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          802.396 ±   50.933  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          407.434 ±   31.920  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          404.760 ±   38.236  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          359.822 ±   24.515  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          670.520 ±  123.262  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          404.893 ±   32.819  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          320.291 ±   28.642  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6         2529.534 ±   83.659  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          971.676 ±   56.686  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          961.345 ±   72.079  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          876.509 ±   81.404  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6         4045.847 ±  296.848  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          968.390 ±  171.124  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          857.105 ±  118.877  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6         1261.243 ±   43.156  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6         1548.426 ±  208.434  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6         1522.520 ±  202.038  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6         1909.085 ±  312.391  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          236.415 ±   33.200  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           70.025 ±    6.156  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6         1490.003 ±   82.969  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6         5226.254 ±  183.778  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          638.088 ±   72.473  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6        48270.085 ± 1144.792  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6       101459.680 ± 2870.125  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          155.859 ±   10.642  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          197.418 ±   35.182  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          189.525 ±   11.974  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          170.222 ±   30.344  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          299.612 ±   43.955  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          199.606 ±   26.931  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          158.269 ±   23.360  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            6.645 ±    0.712  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           15.283 ±    1.197  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            3.279 ±    0.195  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           13.597 ±    1.816  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           27.109 ±    2.310  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.059 ±    0.001  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.175 ±    0.012  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.295 ±    0.008  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            3.376 ±    0.145  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         3559.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11968216145.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           13.432 ±    0.346  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          897.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  12022124541.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           28.120 ±    4.443  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          431.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12060936492.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.059 ±    0.002  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       203137.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11772988121.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.177 ±    0.007  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6        67890.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11302288351.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.292 ±    0.007  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        41087.000                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                 #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11284702699.000                 #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6        34932.155 ±  920.346  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         4018.091 ± 3081.498  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1463.163 ±  163.595  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            2.715 ±    0.275  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           13.028 ±    1.871  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻⁴             ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           40.473 ±    4.431  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            6.377 ±    0.528  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           75.289 ±   12.695  ms/op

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
# Warmup Iteration   1: 36519.694 ms/op
Iteration   1: 33974.245 ms/op
Iteration   2: 34038.495 ms/op
Iteration   3: 33506.534 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  33839.758 ±(99.9%) 5297.307 ms/op [Average]
  (min, avg, max) = (33506.534, 33839.758, 34038.495), stdev = 290.363
  CI (99.9%): [28542.451, 39137.065] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:13:49
# Fork: 1 of 1
# Warmup Iteration   1: 124221.822 ms/op
Iteration   1: 120969.377 ms/op
Iteration   2: 121741.831 ms/op
Iteration   3: 122657.281 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  121789.497 ±(99.9%) 15415.226 ms/op [Average]
  (min, avg, max) = (120969.377, 121789.497, 122657.281), stdev = 844.961
  CI (99.9%): [106374.271, 137204.722] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:26:10
# Fork: 1 of 1
# Warmup Iteration   1: 15073.608 ms/op
Iteration   1: 10831.113 ms/op
Iteration   2: 11020.626 ms/op
Iteration   3: 11042.732 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  10964.824 ±(99.9%) 2122.175 ms/op [Average]
  (min, avg, max) = (10831.113, 10964.824, 11042.732), stdev = 116.324
  CI (99.9%): [8842.649, 13086.999] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:15:02
# Fork: 1 of 1
# Warmup Iteration   1: 13014.776 ms/op
Iteration   1: 11060.455 ms/op
Iteration   2: 11020.213 ms/op
Iteration   3: 10795.596 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  10958.755 ±(99.9%) 2603.830 ms/op [Average]
  (min, avg, max) = (10795.596, 10958.755, 11060.455), stdev = 142.725
  CI (99.9%): [8354.925, 13562.585] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:09:03
# Fork: 1 of 1
# Warmup Iteration   1: 15333.439 ms/op
Iteration   1: 12174.637 ms/op
Iteration   2: 12306.295 ms/op
Iteration   3: 12135.607 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  12205.513 ±(99.9%) 1631.625 ms/op [Average]
  (min, avg, max) = (12135.607, 12205.513, 12306.295), stdev = 89.435
  CI (99.9%): [10573.888, 13837.138] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:05:10
# Fork: 1 of 1
# Warmup Iteration   1: 21692.424 ms/op
Iteration   1: 17252.036 ms/op
Iteration   2: 17104.991 ms/op
Iteration   3: 17009.691 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  17122.239 ±(99.9%) 2227.374 ms/op [Average]
  (min, avg, max) = (17009.691, 17122.239, 17252.036), stdev = 122.090
  CI (99.9%): [14894.865, 19349.613] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:02:21
# Fork: 1 of 1
# Warmup Iteration   1: 45031.282 ms/op
Iteration   1: 43712.723 ms/op
Iteration   2: 43389.192 ms/op
Iteration   3: 43495.115 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  43532.344 ±(99.9%) 3009.252 ms/op [Average]
  (min, avg, max) = (43389.192, 43532.344, 43712.723), stdev = 164.947
  CI (99.9%): [40523.092, 46541.595] (assumes normal distribution)


# Run complete. Total time: 00:17:05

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   33839.758 ±  5297.307  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  121789.497 ± 15415.226  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3   10964.824 ±  2122.175  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   10958.755 ±  2603.830  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   12205.513 ±  1631.625  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   17122.239 ±  2227.374  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   43532.344 ±  3009.252  ms/op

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
[INFO] Total time:  5.644 s
[INFO] Finished at: 2026-12-14T18:29:07Z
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
[INFO] Total time:  8.778 s
[INFO] Finished at: 2026-12-14T18:29:16Z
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
# Warmup Iteration   1: 15.284 ms/op
# Warmup Iteration   2: 12.679 ms/op
Iteration   1: 12.616 ms/op
Iteration   2: 12.494 ms/op
Iteration   3: 12.788 ms/op

# Run progress: 0.69% complete, ETA 00:27:24
# Fork: 2 of 2
# Warmup Iteration   1: 15.880 ms/op
# Warmup Iteration   2: 13.590 ms/op
Iteration   1: 12.503 ms/op
Iteration   2: 12.907 ms/op
Iteration   3: 12.470 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.phAndPsFlashWellFluid":
  12.630 ±(99.9%) 0.505 ms/op [Average]
  (min, avg, max) = (12.470, 12.630, 12.907), stdev = 0.180
  CI (99.9%): [12.125, 13.134] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 1.39% complete, ETA 00:27:12
# Fork: 1 of 2
# Warmup Iteration   1: 1.162 ms/op
# Warmup Iteration   2: 0.791 ms/op
Iteration   1: 0.780 ms/op
Iteration   2: 0.775 ms/op
Iteration   3: 0.768 ms/op

# Run progress: 2.08% complete, ETA 00:27:04
# Fork: 2 of 2
# Warmup Iteration   1: 1.067 ms/op
# Warmup Iteration   2: 0.801 ms/op
Iteration   1: 0.780 ms/op
Iteration   2: 0.780 ms/op
Iteration   3: 0.782 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashLeanGas":
  0.778 ±(99.9%) 0.015 ms/op [Average]
  (min, avg, max) = (0.768, 0.778, 0.782), stdev = 0.005
  CI (99.9%): [0.763, 0.792] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 2.78% complete, ETA 00:26:51
# Fork: 1 of 2
# Warmup Iteration   1: 7.712 ms/op
# Warmup Iteration   2: 5.876 ms/op
Iteration   1: 5.273 ms/op
Iteration   2: 5.011 ms/op
Iteration   3: 4.891 ms/op

# Run progress: 3.47% complete, ETA 00:26:37
# Fork: 2 of 2
# Warmup Iteration   1: 9.112 ms/op
# Warmup Iteration   2: 5.375 ms/op
Iteration   1: 5.313 ms/op
Iteration   2: 5.572 ms/op
Iteration   3: 5.185 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidPr":
  5.207 ±(99.9%) 0.672 ms/op [Average]
  (min, avg, max) = (4.891, 5.207, 5.572), stdev = 0.240
  CI (99.9%): [4.535, 5.879] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 4.17% complete, ETA 00:26:29
# Fork: 1 of 2
# Warmup Iteration   1: 8.836 ms/op
# Warmup Iteration   2: 5.504 ms/op
Iteration   1: 5.419 ms/op
Iteration   2: 5.428 ms/op
Iteration   3: 5.872 ms/op

# Run progress: 4.86% complete, ETA 00:26:19
# Fork: 2 of 2
# Warmup Iteration   1: 11.243 ms/op
# Warmup Iteration   2: 5.578 ms/op
Iteration   1: 5.769 ms/op
Iteration   2: 5.382 ms/op
Iteration   3: 5.325 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidSrk":
  5.532 ±(99.9%) 0.641 ms/op [Average]
  (min, avg, max) = (5.325, 5.532, 5.872), stdev = 0.229
  CI (99.9%): [4.892, 6.173] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 5.56% complete, ETA 00:26:12
# Fork: 1 of 2
# Warmup Iteration   1: 13.143 ms/op
# Warmup Iteration   2: 9.266 ms/op
Iteration   1: 8.734 ms/op
Iteration   2: 8.953 ms/op
Iteration   3: 9.335 ms/op

# Run progress: 6.25% complete, ETA 00:25:59
# Fork: 2 of 2
# Warmup Iteration   1: 12.618 ms/op
# Warmup Iteration   2: 9.225 ms/op
Iteration   1: 8.950 ms/op
Iteration   2: 9.081 ms/op
Iteration   3: 9.368 ms/op


Result "com.equinor.neqsim.benchmark.flash.FlashBenchmark.tpFlashWellFluidWithProperties":
  9.070 ±(99.9%) 0.687 ms/op [Average]
  (min, avg, max) = (8.734, 9.070, 9.368), stdev = 0.245
  CI (99.9%): [8.383, 9.757] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 6.94% complete, ETA 00:25:48
# Fork: 1 of 2
# Warmup Iteration   1: 1038.036 ms/op
# Warmup Iteration   2: 322.771 ms/op
Iteration   1: 309.240 ms/op
Iteration   2: 306.764 ms/op
Iteration   3: 283.304 ms/op

# Run progress: 7.64% complete, ETA 00:25:31
# Fork: 2 of 2
# Warmup Iteration   1: 752.303 ms/op
# Warmup Iteration   2: 325.206 ms/op
Iteration   1: 313.741 ms/op
Iteration   2: 304.452 ms/op
Iteration   3: 311.885 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash.testFlash":
  304.898 ±(99.9%) 31.122 ms/op [Average]
  (min, avg, max) = (283.304, 304.898, 313.741), stdev = 11.098
  CI (99.9%): [273.776, 336.019] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 8.33% complete, ETA 00:25:16
# Fork: 1 of 2
# Warmup Iteration   1: 2230.036 ms/op
# Warmup Iteration   2: 814.975 ms/op
Iteration   1: 628.507 ms/op
Iteration   2: 610.376 ms/op
Iteration   3: 620.718 ms/op

# Run progress: 9.03% complete, ETA 00:25:13
# Fork: 2 of 2
# Warmup Iteration   1: 1407.676 ms/op
# Warmup Iteration   2: 756.150 ms/op
Iteration   1: 607.865 ms/op
Iteration   2: 622.995 ms/op
Iteration   3: 591.448 ms/op


Result "com.equinor.neqsim.benchmark.flash.TPflash_UMR.testFlash_UMR":
  613.651 ±(99.9%) 37.520 ms/op [Average]
  (min, avg, max) = (591.448, 613.651, 628.507), stdev = 13.380
  CI (99.9%): [576.132, 651.171] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 9.72% complete, ETA 00:25:11
# Fork: 1 of 2
# Warmup Iteration   1: 681.879 ms/op
# Warmup Iteration   2: 374.006 ms/op
Iteration   1: 363.636 ms/op
Iteration   2: 342.002 ms/op
Iteration   3: 359.433 ms/op

# Run progress: 10.42% complete, ETA 00:24:53
# Fork: 2 of 2
# Warmup Iteration   1: 675.330 ms/op
# Warmup Iteration   2: 381.498 ms/op
Iteration   1: 360.133 ms/op
Iteration   2: 342.914 ms/op
Iteration   3: 350.577 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState":
  353.116 ±(99.9%) 26.121 ms/op [Average]
  (min, avg, max) = (342.002, 353.116, 363.636), stdev = 9.315
  CI (99.9%): [326.995, 379.237] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 11.11% complete, ETA 00:24:36
# Fork: 1 of 2
# Warmup Iteration   1: 1237.705 ms/op
# Warmup Iteration   2: 779.635 ms/op
Iteration   1: 736.834 ms/op
Iteration   2: 737.925 ms/op
Iteration   3: 733.946 ms/op

# Run progress: 11.81% complete, ETA 00:24:25
# Fork: 2 of 2
# Warmup Iteration   1: 1235.158 ms/op
# Warmup Iteration   2: 844.815 ms/op
Iteration   1: 730.541 ms/op
Iteration   2: 767.894 ms/op
Iteration   3: 721.831 ms/op


Result "com.equinor.neqsim.benchmark.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState":
  738.162 ±(99.9%) 43.952 ms/op [Average]
  (min, avg, max) = (721.831, 738.162, 767.894), stdev = 15.674
  CI (99.9%): [694.210, 782.114] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 12.50% complete, ETA 00:24:16
# Fork: 1 of 2
# Warmup Iteration   1: 0.119 ms/op
# Warmup Iteration   2: 0.089 ms/op
Iteration   1: 0.087 ms/op
Iteration   2: 0.091 ms/op
Iteration   3: 0.091 ms/op

# Run progress: 13.19% complete, ETA 00:23:55
# Fork: 2 of 2
# Warmup Iteration   1: 0.119 ms/op
# Warmup Iteration   2: 0.092 ms/op
Iteration   1: 0.087 ms/op
Iteration   2: 0.087 ms/op
Iteration   3: 0.092 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  0.089 ±(99.9%) 0.007 ms/op [Average]
  (min, avg, max) = (0.087, 0.089, 0.092), stdev = 0.003
  CI (99.9%): [0.082, 0.096] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 13.89% complete, ETA 00:23:36
# Fork: 1 of 2
# Warmup Iteration   1: 8.863 ms/op
# Warmup Iteration   2: 6.717 ms/op
Iteration   1: 6.802 ms/op
Iteration   2: 6.666 ms/op
Iteration   3: 6.674 ms/op

# Run progress: 14.58% complete, ETA 00:23:17
# Fork: 2 of 2
# Warmup Iteration   1: 8.117 ms/op
# Warmup Iteration   2: 6.749 ms/op
Iteration   1: 6.772 ms/op
Iteration   2: 6.635 ms/op
Iteration   3: 7.101 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.dataReconciliation":
  6.775 ±(99.9%) 0.483 ms/op [Average]
  (min, avg, max) = (6.635, 6.775, 7.101), stdev = 0.172
  CI (99.9%): [6.292, 7.258] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 15.28% complete, ETA 00:23:00
# Fork: 1 of 2
# Warmup Iteration   1: 0.772 ms/op
# Warmup Iteration   2: 0.571 ms/op
Iteration   1: 0.572 ms/op
Iteration   2: 0.584 ms/op
Iteration   3: 0.579 ms/op

# Run progress: 15.97% complete, ETA 00:22:42
# Fork: 2 of 2
# Warmup Iteration   1: 0.755 ms/op
# Warmup Iteration   2: 0.603 ms/op
Iteration   1: 0.568 ms/op
Iteration   2: 0.583 ms/op
Iteration   3: 0.569 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine":
  0.576 ±(99.9%) 0.020 ms/op [Average]
  (min, avg, max) = (0.568, 0.576, 0.584), stdev = 0.007
  CI (99.9%): [0.556, 0.596] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 16.67% complete, ETA 00:22:26
# Fork: 1 of 2
# Warmup Iteration   1: 1.736 ms/op
# Warmup Iteration   2: 1.368 ms/op
Iteration   1: 1.474 ms/op
Iteration   2: 1.354 ms/op
Iteration   3: 1.381 ms/op

# Run progress: 17.36% complete, ETA 00:22:10
# Fork: 2 of 2
# Warmup Iteration   1: 1.848 ms/op
# Warmup Iteration   2: 1.486 ms/op
Iteration   1: 1.457 ms/op
Iteration   2: 1.486 ms/op
Iteration   3: 1.425 ms/op


Result "com.equinor.neqsim.benchmark.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential":
  1.429 ±(99.9%) 0.149 ms/op [Average]
  (min, avg, max) = (1.354, 1.429, 1.486), stdev = 0.053
  CI (99.9%): [1.280, 1.578] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 18.06% complete, ETA 00:21:54
# Fork: 1 of 2
# Warmup Iteration   1: 87.672 ms/op
# Warmup Iteration   2: 24.315 ms/op
Iteration   1: 18.907 ms/op
Iteration   2: 13.642 ms/op
Iteration   3: 13.417 ms/op

# Run progress: 18.75% complete, ETA 00:21:39
# Fork: 2 of 2
# Warmup Iteration   1: 84.544 ms/op
# Warmup Iteration   2: 32.092 ms/op
Iteration   1: 24.371 ms/op
Iteration   2: 15.157 ms/op
Iteration   3: 13.643 ms/op


Result "com.equinor.neqsim.benchmark.process.Compressor_Benchmark.compressorprocess":
  16.523 ±(99.9%) 12.247 ms/op [Average]
  (min, avg, max) = (13.417, 16.523, 24.371), stdev = 4.368
  CI (99.9%): [4.275, 28.770] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 19.44% complete, ETA 00:21:25
# Fork: 1 of 2
# Warmup Iteration   1: 745.966 ms/op
# Warmup Iteration   2: 222.961 ms/op
Iteration   1: 191.407 ms/op
Iteration   2: 185.448 ms/op
Iteration   3: 175.276 ms/op

# Run progress: 20.14% complete, ETA 00:21:12
# Fork: 2 of 2
# Warmup Iteration   1: 694.870 ms/op
# Warmup Iteration   2: 238.219 ms/op
Iteration   1: 195.952 ms/op
Iteration   2: 173.495 ms/op
Iteration   3: 176.285 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  182.977 ±(99.9%) 26.291 ms/op [Average]
  (min, avg, max) = (173.495, 182.977, 195.952), stdev = 9.376
  CI (99.9%): [156.686, 209.268] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 20.83% complete, ETA 00:21:00
# Fork: 1 of 2
# Warmup Iteration   1: 1028.566 ms/op
# Warmup Iteration   2: 373.853 ms/op
Iteration   1: 330.191 ms/op
Iteration   2: 307.189 ms/op
Iteration   3: 299.638 ms/op

# Run progress: 21.53% complete, ETA 00:20:49
# Fork: 2 of 2
# Warmup Iteration   1: 1153.856 ms/op
# Warmup Iteration   2: 381.903 ms/op
Iteration   1: 301.982 ms/op
Iteration   2: 315.408 ms/op
Iteration   3: 295.458 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  308.311 ±(99.9%) 35.710 ms/op [Average]
  (min, avg, max) = (295.458, 308.311, 330.191), stdev = 12.735
  CI (99.9%): [272.601, 344.021] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 22.22% complete, ETA 00:20:38
# Fork: 1 of 2
# Warmup Iteration   1: 1054.408 ms/op
# Warmup Iteration   2: 364.536 ms/op
Iteration   1: 318.123 ms/op
Iteration   2: 301.070 ms/op
Iteration   3: 304.111 ms/op

# Run progress: 22.92% complete, ETA 00:20:27
# Fork: 2 of 2
# Warmup Iteration   1: 1074.926 ms/op
# Warmup Iteration   2: 359.468 ms/op
Iteration   1: 314.667 ms/op
Iteration   2: 297.346 ms/op
Iteration   3: 294.431 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  304.958 ±(99.9%) 26.666 ms/op [Average]
  (min, avg, max) = (294.431, 304.958, 318.123), stdev = 9.509
  CI (99.9%): [278.292, 331.625] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 23.61% complete, ETA 00:20:15
# Fork: 1 of 2
# Warmup Iteration   1: 1090.881 ms/op
# Warmup Iteration   2: 304.841 ms/op
Iteration   1: 253.345 ms/op
Iteration   2: 250.931 ms/op
Iteration   3: 237.618 ms/op

# Run progress: 24.31% complete, ETA 00:20:03
# Fork: 2 of 2
# Warmup Iteration   1: 1057.400 ms/op
# Warmup Iteration   2: 289.616 ms/op
Iteration   1: 257.426 ms/op
Iteration   2: 256.560 ms/op
Iteration   3: 265.465 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  253.558 ±(99.9%) 25.907 ms/op [Average]
  (min, avg, max) = (237.618, 253.558, 265.465), stdev = 9.239
  CI (99.9%): [227.651, 279.464] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 25.00% complete, ETA 00:19:51
# Fork: 1 of 2
# Warmup Iteration   1: 2002.364 ms/op
# Warmup Iteration   2: 599.277 ms/op
Iteration   1: 459.302 ms/op
Iteration   2: 419.155 ms/op
Iteration   3: 403.547 ms/op

# Run progress: 25.69% complete, ETA 00:19:40
# Fork: 2 of 2
# Warmup Iteration   1: 2058.159 ms/op
# Warmup Iteration   2: 514.330 ms/op
Iteration   1: 532.673 ms/op
Iteration   2: 405.173 ms/op
Iteration   3: 387.928 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  434.630 ±(99.9%) 150.883 ms/op [Average]
  (min, avg, max) = (387.928, 434.630, 532.673), stdev = 53.806
  CI (99.9%): [283.747, 585.513] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 26.39% complete, ETA 00:19:28
# Fork: 1 of 2
# Warmup Iteration   1: 1054.901 ms/op
# Warmup Iteration   2: 376.577 ms/op
Iteration   1: 326.212 ms/op
Iteration   2: 303.807 ms/op
Iteration   3: 294.628 ms/op

# Run progress: 27.08% complete, ETA 00:19:17
# Fork: 2 of 2
# Warmup Iteration   1: 1156.350 ms/op
# Warmup Iteration   2: 366.573 ms/op
Iteration   1: 323.125 ms/op
Iteration   2: 295.442 ms/op
Iteration   3: 291.053 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  305.711 ±(99.9%) 42.901 ms/op [Average]
  (min, avg, max) = (291.053, 305.711, 326.212), stdev = 15.299
  CI (99.9%): [262.810, 348.612] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 27.78% complete, ETA 00:19:06
# Fork: 1 of 2
# Warmup Iteration   1: 1055.959 ms/op
# Warmup Iteration   2: 303.814 ms/op
Iteration   1: 251.151 ms/op
Iteration   2: 240.176 ms/op
Iteration   3: 228.166 ms/op

# Run progress: 28.47% complete, ETA 00:18:54
# Fork: 2 of 2
# Warmup Iteration   1: 1137.051 ms/op
# Warmup Iteration   2: 278.573 ms/op
Iteration   1: 247.995 ms/op
Iteration   2: 236.126 ms/op
Iteration   3: 246.754 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.deethanizer":
  241.728 ±(99.9%) 24.157 ms/op [Average]
  (min, avg, max) = (228.166, 241.728, 251.151), stdev = 8.614
  CI (99.9%): [217.572, 265.885] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 29.17% complete, ETA 00:18:44
# Fork: 1 of 2
# Warmup Iteration   1: 2186.200 ms/op
# Warmup Iteration   2: 756.949 ms/op
Iteration   1: 613.387 ms/op
Iteration   2: 580.464 ms/op
Iteration   3: 590.741 ms/op

# Run progress: 29.86% complete, ETA 00:18:35
# Fork: 2 of 2
# Warmup Iteration   1: 2012.183 ms/op
# Warmup Iteration   2: 688.394 ms/op
Iteration   1: 618.186 ms/op
Iteration   2: 573.454 ms/op
Iteration   3: 581.750 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  592.997 ±(99.9%) 52.023 ms/op [Average]
  (min, avg, max) = (573.454, 592.997, 618.186), stdev = 18.552
  CI (99.9%): [540.975, 645.020] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 30.56% complete, ETA 00:18:25
# Fork: 1 of 2
# Warmup Iteration   1: 2314.438 ms/op
# Warmup Iteration   2: 886.091 ms/op
Iteration   1: 747.588 ms/op
Iteration   2: 724.238 ms/op
Iteration   3: 693.386 ms/op

# Run progress: 31.25% complete, ETA 00:18:15
# Fork: 2 of 2
# Warmup Iteration   1: 2421.760 ms/op
# Warmup Iteration   2: 799.335 ms/op
Iteration   1: 741.726 ms/op
Iteration   2: 725.535 ms/op
Iteration   3: 693.998 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  721.078 ±(99.9%) 64.669 ms/op [Average]
  (min, avg, max) = (693.386, 721.078, 747.588), stdev = 23.062
  CI (99.9%): [656.410, 785.747] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 31.94% complete, ETA 00:18:05
# Fork: 1 of 2
# Warmup Iteration   1: 2425.305 ms/op
# Warmup Iteration   2: 845.589 ms/op
Iteration   1: 712.991 ms/op
Iteration   2: 714.032 ms/op
Iteration   3: 702.945 ms/op

# Run progress: 32.64% complete, ETA 00:17:55
# Fork: 2 of 2
# Warmup Iteration   1: 2391.972 ms/op
# Warmup Iteration   2: 847.710 ms/op
Iteration   1: 727.251 ms/op
Iteration   2: 702.302 ms/op
Iteration   3: 695.161 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  709.114 ±(99.9%) 31.906 ms/op [Average]
  (min, avg, max) = (695.161, 709.114, 727.251), stdev = 11.378
  CI (99.9%): [677.208, 741.020] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 33.33% complete, ETA 00:17:45
# Fork: 1 of 2
# Warmup Iteration   1: 2237.905 ms/op
# Warmup Iteration   2: 755.750 ms/op
Iteration   1: 655.984 ms/op
Iteration   2: 638.578 ms/op
Iteration   3: 625.806 ms/op

# Run progress: 34.03% complete, ETA 00:17:36
# Fork: 2 of 2
# Warmup Iteration   1: 2125.243 ms/op
# Warmup Iteration   2: 763.261 ms/op
Iteration   1: 673.841 ms/op
Iteration   2: 644.188 ms/op
Iteration   3: 635.808 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  645.701 ±(99.9%) 47.660 ms/op [Average]
  (min, avg, max) = (625.806, 645.701, 673.841), stdev = 16.996
  CI (99.9%): [598.041, 693.361] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 34.72% complete, ETA 00:17:26
# Fork: 1 of 2
# Warmup Iteration   1: 2541.393 ms/op
# Warmup Iteration   2: 1030.840 ms/op
Iteration   1: 904.209 ms/op
Iteration   2: 823.525 ms/op
Iteration   3: 805.022 ms/op

# Run progress: 35.42% complete, ETA 00:17:17
# Fork: 2 of 2
# Warmup Iteration   1: 2680.703 ms/op
# Warmup Iteration   2: 1122.225 ms/op
Iteration   1: 1006.591 ms/op
Iteration   2: 863.807 ms/op
Iteration   3: 764.748 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  861.317 ±(99.9%) 240.812 ms/op [Average]
  (min, avg, max) = (764.748, 861.317, 1006.591), stdev = 85.876
  CI (99.9%): [620.505, 1102.129] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 36.11% complete, ETA 00:17:08
# Fork: 1 of 2
# Warmup Iteration   1: 2337.764 ms/op
# Warmup Iteration   2: 840.985 ms/op
Iteration   1: 748.659 ms/op
Iteration   2: 717.744 ms/op
Iteration   3: 711.212 ms/op

# Run progress: 36.81% complete, ETA 00:16:57
# Fork: 2 of 2
# Warmup Iteration   1: 2492.987 ms/op
# Warmup Iteration   2: 813.242 ms/op
Iteration   1: 722.409 ms/op
Iteration   2: 715.794 ms/op
Iteration   3: 698.418 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  719.039 ±(99.9%) 46.711 ms/op [Average]
  (min, avg, max) = (698.418, 719.039, 748.659), stdev = 16.658
  CI (99.9%): [672.328, 765.750] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 37.50% complete, ETA 00:16:47
# Fork: 1 of 2
# Warmup Iteration   1: 2189.122 ms/op
# Warmup Iteration   2: 821.143 ms/op
Iteration   1: 672.424 ms/op
Iteration   2: 669.099 ms/op
Iteration   3: 647.040 ms/op

# Run progress: 38.19% complete, ETA 00:16:36
# Fork: 2 of 2
# Warmup Iteration   1: 2164.109 ms/op
# Warmup Iteration   2: 848.939 ms/op
Iteration   1: 657.834 ms/op
Iteration   2: 644.133 ms/op
Iteration   3: 690.533 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  663.511 ±(99.9%) 48.890 ms/op [Average]
  (min, avg, max) = (644.133, 663.511, 690.533), stdev = 17.435
  CI (99.9%): [614.620, 712.401] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 38.89% complete, ETA 00:16:27
# Fork: 1 of 2
# Warmup Iteration   1: 296.904 ms/op
# Warmup Iteration   2: 89.630 ms/op
Iteration   1: 70.293 ms/op
Iteration   2: 69.112 ms/op
Iteration   3: 62.130 ms/op

# Run progress: 39.58% complete, ETA 00:16:14
# Fork: 2 of 2
# Warmup Iteration   1: 300.263 ms/op
# Warmup Iteration   2: 84.295 ms/op
Iteration   1: 69.753 ms/op
Iteration   2: 68.537 ms/op
Iteration   3: 64.941 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  67.461 ±(99.9%) 9.036 ms/op [Average]
  (min, avg, max) = (62.130, 67.461, 70.293), stdev = 3.222
  CI (99.9%): [58.425, 76.497] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 40.28% complete, ETA 00:16:02
# Fork: 1 of 2
# Warmup Iteration   1: 767.463 ms/op
# Warmup Iteration   2: 251.129 ms/op
Iteration   1: 229.609 ms/op
Iteration   2: 219.175 ms/op
Iteration   3: 227.271 ms/op

# Run progress: 40.97% complete, ETA 00:15:51
# Fork: 2 of 2
# Warmup Iteration   1: 731.761 ms/op
# Warmup Iteration   2: 286.406 ms/op
Iteration   1: 230.928 ms/op
Iteration   2: 224.420 ms/op
Iteration   3: 217.736 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  224.857 ±(99.9%) 15.280 ms/op [Average]
  (min, avg, max) = (217.736, 224.857, 230.928), stdev = 5.449
  CI (99.9%): [209.577, 240.136] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 41.67% complete, ETA 00:15:39
# Fork: 1 of 2
# Warmup Iteration   1: 701.215 ms/op
# Warmup Iteration   2: 287.240 ms/op
Iteration   1: 228.860 ms/op
Iteration   2: 235.821 ms/op
Iteration   3: 241.955 ms/op

# Run progress: 42.36% complete, ETA 00:15:27
# Fork: 2 of 2
# Warmup Iteration   1: 1087.448 ms/op
# Warmup Iteration   2: 297.036 ms/op
Iteration   1: 236.000 ms/op
Iteration   2: 227.550 ms/op
Iteration   3: 220.661 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  231.808 ±(99.9%) 21.272 ms/op [Average]
  (min, avg, max) = (220.661, 231.808, 241.955), stdev = 7.586
  CI (99.9%): [210.536, 253.080] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 43.06% complete, ETA 00:15:15
# Fork: 1 of 2
# Warmup Iteration   1: 343.182 ms/op
# Warmup Iteration   2: 119.792 ms/op
Iteration   1: 106.923 ms/op
Iteration   2: 111.700 ms/op
Iteration   3: 114.303 ms/op

# Run progress: 43.75% complete, ETA 00:15:03
# Fork: 2 of 2
# Warmup Iteration   1: 426.712 ms/op
# Warmup Iteration   2: 131.826 ms/op
Iteration   1: 110.621 ms/op
Iteration   2: 109.834 ms/op
Iteration   3: 106.701 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  110.014 ±(99.9%) 8.144 ms/op [Average]
  (min, avg, max) = (106.701, 110.014, 114.303), stdev = 2.904
  CI (99.9%): [101.870, 118.158] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 44.44% complete, ETA 00:14:51
# Fork: 1 of 2
# Warmup Iteration   1: 106.646 ms/op
# Warmup Iteration   2: 28.208 ms/op
Iteration   1: 28.863 ms/op
Iteration   2: 18.611 ms/op
Iteration   3: 15.843 ms/op

# Run progress: 45.14% complete, ETA 00:14:39
# Fork: 2 of 2
# Warmup Iteration   1: 117.960 ms/op
# Warmup Iteration   2: 29.111 ms/op
Iteration   1: 21.517 ms/op
Iteration   2: 21.374 ms/op
Iteration   3: 18.572 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  20.796 ±(99.9%) 12.552 ms/op [Average]
  (min, avg, max) = (15.843, 20.796, 28.863), stdev = 4.476
  CI (99.9%): [8.244, 33.349] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 45.83% complete, ETA 00:14:27
# Fork: 1 of 2
# Warmup Iteration   1: 182.645 ms/op
# Warmup Iteration   2: 44.873 ms/op
Iteration   1: 38.785 ms/op
Iteration   2: 34.608 ms/op
Iteration   3: 32.203 ms/op

# Run progress: 46.53% complete, ETA 00:14:15
# Fork: 2 of 2
# Warmup Iteration   1: 207.898 ms/op
# Warmup Iteration   2: 48.341 ms/op
Iteration   1: 40.552 ms/op
Iteration   2: 37.168 ms/op
Iteration   3: 33.679 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  36.166 ±(99.9%) 8.993 ms/op [Average]
  (min, avg, max) = (32.203, 36.166, 40.552), stdev = 3.207
  CI (99.9%): [27.173, 45.158] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 47.22% complete, ETA 00:14:03
# Fork: 1 of 2
# Warmup Iteration   1: 100.840 ms/op
# Warmup Iteration   2: 23.672 ms/op
Iteration   1: 17.718 ms/op
Iteration   2: 16.279 ms/op
Iteration   3: 16.835 ms/op

# Run progress: 47.92% complete, ETA 00:13:51
# Fork: 2 of 2
# Warmup Iteration   1: 106.422 ms/op
# Warmup Iteration   2: 34.060 ms/op
Iteration   1: 26.239 ms/op
Iteration   2: 24.455 ms/op
Iteration   3: 18.350 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  19.979 ±(99.9%) 11.934 ms/op [Average]
  (min, avg, max) = (16.279, 19.979, 26.239), stdev = 4.256
  CI (99.9%): [8.045, 31.914] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 48.61% complete, ETA 00:13:39
# Fork: 1 of 2
# Warmup Iteration   1: 698.235 ms/op
# Warmup Iteration   2: 232.471 ms/op
Iteration   1: 203.926 ms/op
Iteration   2: 195.191 ms/op
Iteration   3: 209.518 ms/op

# Run progress: 49.31% complete, ETA 00:13:28
# Fork: 2 of 2
# Warmup Iteration   1: 753.839 ms/op
# Warmup Iteration   2: 231.871 ms/op
Iteration   1: 202.529 ms/op
Iteration   2: 196.048 ms/op
Iteration   3: 194.635 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  200.308 ±(99.9%) 16.795 ms/op [Average]
  (min, avg, max) = (194.635, 200.308, 209.518), stdev = 5.989
  CI (99.9%): [183.513, 217.103] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 50.00% complete, ETA 00:13:17
# Fork: 1 of 2
# Warmup Iteration   1: 1056.636 ms/op
# Warmup Iteration   2: 401.418 ms/op
Iteration   1: 352.904 ms/op
Iteration   2: 348.277 ms/op
Iteration   3: 327.205 ms/op

# Run progress: 50.69% complete, ETA 00:13:06
# Fork: 2 of 2
# Warmup Iteration   1: 1062.078 ms/op
# Warmup Iteration   2: 364.232 ms/op
Iteration   1: 315.592 ms/op
Iteration   2: 329.825 ms/op
Iteration   3: 341.727 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  335.922 ±(99.9%) 39.681 ms/op [Average]
  (min, avg, max) = (315.592, 335.922, 352.904), stdev = 14.151
  CI (99.9%): [296.241, 375.602] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 51.39% complete, ETA 00:12:55
# Fork: 1 of 2
# Warmup Iteration   1: 1144.529 ms/op
# Warmup Iteration   2: 378.033 ms/op
Iteration   1: 321.768 ms/op
Iteration   2: 325.012 ms/op
Iteration   3: 312.391 ms/op

# Run progress: 52.08% complete, ETA 00:12:44
# Fork: 2 of 2
# Warmup Iteration   1: 1130.008 ms/op
# Warmup Iteration   2: 384.360 ms/op
Iteration   1: 339.270 ms/op
Iteration   2: 316.978 ms/op
Iteration   3: 314.826 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  321.708 ±(99.9%) 27.357 ms/op [Average]
  (min, avg, max) = (312.391, 321.708, 339.270), stdev = 9.756
  CI (99.9%): [294.351, 349.064] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 52.78% complete, ETA 00:12:33
# Fork: 1 of 2
# Warmup Iteration   1: 1045.957 ms/op
# Warmup Iteration   2: 355.496 ms/op
Iteration   1: 302.602 ms/op
Iteration   2: 297.118 ms/op
Iteration   3: 301.005 ms/op

# Run progress: 53.47% complete, ETA 00:12:22
# Fork: 2 of 2
# Warmup Iteration   1: 1034.330 ms/op
# Warmup Iteration   2: 347.478 ms/op
Iteration   1: 307.753 ms/op
Iteration   2: 325.246 ms/op
Iteration   3: 302.863 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  306.098 ±(99.9%) 28.004 ms/op [Average]
  (min, avg, max) = (297.118, 306.098, 325.246), stdev = 9.986
  CI (99.9%): [278.094, 334.101] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 143.327 ms/op
# Warmup Iteration   2: 42.666 ms/op
Iteration   1: 29.132 ms/op
Iteration   2: 28.781 ms/op
Iteration   3: 21.112 ms/op

# Run progress: 54.86% complete, ETA 00:11:59
# Fork: 2 of 2
# Warmup Iteration   1: 145.309 ms/op
# Warmup Iteration   2: 46.067 ms/op
Iteration   1: 34.529 ms/op
Iteration   2: 22.459 ms/op
Iteration   3: 20.800 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  26.135 ±(99.9%) 15.545 ms/op [Average]
  (min, avg, max) = (20.800, 26.135, 34.529), stdev = 5.543
  CI (99.9%): [10.591, 41.680] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 55.56% complete, ETA 00:11:47
# Fork: 1 of 2
# Warmup Iteration   1: 429.906 ms/op
# Warmup Iteration   2: 160.334 ms/op
Iteration   1: 139.759 ms/op
Iteration   2: 119.430 ms/op
Iteration   3: 119.576 ms/op

# Run progress: 56.25% complete, ETA 00:11:35
# Fork: 2 of 2
# Warmup Iteration   1: 523.590 ms/op
# Warmup Iteration   2: 163.200 ms/op
Iteration   1: 127.489 ms/op
Iteration   2: 120.676 ms/op
Iteration   3: 118.591 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  124.253 ±(99.9%) 23.154 ms/op [Average]
  (min, avg, max) = (118.591, 124.253, 139.759), stdev = 8.257
  CI (99.9%): [101.100, 147.407] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 120.554 ms/op
# Warmup Iteration   2: 37.264 ms/op
Iteration   1: 27.672 ms/op
Iteration   2: 31.420 ms/op
Iteration   3: 24.019 ms/op

# Run progress: 57.64% complete, ETA 00:11:12
# Fork: 2 of 2
# Warmup Iteration   1: 127.558 ms/op
# Warmup Iteration   2: 29.962 ms/op
Iteration   1: 23.956 ms/op
Iteration   2: 23.456 ms/op
Iteration   3: 23.382 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  25.651 ±(99.9%) 9.118 ms/op [Average]
  (min, avg, max) = (23.382, 25.651, 31.420), stdev = 3.251
  CI (99.9%): [16.533, 34.769] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 260.235 ms/op
# Warmup Iteration   2: 91.853 ms/op
Iteration   1: 68.753 ms/op
Iteration   2: 65.055 ms/op
Iteration   3: 63.031 ms/op

# Run progress: 59.03% complete, ETA 00:10:50
# Fork: 2 of 2
# Warmup Iteration   1: 291.249 ms/op
# Warmup Iteration   2: 94.246 ms/op
Iteration   1: 71.636 ms/op
Iteration   2: 64.898 ms/op
Iteration   3: 61.759 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  65.855 ±(99.9%) 10.352 ms/op [Average]
  (min, avg, max) = (61.759, 65.855, 71.636), stdev = 3.692
  CI (99.9%): [55.503, 76.207] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 59.72% complete, ETA 00:10:39
# Fork: 1 of 2
# Warmup Iteration   1: 500.280 ms/op
# Warmup Iteration   2: 163.059 ms/op
Iteration   1: 138.473 ms/op
Iteration   2: 135.002 ms/op
Iteration   3: 135.359 ms/op

# Run progress: 60.42% complete, ETA 00:10:27
# Fork: 2 of 2
# Warmup Iteration   1: 502.856 ms/op
# Warmup Iteration   2: 162.566 ms/op
Iteration   1: 139.652 ms/op
Iteration   2: 140.393 ms/op
Iteration   3: 138.432 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  137.885 ±(99.9%) 6.238 ms/op [Average]
  (min, avg, max) = (135.002, 137.885, 140.393), stdev = 2.225
  CI (99.9%): [131.647, 144.123] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 61.11% complete, ETA 00:10:16
# Fork: 1 of 2
# Warmup Iteration   1: 542.645 ms/op
# Warmup Iteration   2: 168.555 ms/op
Iteration   1: 141.538 ms/op
Iteration   2: 137.331 ms/op
Iteration   3: 139.680 ms/op

# Run progress: 61.81% complete, ETA 00:10:05
# Fork: 2 of 2
# Warmup Iteration   1: 528.069 ms/op
# Warmup Iteration   2: 163.171 ms/op
Iteration   1: 136.928 ms/op
Iteration   2: 138.442 ms/op
Iteration   3: 135.078 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  138.166 ±(99.9%) 6.333 ms/op [Average]
  (min, avg, max) = (135.078, 138.166, 141.538), stdev = 2.258
  CI (99.9%): [131.833, 144.499] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 62.50% complete, ETA 00:09:54
# Fork: 1 of 2
# Warmup Iteration   1: 427.039 ms/op
# Warmup Iteration   2: 133.810 ms/op
Iteration   1: 119.143 ms/op
Iteration   2: 112.113 ms/op
Iteration   3: 117.665 ms/op

# Run progress: 63.19% complete, ETA 00:09:42
# Fork: 2 of 2
# Warmup Iteration   1: 355.271 ms/op
# Warmup Iteration   2: 127.837 ms/op
Iteration   1: 121.874 ms/op
Iteration   2: 118.112 ms/op
Iteration   3: 112.067 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  116.829 ±(99.9%) 11.081 ms/op [Average]
  (min, avg, max) = (112.067, 116.829, 121.874), stdev = 3.952
  CI (99.9%): [105.748, 127.910] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 63.89% complete, ETA 00:09:31
# Fork: 1 of 2
# Warmup Iteration   1: 736.448 ms/op
# Warmup Iteration   2: 250.194 ms/op
Iteration   1: 217.035 ms/op
Iteration   2: 182.007 ms/op
Iteration   3: 176.224 ms/op

# Run progress: 64.58% complete, ETA 00:09:20
# Fork: 2 of 2
# Warmup Iteration   1: 1051.655 ms/op
# Warmup Iteration   2: 286.490 ms/op
Iteration   1: 235.058 ms/op
Iteration   2: 182.385 ms/op
Iteration   3: 177.180 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  194.982 ±(99.9%) 69.691 ms/op [Average]
  (min, avg, max) = (176.224, 194.982, 235.058), stdev = 24.853
  CI (99.9%): [125.290, 264.673] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 65.28% complete, ETA 00:09:09
# Fork: 1 of 2
# Warmup Iteration   1: 507.501 ms/op
# Warmup Iteration   2: 161.902 ms/op
Iteration   1: 148.369 ms/op
Iteration   2: 148.533 ms/op
Iteration   3: 136.718 ms/op

# Run progress: 65.97% complete, ETA 00:08:57
# Fork: 2 of 2
# Warmup Iteration   1: 518.296 ms/op
# Warmup Iteration   2: 163.020 ms/op
Iteration   1: 143.002 ms/op
Iteration   2: 138.044 ms/op
Iteration   3: 137.114 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  141.963 ±(99.9%) 15.444 ms/op [Average]
  (min, avg, max) = (136.718, 141.963, 148.533), stdev = 5.508
  CI (99.9%): [126.519, 157.407] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 515.406 ms/op
# Warmup Iteration   2: 146.740 ms/op
Iteration   1: 119.812 ms/op
Iteration   2: 110.274 ms/op
Iteration   3: 116.207 ms/op

# Run progress: 67.36% complete, ETA 00:08:35
# Fork: 2 of 2
# Warmup Iteration   1: 528.546 ms/op
# Warmup Iteration   2: 138.268 ms/op
Iteration   1: 121.608 ms/op
Iteration   2: 107.941 ms/op
Iteration   3: 110.697 ms/op


Result "com.equinor.neqsim.benchmark.process.DistillationSolverBenchmark.representativeColumn":
  114.423 ±(99.9%) 15.712 ms/op [Average]
  (min, avg, max) = (107.941, 114.423, 121.608), stdev = 5.603
  CI (99.9%): [98.711, 130.135] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 20.936 ms/op
# Warmup Iteration   2: 7.267 ms/op
Iteration   1: 6.865 ms/op
Iteration   2: 7.362 ms/op
Iteration   3: 6.604 ms/op

# Run progress: 68.75% complete, ETA 00:08:13
# Fork: 2 of 2
# Warmup Iteration   1: 17.460 ms/op
# Warmup Iteration   2: 7.129 ms/op
Iteration   1: 6.585 ms/op
Iteration   2: 6.996 ms/op
Iteration   3: 6.789 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsParallel":
  6.867 ±(99.9%) 0.810 ms/op [Average]
  (min, avg, max) = (6.585, 6.867, 7.362), stdev = 0.289
  CI (99.9%): [6.057, 7.677] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 24.012 ms/op
# Warmup Iteration   2: 15.620 ms/op
Iteration   1: 15.501 ms/op
Iteration   2: 16.038 ms/op
Iteration   3: 16.167 ms/op

# Run progress: 70.14% complete, ETA 00:07:52
# Fork: 2 of 2
# Warmup Iteration   1: 23.838 ms/op
# Warmup Iteration   2: 16.299 ms/op
Iteration   1: 15.617 ms/op
Iteration   2: 15.356 ms/op
Iteration   3: 15.624 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.compressorsSerial":
  15.717 ±(99.9%) 0.887 ms/op [Average]
  (min, avg, max) = (15.356, 15.717, 16.167), stdev = 0.316
  CI (99.9%): [14.830, 16.604] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 8.444 ms/op
# Warmup Iteration   2: 3.953 ms/op
Iteration   1: 3.406 ms/op
Iteration   2: 3.350 ms/op
Iteration   3: 3.499 ms/op

# Run progress: 71.53% complete, ETA 00:07:31
# Fork: 2 of 2
# Warmup Iteration   1: 6.695 ms/op
# Warmup Iteration   2: 4.044 ms/op
Iteration   1: 3.494 ms/op
Iteration   2: 3.455 ms/op
Iteration   3: 3.401 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  3.434 ±(99.9%) 0.164 ms/op [Average]
  (min, avg, max) = (3.350, 3.434, 3.499), stdev = 0.059
  CI (99.9%): [3.270, 3.599] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 35.276 ms/op
# Warmup Iteration   2: 24.245 ms/op
Iteration   1: 15.053 ms/op
Iteration   2: 13.663 ms/op
Iteration   3: 14.616 ms/op

# Run progress: 72.92% complete, ETA 00:07:09
# Fork: 2 of 2
# Warmup Iteration   1: 21.864 ms/op
# Warmup Iteration   2: 16.992 ms/op
Iteration   1: 13.605 ms/op
Iteration   2: 13.395 ms/op
Iteration   3: 14.639 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  14.162 ±(99.9%) 1.933 ms/op [Average]
  (min, avg, max) = (13.395, 14.162, 15.053), stdev = 0.689
  CI (99.9%): [12.229, 16.095] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 57.705 ms/op
# Warmup Iteration   2: 32.075 ms/op
Iteration   1: 29.628 ms/op
Iteration   2: 28.944 ms/op
Iteration   3: 27.197 ms/op

# Run progress: 74.31% complete, ETA 00:06:48
# Fork: 2 of 2
# Warmup Iteration   1: 47.464 ms/op
# Warmup Iteration   2: 39.723 ms/op
Iteration   1: 29.720 ms/op
Iteration   2: 27.103 ms/op
Iteration   3: 27.476 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  28.345 ±(99.9%) 3.436 ms/op [Average]
  (min, avg, max) = (27.103, 28.345, 29.720), stdev = 1.225
  CI (99.9%): [24.908, 31.781] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 75.00% complete, ETA 00:06:37
# Fork: 1 of 2
# Warmup Iteration   1: 0.071 ms/op
# Warmup Iteration   2: 0.061 ms/op
Iteration   1: 0.061 ms/op
Iteration   2: 0.061 ms/op
Iteration   3: 0.060 ms/op

# Run progress: 75.69% complete, ETA 00:06:26
# Fork: 2 of 2
# Warmup Iteration   1: 0.071 ms/op
# Warmup Iteration   2: 0.060 ms/op
Iteration   1: 0.060 ms/op
Iteration   2: 0.060 ms/op
Iteration   3: 0.060 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.060 ±(99.9%) 0.002 ms/op [Average]
  (min, avg, max) = (0.060, 0.060, 0.061), stdev = 0.001
  CI (99.9%): [0.059, 0.062] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 76.39% complete, ETA 00:06:15
# Fork: 1 of 2
# Warmup Iteration   1: 0.273 ms/op
# Warmup Iteration   2: 0.180 ms/op
Iteration   1: 0.193 ms/op
Iteration   2: 0.179 ms/op
Iteration   3: 0.178 ms/op

# Run progress: 77.08% complete, ETA 00:06:05
# Fork: 2 of 2
# Warmup Iteration   1: 0.293 ms/op
# Warmup Iteration   2: 0.184 ms/op
Iteration   1: 0.185 ms/op
Iteration   2: 0.178 ms/op
Iteration   3: 0.182 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.182 ±(99.9%) 0.016 ms/op [Average]
  (min, avg, max) = (0.178, 0.182, 0.193), stdev = 0.006
  CI (99.9%): [0.166, 0.199] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 0.477 ms/op
# Warmup Iteration   2: 0.321 ms/op
Iteration   1: 0.311 ms/op
Iteration   2: 0.304 ms/op
Iteration   3: 0.313 ms/op

# Run progress: 78.47% complete, ETA 00:05:43
# Fork: 2 of 2
# Warmup Iteration   1: 0.446 ms/op
# Warmup Iteration   2: 0.315 ms/op
Iteration   1: 0.306 ms/op
Iteration   2: 0.300 ms/op
Iteration   3: 0.314 ms/op


Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.framework":
  0.308 ±(99.9%) 0.015 ms/op [Average]
  (min, avg, max) = (0.300, 0.308, 0.314), stdev = 0.005
  CI (99.9%): [0.293, 0.323] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 79.17% complete, ETA 00:05:32
# Fork: 1 of 2
# Warmup Iteration   1: 7.124 ms/op
# Warmup Iteration   2: 4.686 ms/op
Iteration   1: 3.421 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     585.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1993245188.000 #

Iteration   2: 3.554 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     563.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994355257.000 #

Iteration   3: 3.719 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     539.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1996210568.000 #


# Run progress: 79.86% complete, ETA 00:05:21
# Fork: 2 of 2
# Warmup Iteration   1: 7.976 ms/op
# Warmup Iteration   2: 4.191 ms/op
Iteration   1: 3.520 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     569.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1993958010.000 #

Iteration   2: 3.376 ms/op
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
                 wallNanos:                1994218204.000 #

Iteration   3: 3.360 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     596.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1994364052.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  3.492 ±(99.9%) 0.381 ms/op [Average]
  (min, avg, max) = (3.360, 3.492, 3.719), stdev = 0.136
  CI (99.9%): [3.111, 3.872] (assumes normal distribution)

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
  3445.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (539.000, 574.167, 596.000), stdev = 21.619
  CI (99.9%): [3445.000, 3445.000] (assumes normal distribution)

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
  11966351279.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1993245188.000, 1994391879.833, 1996210568.000), stdev = 984179.938
  CI (99.9%): [11966351279.000, 11966351279.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 80.56% complete, ETA 00:05:10
# Fork: 1 of 2
# Warmup Iteration   1: 21.088 ms/op
# Warmup Iteration   2: 16.692 ms/op
Iteration   1: 14.150 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     142.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2001791893.000 #

Iteration   2: 13.735 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     146.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999370106.000 #

Iteration   3: 13.581 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     148.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2006509005.000 #


# Run progress: 81.25% complete, ETA 00:04:59
# Fork: 2 of 2
# Warmup Iteration   1: 26.722 ms/op
# Warmup Iteration   2: 14.481 ms/op
Iteration   1: 13.646 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     147.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999064038.000 #

Iteration   2: 14.149 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     142.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2003972644.000 #

Iteration   3: 13.446 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     149.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1999902951.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  13.785 ±(99.9%) 0.836 ms/op [Average]
  (min, avg, max) = (13.446, 13.785, 14.150), stdev = 0.298
  CI (99.9%): [12.949, 14.620] (assumes normal distribution)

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
  874.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (142.000, 145.667, 149.000), stdev = 3.011
  CI (99.9%): [874.000, 874.000] (assumes normal distribution)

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
  12010610637.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1999064038.000, 2001768439.500, 2006509005.000), stdev = 2962359.438
  CI (99.9%): [12010610637.000, 12010610637.000] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 81.94% complete, ETA 00:04:48
# Fork: 1 of 2
# Warmup Iteration   1: 37.602 ms/op
# Warmup Iteration   2: 30.807 ms/op
Iteration   1: 27.911 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     72.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2005100781.000 #

Iteration   2: 27.211 ms/op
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
                 wallNanos:                2008628526.000 #

Iteration   3: 26.875 ms/op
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
                 wallNanos:                2012034706.000 #


# Run progress: 82.64% complete, ETA 00:04:38
# Fork: 2 of 2
# Warmup Iteration   1: 43.004 ms/op
# Warmup Iteration   2: 28.315 ms/op
Iteration   1: 28.955 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     70.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2021667786.000 #

Iteration   2: 30.190 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     67.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2018425375.000 #

Iteration   3: 28.454 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     71.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                2017127722.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  28.266 ±(99.9%) 3.408 ms/op [Average]
  (min, avg, max) = (26.875, 28.266, 30.190), stdev = 1.215
  CI (99.9%): [24.858, 31.674] (assumes normal distribution)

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
  429.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (67.000, 71.500, 75.000), stdev = 2.881
  CI (99.9%): [429.000, 429.000] (assumes normal distribution)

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
  12082984896.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (2005100781.000, 2013830816.000, 2021667786.000), stdev = 6322989.860
  CI (99.9%): [12082984896.000, 12082984896.000] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 0.070 ms/op
# Warmup Iteration   2: 0.061 ms/op
Iteration   1: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     34106.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1961435013.000 #

Iteration   2: 0.059 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33891.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1962063035.000 #

Iteration   3: 0.060 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33111.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1961606285.000 #


# Run progress: 84.03% complete, ETA 00:04:16
# Fork: 2 of 2
# Warmup Iteration   1: 0.069 ms/op
# Warmup Iteration   2: 0.061 ms/op
Iteration   1: 0.060 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33303.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1960711570.000 #

Iteration   2: 0.063 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     31894.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1960041091.000 #

Iteration   3: 0.060 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     33230.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1961837859.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.060 ±(99.9%) 0.004 ms/op [Average]
  (min, avg, max) = (0.059, 0.060, 0.063), stdev = 0.001
  CI (99.9%): [0.056, 0.064] (assumes normal distribution)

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
  199535.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (31894.000, 33255.833, 34106.000), stdev = 775.200
  CI (99.9%): [199535.000, 199535.000] (assumes normal distribution)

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
  11767694853.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1960041091.000, 1961282475.500, 1962063035.000), stdev = 763257.861
  CI (99.9%): [11767694853.000, 11767694853.000] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 0.269 ms/op
# Warmup Iteration   2: 0.189 ms/op
Iteration   1: 0.179 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11174.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1886943541.000 #

Iteration   2: 0.180 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11105.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1885263783.000 #

Iteration   3: 0.177 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11279.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1885037341.000 #


# Run progress: 85.42% complete, ETA 00:03:54
# Fork: 2 of 2
# Warmup Iteration   1: 0.279 ms/op
# Warmup Iteration   2: 0.188 ms/op
Iteration   1: 0.180 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11084.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1886869503.000 #

Iteration   2: 0.179 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11152.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1885354768.000 #

Iteration   3: 0.180 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     11120.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1886682671.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.179 ±(99.9%) 0.003 ms/op [Average]
  (min, avg, max) = (0.177, 0.179, 0.180), stdev = 0.001
  CI (99.9%): [0.176, 0.182] (assumes normal distribution)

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
  66914.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (11084.000, 11152.333, 11279.000), stdev = 69.956
  CI (99.9%): [66914.000, 66914.000] (assumes normal distribution)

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
  11316151607.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1885037341.000, 1886025267.833, 1886943541.000), stdev = 893707.576
  CI (99.9%): [11316151607.000, 11316151607.000] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 0.646 ms/op
# Warmup Iteration   2: 0.341 ms/op
Iteration   1: 0.311 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6442.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1885195392.000 #

Iteration   2: 0.303 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6611.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1886941364.000 #

Iteration   3: 0.304 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6584.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1886710593.000 #


# Run progress: 86.81% complete, ETA 00:03:32
# Fork: 2 of 2
# Warmup Iteration   1: 0.579 ms/op
# Warmup Iteration   2: 0.348 ms/op
Iteration   1: 0.321 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6230.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1884384910.000 #

Iteration   2: 0.317 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6315.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1884392038.000 #

Iteration   3: 0.304 ms/op
                 compressorCalls:          ≈ 0 #
                 compressorNanos:          ≈ 0 #
                 coolerCalls:              ≈ 0 #
                 coolerNanos:              ≈ 0 #
                 heaterCalls:              ≈ 0 #
                 heaterNanos:              ≈ 0 #
                 runs:                     6589.000 #
                 separatorCalls:           ≈ 0 #
                 separatorNanos:           ≈ 0 #
                 streamCalls:              ≈ 0 #
                 streamNanos:              ≈ 0 #
                 threePhaseSeparatorCalls: ≈ 0 #
                 threePhaseSeparatorNanos: ≈ 0 #
                 unitCalls:                ≈ 0 #
                 unitNanos:                ≈ 0 #
                 wallNanos:                1885927763.000 #



Result "com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark.profiledFramework":
  0.310 ±(99.9%) 0.022 ms/op [Average]
  (min, avg, max) = (0.303, 0.310, 0.321), stdev = 0.008
  CI (99.9%): [0.288, 0.332] (assumes normal distribution)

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
  38771.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (6230.000, 6461.833, 6611.000), stdev = 160.653
  CI (99.9%): [38771.000, 38771.000] (assumes normal distribution)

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
  11313552060.000 ±(99.9%) 0.001 # [Sum]
  (min, avg, max) = (1884384910.000, 1885592010.000, 1886941364.000), stdev = 1117053.559
  CI (99.9%): [11313552060.000, 11313552060.000] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 8759.983 ms/op
# Warmup Iteration   2: 5804.290 ms/op
Iteration   1: 5352.338 ms/op
Iteration   2: 5520.705 ms/op
Iteration   3: 5415.998 ms/op

# Run progress: 88.19% complete, ETA 00:03:12
# Fork: 2 of 2
# Warmup Iteration   1: 7801.805 ms/op
# Warmup Iteration   2: 5537.959 ms/op
Iteration   1: 5358.538 ms/op
Iteration   2: 5451.599 ms/op
Iteration   3: 5356.161 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.coldStartBuildRunReport":
  5409.223 ±(99.9%) 189.735 ms/op [Average]
  (min, avg, max) = (5352.338, 5409.223, 5520.705), stdev = 67.661
  CI (99.9%): [5219.488, 5598.958] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 88.89% complete, ETA 00:03:04
# Fork: 1 of 2
# Warmup Iteration   1: 934.067 ms/op
# Warmup Iteration   2: 669.677 ms/op
Iteration   1: 657.315 ms/op
Iteration   2: 696.884 ms/op
Iteration   3: 668.500 ms/op

# Run progress: 89.58% complete, ETA 00:02:56
# Fork: 2 of 2
# Warmup Iteration   1: 946.764 ms/op
# Warmup Iteration   2: 716.053 ms/op
Iteration   1: 714.596 ms/op
Iteration   2: 662.687 ms/op
Iteration   3: 666.556 ms/op


Result "com.equinor.neqsim.benchmark.process.LargeProcessModelBenchmark.rerunAfterRateChange":
  677.757 ±(99.9%) 63.688 ms/op [Average]
  (min, avg, max) = (657.315, 677.757, 714.596), stdev = 22.712
  CI (99.9%): [614.069, 741.444] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 90.28% complete, ETA 00:02:47
# Fork: 1 of 2
# Warmup Iteration   1: 3461.747 ms/op
# Warmup Iteration   2: 1587.963 ms/op
Iteration   1: 1523.231 ms/op
Iteration   2: 1397.347 ms/op
Iteration   3: 1334.728 ms/op

# Run progress: 90.97% complete, ETA 00:02:36
# Fork: 2 of 2
# Warmup Iteration   1: 3180.825 ms/op
# Warmup Iteration   2: 1516.398 ms/op
Iteration   1: 1419.247 ms/op
Iteration   2: 1441.078 ms/op
Iteration   3: 1391.051 ms/op


Result "com.equinor.neqsim.benchmark.process.TEGprocess.testTEGprocess":
  1417.780 ±(99.9%) 175.992 ms/op [Average]
  (min, avg, max) = (1334.728, 1417.780, 1523.231), stdev = 62.760
  CI (99.9%): [1241.788, 1593.772] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 91.67% complete, ETA 00:02:24
# Fork: 1 of 2
# Warmup Iteration   1: Dec 14, 2026 6:57:05 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 14, 2026 6:57:05 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
3.979 ms/op
# Warmup Iteration   2: 2.800 ms/op
Iteration   1: 2.735 ms/op
Iteration   2: 2.944 ms/op
Iteration   3: 2.695 ms/op

# Run progress: 92.36% complete, ETA 00:02:12
# Fork: 2 of 2
# Warmup Iteration   1: Dec 14, 2026 6:57:16 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 14, 2026 6:57:16 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
4.135 ms/op
# Warmup Iteration   2: 2.763 ms/op
Iteration   1: 2.737 ms/op
Iteration   2: 2.699 ms/op
Iteration   3: 2.702 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  2.752 ±(99.9%) 0.269 ms/op [Average]
  (min, avg, max) = (2.695, 2.752, 2.944), stdev = 0.096
  CI (99.9%): [2.483, 3.021] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 93.06% complete, ETA 00:02:00
# Fork: 1 of 2
# Warmup Iteration   1: 14.579 ms/op
# Warmup Iteration   2: 13.256 ms/op
Iteration   1: 13.616 ms/op
Iteration   2: 12.496 ms/op
Iteration   3: 13.275 ms/op

# Run progress: 93.75% complete, ETA 00:01:48
# Fork: 2 of 2
# Warmup Iteration   1: 13.910 ms/op
# Warmup Iteration   2: 13.640 ms/op
Iteration   1: 12.693 ms/op
Iteration   2: 13.142 ms/op
Iteration   3: 12.576 ms/op


Result "com.equinor.neqsim.benchmark.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension":
  12.966 ±(99.9%) 1.252 ms/op [Average]
  (min, avg, max) = (12.496, 12.966, 13.616), stdev = 0.446
  CI (99.9%): [11.715, 14.218] (assumes normal distribution)


# JMH version: 1.37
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

# Run progress: 94.44% complete, ETA 00:01:36
# Fork: 1 of 2
# Warmup Iteration   1: ≈ 10⁻⁴ ms/op
# Warmup Iteration   2: ≈ 10⁻³ ms/op
Iteration   1: ≈ 10⁻³ ms/op
Iteration   2: ≈ 10⁻³ ms/op
Iteration   3: ≈ 10⁻³ ms/op

# Run progress: 95.14% complete, ETA 00:01:23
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

# Run progress: 95.83% complete, ETA 00:01:11
# Fork: 1 of 2
# Warmup Iteration   1: 48.045 ms/op
# Warmup Iteration   2: 43.817 ms/op
Iteration   1: 39.128 ms/op
Iteration   2: 38.488 ms/op
Iteration   3: 39.539 ms/op

# Run progress: 96.53% complete, ETA 00:00:59
# Fork: 2 of 2
# Warmup Iteration   1: 46.036 ms/op
# Warmup Iteration   2: 40.115 ms/op
Iteration   1: 41.047 ms/op
Iteration   2: 38.286 ms/op
Iteration   3: 39.049 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate":
  39.256 ±(99.9%) 2.769 ms/op [Average]
  (min, avg, max) = (38.286, 39.256, 41.047), stdev = 0.987
  CI (99.9%): [36.487, 42.025] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 8.638 ms/op
# Warmup Iteration   2: 6.807 ms/op
Iteration   1: 6.476 ms/op
Iteration   2: 6.607 ms/op
Iteration   3: 6.577 ms/op

# Run progress: 97.92% complete, ETA 00:00:35
# Fork: 2 of 2
# Warmup Iteration   1: 8.816 ms/op
# Warmup Iteration   2: 6.717 ms/op
Iteration   1: 6.520 ms/op
Iteration   2: 6.622 ms/op
Iteration   3: 6.377 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid":
  6.530 ±(99.9%) 0.260 ms/op [Average]
  (min, avg, max) = (6.377, 6.530, 6.622), stdev = 0.093
  CI (99.9%): [6.270, 6.790] (assumes normal distribution)


# JMH version: 1.37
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
# Warmup Iteration   1: 84.628 ms/op
# Warmup Iteration   2: 72.035 ms/op
Iteration   1: 71.651 ms/op
Iteration   2: 72.005 ms/op
Iteration   3: 71.667 ms/op

# Run progress: 99.31% complete, ETA 00:00:11
# Fork: 2 of 2
# Warmup Iteration   1: 79.188 ms/op
# Warmup Iteration   2: 72.494 ms/op
Iteration   1: 74.130 ms/op
Iteration   2: 82.287 ms/op
Iteration   3: 82.434 ms/op


Result "com.equinor.neqsim.benchmark.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid":
  75.696 ±(99.9%) 14.706 ms/op [Average]
  (min, avg, max) = (71.651, 75.696, 82.434), stdev = 5.244
  CI (99.9%): [60.990, 90.401] (assumes normal distribution)


# Run complete. Total time: 00:28:42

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
c.e.n.b.flash.FlashBenchmark.phAndPsFlashWellFluid                                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           12.630 ±   0.505  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashLeanGas                                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.778 ±   0.015  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidPr                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            5.207 ±   0.672  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidSrk                                                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            5.532 ±   0.641  ms/op
c.e.n.b.flash.FlashBenchmark.tpFlashWellFluidWithProperties                                          N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            9.070 ±   0.687  ms/op
c.e.n.b.flash.TPflash.testFlash                                                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          304.898 ±  31.122  ms/op
c.e.n.b.flash.TPflash_UMR.testFlash_UMR                                                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          613.651 ±  37.520  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.singlePhaseGasPipelineSteadyState                     N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          353.116 ±  26.121  ms/op
c.e.n.b.fluidmechanics.PipeFlowSolverBenchmark.twoPhaseNonEquilibriumPipeSteadyState                 N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          738.162 ±  43.952  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A       20          N/A                  N/A           N/A  avgt    6            0.089 ±   0.007  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.dataReconciliation                                     N/A                     N/A      100          N/A                  N/A           N/A  avgt    6            6.775 ±   0.483  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtAntoine                              N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            0.576 ±   0.020  ms/op
c.e.n.b.numerics.LinearAlgebraKernelBenchmark.levenbergMarquardtDoubleExponential                    N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            1.429 ±   0.149  ms/op
c.e.n.b.process.Compressor_Benchmark.compressorprocess                                               N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           16.523 ±  12.247  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          182.977 ±  26.291  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          308.311 ±  35.710  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          304.958 ±  26.666  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          253.558 ±  25.907  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          434.630 ± 150.883  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          305.711 ±  42.901  ms/op
c.e.n.b.process.DistillationSolverBenchmark.deethanizer                                              N/A                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          241.728 ±  24.157  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          592.997 ±  52.023  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          721.078 ±  64.669  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          709.114 ±  31.906  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          645.701 ±  47.660  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          861.317 ± 240.812  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          719.039 ±  46.711  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                          deethanizer_10                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          663.511 ±  48.890  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           67.461 ±   9.036  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          224.857 ±  15.280  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          231.808 ±  21.272  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          110.014 ±   8.144  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           20.796 ±  12.552  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6           36.166 ±   8.993  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                            depropanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           19.979 ±  11.934  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6          200.308 ±  16.795  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          335.922 ±  39.681  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          321.708 ±  27.357  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          306.098 ±  28.004  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6           26.135 ±  15.545  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          124.253 ±  23.154  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                             debutanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6           25.651 ±   9.118  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A  DIRECT_SUBSTITUTION           N/A  avgt    6           65.855 ±  10.352  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A           INSIDE_OUT           N/A  avgt    6          137.885 ±   6.238  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    MATRIX_INSIDE_OUT           N/A  avgt    6          138.166 ±   6.333  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A               NEWTON           N/A  avgt    6          116.829 ±  11.081  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A    NAPHTALI_SANDHOLM           N/A  avgt    6          194.982 ±  69.691  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A        MESH_RESIDUAL           N/A  avgt    6          141.963 ±  15.444  ms/op
c.e.n.b.process.DistillationSolverBenchmark.representativeColumn                       lean_demethanizer                     N/A      N/A          N/A                 AUTO           N/A  avgt    6          114.423 ±  15.712  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsParallel                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            6.867 ±   0.810  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.compressorsSerial                                         N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           15.717 ±   0.887  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             1  avgt    6            3.434 ±   0.164  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             4  avgt    6           14.162 ±   1.933  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A        false                  N/A             8  avgt    6           28.345 ±   3.436  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.060 ±   0.002  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.182 ±   0.016  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.framework                                                 N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.308 ±   0.015  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             1  avgt    6            3.492 ±   0.381  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             1  avgt    6         3445.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             1  avgt    6  11966351279.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             4  avgt    6           13.785 ±   0.836  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             4  avgt    6          874.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             4  avgt    6  12010610637.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A        false                  N/A             8  avgt    6           28.266 ±   3.408  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A        false                  N/A             8  avgt    6          429.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A        false                  N/A             8  avgt    6  12082984896.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             1  avgt    6            0.060 ±   0.004  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             1  avgt    6       199535.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             1  avgt    6  11767694853.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             4  avgt    6            0.179 ±   0.003  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             4  avgt    6        66914.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             4  avgt    6  11316151607.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework                                         N/A                     N/A      N/A         true                  N/A             8  avgt    6            0.310 ±   0.022  ms/op
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorCalls                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:compressorNanos                         N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:coolerNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:heaterNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:runs                                    N/A                     N/A      N/A         true                  N/A             8  avgt    6        38771.000                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorCalls                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:separatorNanos                          N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamCalls                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:streamNanos                             N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorCalls                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:threePhaseSeparatorNanos                N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitCalls                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:unitNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6              ≈ 0                #
c.e.n.b.process.IndependentTrainsBenchmark.profiledFramework:wallNanos                               N/A                     N/A      N/A         true                  N/A             8  avgt    6  11313552060.000                #
c.e.n.b.process.LargeProcessModelBenchmark.coldStartBuildRunReport                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         5409.223 ± 189.735  ms/op
c.e.n.b.process.LargeProcessModelBenchmark.rerunAfterRateChange                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6          677.757 ±  63.688  ms/op
c.e.n.b.process.TEGprocess.testTEGprocess                                                            N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6         1417.780 ± 175.992  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A    Full Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6            2.752 ±   0.269  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A  Simple Gradient Theory      N/A          N/A                  N/A           N/A  avgt    6           12.966 ±   1.252  ms/op
c.e.n.b.thermo.InterfacialTensionBenchmark.gasOilSurfaceTension                                      N/A                Parachor      N/A          N/A                  N/A           N/A  avgt    6           ≈ 10⁻⁴            ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeGasCondensate                                   N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           39.256 ±   2.769  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.ptPhaseEnvelopeWellFluid                                       N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6            6.530 ±   0.260  ms/op
c.e.n.b.thermo.PhaseEnvelopeBenchmark.saturationPointsWellFluid                                      N/A                     N/A      N/A          N/A                  N/A           N/A  avgt    6           75.696 ±  14.706  ms/op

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
# Warmup Iteration   1: 80150.576 ms/op
Iteration   1: 77764.609 ms/op
Iteration   2: 78246.236 ms/op
Iteration   3: 78453.301 ms/op


Result "com.equinor.neqsim.benchmark.longrun.DynamicProcessBenchmark.separationControlTransient":
  78154.715 ±(99.9%) 6446.416 ms/op [Average]
  (min, avg, max) = (77764.609, 78154.715, 78453.301), stdev = 353.350
  CI (99.9%): [71708.299, 84601.131] (assumes normal distribution)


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

# Run progress: 14.29% complete, ETA 00:31:29
# Fork: 1 of 1
# Warmup Iteration   1: 130651.546 ms/op
Iteration   1: 124713.950 ms/op
Iteration   2: 123140.999 ms/op
Iteration   3: 123394.458 ms/op


Result "com.equinor.neqsim.benchmark.longrun.MlTrainingDataBenchmark.processSurrogateDataset":
  123749.802 ±(99.9%) 15407.533 ms/op [Average]
  (min, avg, max) = (123140.999, 123749.802, 124713.950), stdev = 844.539
  CI (99.9%): [108342.269, 139157.335] (assumes normal distribution)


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

# Run progress: 28.57% complete, ETA 00:34:02
# Fork: 1 of 1
# Warmup Iteration   1: 14936.913 ms/op
Iteration   1: 11222.522 ms/op
Iteration   2: 10830.828 ms/op
Iteration   3: 10609.657 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  10887.669 ±(99.9%) 5662.146 ms/op [Average]
  (min, avg, max) = (10609.657, 10887.669, 11222.522), stdev = 310.361
  CI (99.9%): [5225.523, 16549.815] (assumes normal distribution)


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

# Run progress: 42.86% complete, ETA 00:19:14
# Fork: 1 of 1
# Warmup Iteration   1: 14359.759 ms/op
Iteration   1: 11669.902 ms/op
Iteration   2: 10962.303 ms/op
Iteration   3: 10782.153 ms/op


Result "com.equinor.neqsim.benchmark.longrun.ProcessSimulationBenchmark.gasProcessingTrainSweep":
  11138.119 ±(99.9%) 8561.119 ms/op [Average]
  (min, avg, max) = (10782.153, 11138.119, 11669.902), stdev = 469.264
  CI (99.9%): [2577.000, 19699.239] (assumes normal distribution)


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

# Run progress: 57.14% complete, ETA 00:11:26
# Fork: 1 of 1
# Warmup Iteration   1: 14990.182 ms/op
Iteration   1: 12256.997 ms/op
Iteration   2: 12366.963 ms/op
Iteration   3: 12611.216 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.olgaThreePhaseTable":
  12411.725 ±(99.9%) 3307.626 ms/op [Average]
  (min, avg, max) = (12256.997, 12411.725, 12611.216), stdev = 181.302
  CI (99.9%): [9104.100, 15719.351] (assumes normal distribution)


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

# Run progress: 71.43% complete, ETA 00:06:26
# Fork: 1 of 1
# Warmup Iteration   1: 20892.883 ms/op
Iteration   1: 16996.154 ms/op
Iteration   2: 17156.653 ms/op
Iteration   3: 16861.693 ms/op


Result "com.equinor.neqsim.benchmark.longrun.PropertyTableBenchmark.tpPropertyGrid":
  17004.834 ±(99.9%) 2694.078 ms/op [Average]
  (min, avg, max) = (16861.693, 17004.834, 17156.653), stdev = 147.671
  CI (99.9%): [14310.756, 19698.911] (assumes normal distribution)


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

# Run progress: 85.71% complete, ETA 00:02:53
# Fork: 1 of 1
# Warmup Iteration   1: 27614.268 ms/op
Iteration   1: 26180.999 ms/op
Iteration   2: 25552.702 ms/op
Iteration   3: 25833.670 ms/op


Result "com.equinor.neqsim.benchmark.longrun.TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp":
  25855.790 ±(99.9%) 5741.886 ms/op [Average]
  (min, avg, max) = (25552.702, 25855.790, 26180.999), stdev = 314.732
  CI (99.9%): [20113.905, 31597.676] (assumes normal distribution)


# Run complete. Total time: 00:19:04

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
DynamicProcessBenchmark.separationControlTransient        N/A  avgt    3   78154.715 ±  6446.416  ms/op
MlTrainingDataBenchmark.processSurrogateDataset           N/A  avgt    3  123749.802 ± 15407.533  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep        SRK  avgt    3   10887.669 ±  5662.146  ms/op
ProcessSimulationBenchmark.gasProcessingTrainSweep         PR  avgt    3   11138.119 ±  8561.119  ms/op
PropertyTableBenchmark.olgaThreePhaseTable                N/A  avgt    3   12411.725 ±  3307.626  ms/op
PropertyTableBenchmark.tpPropertyGrid                     N/A  avgt    3   17004.834 ±  2694.078  ms/op
TwoFluidTransientBenchmark.gasCondensateFlowlineRampUp    N/A  avgt    3   25855.790 ±  5741.886  ms/op

Benchmark result is saved to /home/runner/work/_temp/current-long-running-benchmarks.json

```


## baseline-tests-exit-code.txt

```text
1

```


## baseline-test-failures.txt

```text
com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[23] [error] debutanizer/INSIDE_OUT: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: INSIDE_OUT Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason: Inside-out re
com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[24] [error] debutanizer/MATRIX_INSIDE_OUT: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: MATRIX_INSIDE_OUT Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason:
com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[25] [error] debutanizer/NEWTON: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: NEWTON Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason: Newton required guard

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
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.819 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 3180 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=1.9984014e-14, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.185 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 291633 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 291.6 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[ERROR] Tests run: 36, Failures: 0, Errors: 3, Skipped: 0, Time elapsed: 467.4 s <<< FAILURE! -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[ERROR] com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[23] -- Time elapsed: 80.53 s <<< ERROR!
java.lang.IllegalStateException: 
debutanizer/INSIDE_OUT: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: INSIDE_OUT
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Inside-out required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 80.521413324 s
  Inside-out model:
    outer flash sweeps: 6
    inner loop iterations: 5
    k-value residual: 0.1669385834805039
    surrogate residual: 0.0
    surrogate resets: 0
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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

[ERROR] com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[24] -- Time elapsed: 80.76 s <<< ERROR!
java.lang.IllegalStateException: 
debutanizer/MATRIX_INSIDE_OUT: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: MATRIX_INSIDE_OUT
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Matrix inside-out required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 80.756535036 s
  Inside-out model:
    outer flash sweeps: 6
    inner loop iterations: 5
    k-value residual: 0.1669385834805039
    surrogate residual: 0.0
    surrogate resets: 0
  Matrix inside-out:
    warm start used: false
    warm start bypassed: true
    matrix iterations: 0
    matrix temperature residual: NaN K
    matrix time: 0.0 s
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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

[ERROR] com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[25] -- Time elapsed: 79.63 s <<< ERROR!
java.lang.IllegalStateException: 
debutanizer/NEWTON: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: NEWTON
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Newton required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 79.620560618 s
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.026 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (206 ms)
tpPropertyGrid[small]                                          103.077  (165 ms)
separationControlTransient[small]                              158.784  (1008 ms)
processSimulationSweep[SRK, small]                             380.828  (1436 ms)
processSimulationSweep[PR, small]                              382.559  (906 ms)
processSurrogateDataset[small]                                 1419.23  (2329 ms)
twoFluidTransient[small]                                       688.187  (764 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 8.108 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (2 ms)
tpFlashWellFluidSrk                                            83.6406  (17 ms)
tpFlashWellFluidPr                                             83.6541  (18 ms)
tpFlashWellFluidWithProperties                                 5445.37  (29 ms)
phAndPsFlashWellFluid                                          2459.22  (34 ms)
Dec 14, 2026 5:00:04 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 14, 2026 5:00:04 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (163 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (69 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (243 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (45 ms)
saturationPointsWellFluid                                      1727.19  (434 ms)
singlePhaseGasPipelineSteadyState                              121.629  (582 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (1242 ms)
levenbergMarquardtAntoine                                      1837.31  (8 ms)
levenbergMarquardtDoubleExponential                            5.57177  (4 ms)
dataReconciliation[20]                                         7.89841  (2 ms)
dataReconciliation[100]                                        37.0132  (24 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.854 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 1.135 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Errors: 
[ERROR]   DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass:33 » IllegalState debutanizer/INSIDE_OUT: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: INSIDE_OUT
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Inside-out required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 80.521413324 s
  Inside-out model:
    outer flash sweeps: 6
    inner loop iterations: 5
    k-value residual: 0.1669385834805039
    surrogate residual: 0.0
    surrogate resets: 0
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
    - Inspect the residual above the tolerance: temperature usually points to tray/specification oscillation, while mass residual points to stream wiring or divergent internal L/V traffic.

[ERROR]   DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass:33 » IllegalState debutanizer/MATRIX_INSIDE_OUT: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: MATRIX_INSIDE_OUT
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Matrix inside-out required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 80.756535036 s
  Inside-out model:
    outer flash sweeps: 6
    inner loop iterations: 5
    k-value residual: 0.1669385834805039
    surrogate residual: 0.0
    surrogate resets: 0
  Matrix inside-out:
    warm start used: false
    warm start bypassed: true
    matrix iterations: 0
    matrix temperature residual: NaN K
    matrix time: 0.0 s
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
    - Inspect the residual above the tolerance: temperature usually points to tray/specification oscillation, while mass residual points to stream wiring or divergent internal L/V traffic.

[ERROR]   DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass:33 » IllegalState debutanizer/NEWTON: DistillationColumn Diagnostics:
  Name: debutanizer
  Solved: false
  Solver: NEWTON
  Last solver used: DAMPED_SUBSTITUTION
  Solve status: FAILED
  Solve status reason: Newton required guarded feed-flash product fallback
  Trays: 8 total, 6 equilibrium stages
  Terminal controls:
    condenser mode: PARTIAL, ratio control: true
    reboiler mode: EQUILIBRIUM
  Iterations: 176
  Solve time: 79.620560618 s
  Newton line search:
    retained step length: 1.0
    retained residual norm: 4.1610079972269025
    evaluated trials: 1
  Accelerated full-tray sweep work:
    full tray sweeps: 2041
    internal stream transfers: 28574
  Residuals:
    top specification: ColumnSpecification[type=REFLUX_RATIO, location=TOP, target=1.8], residual 0.3619849263549815 
    temperature: 0.8176695628856834 K (tolerance 0.1)
    applied temperature step: 0.49060173773141 K
    internal flow change per sweep: 6.001624723345455 of total feed (tolerance 0.0125, growth 0.31481412810986, growth ratio 1.167228407085535, accumulating=true)
    mass: 2.0895194713387601E-16 (tolerance 0.2)
    energy: 20.935544586614505 (tolerance 0.2, enforced=false)
    mesh infinity norm: 0.9127991056655691 (tolerance 1.0, enforced=false)
      material: 0.3566079813352665, equilibrium: 4.3512971004228426E-12, summation: 2.220446049250313E-16, energy: 0.9127991056655691, product draw: 0.0, specification: 0.3619849263549815
      per-tray material imbalance: 0.20936314519854454 (tolerance 0.02)
  Feed trays:
    tray 3 with 1 feed(s), 4 stages above, 3 stages below
  Recommendations:
    - For full hydrocarbon fractionators, benchmark NAPHTALI_SANDHOLM, MESH_RESIDUAL, or NEWTON after checking feed-tray placement. They can be faster than direct substitution for well-conditioned columns.
    - Internal reflux and boil-up were still growing when the solver stopped (6.00 of the total feed per sweep, tolerance 0.0125). Component inventory is accumulating between the reboiler and the condenser, which usually means the specifications admit no steady state: with fixed reboiler and condenser temperatures, more of a component enters than the bottoms and overhead can carry at those temperatures (for example a condenser temperature below the dew point of the net overhead). Raise the condenser temperature, add stripping gas, or specify duty or reflux instead of both end temperatures.
    - Per-tray component material imbalance is 0.20936314519854454, above the tolerance of 0.02. At least one tray does not close its own component balance, so the tray profile is not a solution even if the overall feed/product balance looks closed. Do not trust tray temperatures, duties or internal traffic from this run.
    - Inspect the residual above the tolerance: temperature usually points to tray/specification oscillation, while mass residual points to stream wiring or divergent internal L/V traffic.

[INFO] 
[ERROR] Tests run: 54, Failures: 0, Errors: 3, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  12:59 min
[INFO] Finished at: 2026-12-14T17:00:08Z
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
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.518 s -- in com.equinor.neqsim.benchmark.LegacyFlashTest
[INFO] Running com.equinor.neqsim.benchmark.TEGprocessTest
TEG full process: 2646 ms, solved=true, gas=318849.59 kg/hr, water in/out=0.00027104531/1.5447778e-05
TEG recycle stripping gas recirc: solved=true, flow error=0.00018746111, composition error=0.0030123554
TEG recycle lean TEG resycle: solved=true, flow error=0.0000000, composition error=4.7067410e-05
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.652 s -- in com.equinor.neqsim.benchmark.TEGprocessTest
[INFO] Running com.equinor.neqsim.benchmark.OilGasPlatformModelTest
platform model cold run: 43196 ms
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
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 43.20 s -- in com.equinor.neqsim.benchmark.OilGasPlatformModelTest
[INFO] Running com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 13.72 s -- in com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest
[INFO] Running com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.031 s -- in com.equinor.neqsim.benchmark.numerics.DataReconciliationTest
[INFO] Running com.equinor.neqsim.benchmark.LongRunSmokeTest
olgaThreePhaseTable[small]                                     16322.0  (299 ms)
tpPropertyGrid[small]                                          103.077  (247 ms)
separationControlTransient[small]                              158.826  (2592 ms)
processSimulationSweep[SRK, small]                             380.828  (1463 ms)
processSimulationSweep[PR, small]                              382.559  (1447 ms)
processSurrogateDataset[small]                                 1419.23  (1995 ms)
twoFluidTransient[small]                                       685.784  (234 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 9.999 s -- in com.equinor.neqsim.benchmark.LongRunSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.BenchmarkSmokeTest
tpFlashLeanGas                                                 60.0000  (1 ms)
tpFlashWellFluidSrk                                            83.6406  (11 ms)
tpFlashWellFluidPr                                             83.6541  (10 ms)
tpFlashWellFluidWithProperties                                 5445.37  (14 ms)
phAndPsFlashWellFluid                                          2459.22  (19 ms)
Dec 14, 2026 6:30:32 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeSystemLAPACK
Dec 14, 2026 6:30:32 PM com.github.fommil.netlib.LAPACK <clinit>
WARNING: Failed to load implementation from: com.github.fommil.netlib.NativeRefLAPACK
gasOilSurfaceTension[Full Gradient Theory]                  0.00976303  (127 ms)
gasOilSurfaceTension[Simple Gradient Theory]                0.00976303  (57 ms)
gasOilSurfaceTension[Parachor]                              0.00976303  (0 ms)
ptPhaseEnvelopeGasCondensate                                   658.251  (132 ms)
ptPhaseEnvelopeWellFluid                                       638.700  (23 ms)
saturationPointsWellFluid                                      1727.19  (357 ms)
singlePhaseGasPipelineSteadyState                              121.599  (508 ms)
twoPhaseNonEquilibriumPipeSteadyState                          4.98718  (915 ms)
levenbergMarquardtAntoine                                      1837.31  (5 ms)
levenbergMarquardtDoubleExponential                            5.57177  (3 ms)
dataReconciliation[20]                                         7.89841  (0 ms)
dataReconciliation[100]                                        37.0132  (7 ms)
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.539 s -- in com.equinor.neqsim.benchmark.BenchmarkSmokeTest
[INFO] Running com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.682 s -- in com.equinor.neqsim.benchmark.IndependentTrainsBenchmarkTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 54, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:17 min
[INFO] Finished at: 2026-12-14T18:30:35Z
[INFO] ------------------------------------------------------------------------

```


## benchmark-timing-summary.md

```text
## Correctness Checks

JUnit checks of benchmark results (convergence, mass balances, expected values). They run
separately from the timings, so a failure is reported without discarding the comparison.

| Variant | Status | Failed tests |
| --- | --- | --- |
| baseline | failed (exit 1) | com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[23] [error] debutanizer/INSIDE_OUT: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: INSIDE_OUT Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason: Inside-out re<br>com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[24] [error] debutanizer/MATRIX_INSIDE_OUT: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: MATRIX_INSIDE_OUT Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason:<br>com.equinor.neqsim.benchmark.process.DistillationSolverBenchmarkTest.migratedWorkloadConvergesAndClosesMass(String, String)[25] [error] debutanizer/NEWTON: DistillationColumn Diagnostics: Name: debutanizer Solved: false Solver: NEWTON Last solver used: DAMPED_SUBSTITUTION Solve status: FAILED Solve status reason: Newton required guard |
| current | passed (exit 0) | none |

## Benchmark Timing Comparison

NeqSim **3.29.0 -> 3.30.0**, using identical benchmark sources.
Benchmark suite revision: `B20-89e933a40a69`

**Overall: 48.61% faster** (geometric mean of 76 cases). 33 significantly faster, 2 significantly slower (non-overlapping 99.9% confidence intervals). Indicative only: the comparison is incomplete.

76 benchmark/parameter cases: 45 lower, 31 higher, 0 unchanged mean timings.

### By area

Positive gain means faster (geometric-mean time reduction).

| Area | Cases | Gain | Significantly faster / slower |
| --- | ---: | ---: | ---: |
| flash | 7 | -10.19% | 0 / 1 |
| fluidmechanics | 2 | -0.56% | 0 / 0 |
| longrun | 7 | -5.14% | 1 / 1 |
| numerics | 4 | -0.55% | 0 / 0 |
| process | 50 | +64.44% | 32 / 0 |
| thermo | 6 | -0.67% | 0 / 0 |

### Cases

Largest changes (up to 10). Lower ms/op is better; positive change means slower.

| Benchmark | Baseline ms/op | Current ms/op | Change | Confidence |
| --- | ---: | ---: | ---: | --- |
| longrun.DynamicProcessBenchmark.separationControlTransient | 33839.8 | 78154.7 | +130.96% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=AUTO) | 101460 | 25.651 | -99.97% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=MESH_RESIDUAL) | 48270.1 | 124.253 | -99.74% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=AUTO) | 1490 | 19.9794 | -98.66% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=DIRECT_SUBSTITUTION) | 5226.25 | 200.308 | -96.17% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=debutanizer, solver=NAPHTALI_SANDHOLM) | 638.088 | 26.1355 | -95.90% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=DIRECT_SUBSTITUTION) | 1261.24 | 67.4608 | -94.65% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NEWTON) | 1909.08 | 110.014 | -94.24% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=NAPHTALI_SANDHOLM) | 236.415 | 20.7964 | -91.20% | Separate CIs |
| process.DistillationSolverBenchmark.representativeColumn (caseName=depropanizer, solver=INSIDE_OUT) | 1548.43 | 224.857 | -85.48% | Separate CIs |

Hosted-runner timings are indicative, not a regression gate. Overlapping confidence intervals do not establish a timing difference. Full JMH results are in the run logs.
Two forks, two 2-second warmups and three 2-second measurements per case, one thread. Long-running `longrun` cases (30 s to 5 min per operation): one fork, one warmup operation and three measured operations, so their confidence intervals are wide.

**Incomplete comparison: some benchmarks did not produce results.**
3 benchmark/parameter cases could not be matched across versions.
**Incomplete comparison: JMH reported individual benchmark failures. See the run logs.**
Benchmark comparison failed or is incomplete. See the build and JMH logs for details.

```
