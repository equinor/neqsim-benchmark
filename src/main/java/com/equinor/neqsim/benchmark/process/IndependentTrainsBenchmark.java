package com.equinor.neqsim.benchmark.process;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import neqsim.process.equipment.ProcessEquipmentInterface;
import neqsim.process.equipment.compressor.Compressor;
import neqsim.process.equipment.heatexchanger.Cooler;
import neqsim.process.equipment.heatexchanger.Heater;
import neqsim.process.equipment.separator.Separator;
import neqsim.process.equipment.separator.ThreePhaseSeparator;
import neqsim.process.equipment.stream.Stream;
import neqsim.process.processmodel.ProcessSystem;
import neqsim.thermo.system.SystemInterface;
import neqsim.thermo.system.SystemSrkEos;
import neqsim.util.NeqSimThreadPool;
import org.openjdk.jmh.annotations.AuxCounters;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/** Independent heavy-fluid trains and their compressor and framework execution costs. */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Fork(1)
@Warmup(iterations = 1, time = 10)
@Measurement(iterations = 3, time = 10)
public class IndependentTrainsBenchmark {
  /** Cached process, as in the original repeated-run harnesses. */
  @State(Scope.Thread)
  public static class Trains {
    @Param({"1", "4", "8"})
    public int trainCount;

    @Param({"false", "true"})
    public boolean optimized;

    public ProcessSystem process;

    @Setup(Level.Trial)
    public void setup() {
      process = buildTrains(optimized, trainCount);
      process.run();
    }
  }

  /** Eight independent compressors, initialized by running the complete train first. */
  @State(Scope.Thread)
  public static class Compressors {
    public List<Compressor> compressors;

    @Setup(Level.Trial)
    public void setup() {
      ProcessSystem process = buildTrains(true, 8);
      process.run();
      compressors = compressors(process);
      for (Compressor compressor : compressors) {
        compressor.run();
      }
    }
  }

  /** Process profile event totals for each measurement iteration. */
  @AuxCounters(AuxCounters.Type.EVENTS)
  @State(Scope.Thread)
  public static class Profile {
    public long runs;
    public long wallNanos;
    public long unitNanos;
    public long unitCalls;
    public long streamNanos;
    public long streamCalls;
    public long threePhaseSeparatorNanos;
    public long threePhaseSeparatorCalls;
    public long compressorNanos;
    public long compressorCalls;
    public long coolerNanos;
    public long coolerCalls;
    public long separatorNanos;
    public long separatorCalls;
    public long heaterNanos;
    public long heaterCalls;
    private Map<String, String> classes;

    @Setup(Level.Trial)
    public void setup(Trains trains) {
      classes = new HashMap<>();
      for (ProcessEquipmentInterface unit : trains.process.getUnitOperations()) {
        classes.put(unit.getName(), unit.getClass().getSimpleName());
      }
      trains.process.setProfilingEnabled(true);
      trains.process.run();
    }

    /** Accumulates the last run's wall time, per-unit timing and class breakdown. */
    public void record(ProcessSystem process) {
      runs++;
      wallNanos += Math.round(process.getLastRunElapsedMs() * 1_000_000.0);
      for (Map.Entry<String, double[]> entry : process.getExecutionProfile().entrySet()) {
        long nanos = Math.round(entry.getValue()[0] * 1_000_000.0);
        long calls = (long) entry.getValue()[1];
        unitNanos += nanos;
        unitCalls += calls;
        String type = classes.get(entry.getKey());
        if ("Stream".equals(type)) {
          streamNanos += nanos;
          streamCalls += calls;
        } else if ("ThreePhaseSeparator".equals(type)) {
          threePhaseSeparatorNanos += nanos;
          threePhaseSeparatorCalls += calls;
        } else if ("Compressor".equals(type)) {
          compressorNanos += nanos;
          compressorCalls += calls;
        } else if ("Cooler".equals(type)) {
          coolerNanos += nanos;
          coolerCalls += calls;
        } else if ("Separator".equals(type)) {
          separatorNanos += nanos;
          separatorCalls += calls;
        } else if ("Heater".equals(type)) {
          heaterNanos += nanos;
          heaterCalls += calls;
        } else {
          throw new IllegalStateException("Unexpected profiled equipment: " + entry.getKey());
        }
      }
    }
  }

