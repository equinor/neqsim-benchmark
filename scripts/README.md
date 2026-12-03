# Paired large-process steady-state benchmark

`benchmark_large_process.py` runs the standalone
`com.equinor.neqsim.benchmark.process.LargeProcessSteadyStateBenchmark` against
two NeqSim builds. It is separate from the JMH platform benchmark: its six
synthetic SRK/CPA workloads cover serial, wide, splitter, recycle and connected
multi-area processes.

Build the benchmark with `mvn -DskipTests package`. For each revision, supply a
classpath containing the **same** benchmark `target/classes` first, followed by
that revision's NeqSim artifact and its matching runtime dependencies. Do not
use a shaded benchmark JAR ahead of the selected NeqSim artifact: it contains
another copy of NeqSim. Compile against an API compatible with both revisions.
For example:

```sh
/usr/bin/python3 scripts/benchmark_large_process.py \
  --baseline-classpath "<benchmark-classes>:<baseline-and-dependencies>" \
  --candidate-classpath "<benchmark-classes>:<candidate-and-dependencies>" \
  --output results/serial --workload serial --size 20 --mode changed \
  --strategy sequential --pairs 5 --warmups 40 --repeats 60
```

Classpath separators follow the host platform. Each pair starts separate JVMs,
alternating execution order, with equal heap and processor settings. Cold mode
times the first solve of a newly built fixture, excluding construction; unchanged
reuses a solved fixture; changed alternates feed rate and temperature. Parallel
and dataflow strategies are not supported for recycle or multi-area workloads.

Each fork writes JSON and a log; `summary.json` retains the established paired
statistics and comparison schema. Convergence, physical state and component,
mass and energy balances are checked per measured sample. The driver compares
complete product states, including phases and compositions, as well as iteration
counts and other engineering fields. A failed gate exits nonzero; timing itself
has no pass threshold. Unit profiles can overlap, and allocation measurements
cover only the calling thread, not parallel workers.

CI-safe runner tests: `/usr/bin/python3 -m unittest discover -s scripts -p 'test_benchmark_large_process.py' -v`.