  /** Construct the same independent six-unit trains used by the source harnesses. */
  public static ProcessSystem buildTrains(boolean optimized, int trainCount) {
    ProcessSystem process = new ProcessSystem(trainCount + "-trains");
    process.setUseOptimizedExecution(optimized);
    for (int i = 0; i < trainCount; i++) {
      SystemInterface fluid = new SystemSrkEos(298.0, 80.0);
      fluid.addComponent("nitrogen", 0.01);
      fluid.addComponent("CO2", 0.02);
      fluid.addComponent("methane", 0.65);
      fluid.addComponent("ethane", 0.10);
      fluid.addComponent("propane", 0.06);
      fluid.addComponent("i-butane", 0.02);
      fluid.addComponent("n-butane", 0.03);
      fluid.addComponent("i-pentane", 0.015);
      fluid.addComponent("n-pentane", 0.015);
      fluid.addComponent("n-hexane", 0.01);
      fluid.addComponent("n-heptane", 0.01);
      fluid.addComponent("n-octane", 0.01);
      fluid.addComponent("water", 0.02);
      fluid.setMixingRule("classic");
      fluid.setMultiPhaseCheck(true);
      Stream feed = new Stream("feed" + i, fluid);
      feed.setFlowRate(20000, "kg/hr");
      process.add(feed);
      ThreePhaseSeparator first = new ThreePhaseSeparator("3ph" + i, feed);
      process.add(first);
      Compressor compressor = new Compressor("comp" + i, first.getGasOutStream());
      compressor.setOutletPressure(150.0);
      process.add(compressor);
      Cooler cooler = new Cooler("cool" + i, compressor.getOutletStream());
      cooler.setOutletTemperature(303.0);
      process.add(cooler);
      Separator second = new Separator("sep2-" + i, cooler.getOutletStream());
      process.add(second);
      Heater heater = new Heater("heat" + i, second.getGasOutStream());
      heater.setOutletTemperature(340.0);
      process.add(heater);
    }
    return process;
  }

  /** Select the compressors from a constructed train. */
  public static List<Compressor> compressors(ProcessSystem process) {
    List<Compressor> result = new ArrayList<>();
    for (ProcessEquipmentInterface unit : process.getUnitOperations()) {
      if (unit instanceof Compressor) {
        result.add((Compressor) unit);
      }
    }
    return result;
  }

  /** Run one batch, waiting for every submitted compressor before returning. */
  public static void runCompressors(List<Compressor> compressors, boolean parallel) throws Exception {
    if (!parallel) {
      for (Compressor compressor : compressors) {
        compressor.run();
      }
      return;
    }
    List<Future<?>> futures = new ArrayList<>();
    for (Compressor compressor : compressors) {
      futures.add(NeqSimThreadPool.submit(() -> compressor.run()));
    }
    for (Future<?> future : futures) {
      future.get();
    }
  }

  @Benchmark
  public List<Compressor> compressorsSerial(Compressors state) throws Exception {
    runCompressors(state.compressors, false);
    return state.compressors;
  }

  @Benchmark
  public List<Compressor> compressorsParallel(Compressors state) throws Exception {
    runCompressors(state.compressors, true);
    return state.compressors;
  }

  @Benchmark
  public ProcessSystem framework(Trains state) {
    state.process.run();
    return state.process;
  }

  @Benchmark
  public ProcessSystem profiledFramework(Trains state, Profile profile) {
    state.process.run();
    profile.record(state.process);
    return state.process;
  }
}
