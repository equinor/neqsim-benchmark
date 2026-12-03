package com.equinor.neqsim.benchmark;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.equinor.neqsim.benchmark.process.IndependentTrainsBenchmark;
import java.util.List;
import java.util.Map;
import neqsim.process.equipment.compressor.Compressor;
import neqsim.process.equipment.heatexchanger.Heater;
import neqsim.process.processmodel.ProcessSystem;
import org.junit.jupiter.api.Test;

/** Checks the migrated workloads independently of their timings. */
class IndependentTrainsBenchmarkTest {
  @Test
  void sequentialAndOptimizedTrainsAgreeAndProduceProfiles() {
    ProcessSystem sequential = IndependentTrainsBenchmark.buildTrains(false, 2);
    ProcessSystem optimized = IndependentTrainsBenchmark.buildTrains(true, 2);
    sequential.setProfilingEnabled(true);
    optimized.setProfilingEnabled(true);
    sequential.run();
    optimized.run();
    assertTrue(sequential.getRunStatus().isSuccess());
    assertTrue(optimized.getRunStatus().isSuccess());
    for (int i = 0; i < 2; i++) {
      Heater seq = (Heater) sequential.getUnit("heat" + i);
      Heater opt = (Heater) optimized.getUnit("heat" + i);
      assertEquals(340.0, seq.getOutletStream().getTemperature(), 1e-6);
      assertEquals(seq.getOutletStream().getTemperature(), opt.getOutletStream().getTemperature(), 1e-6);
      assertEquals(seq.getOutletStream().getFlowRate("kg/hr"), opt.getOutletStream().getFlowRate("kg/hr"), 1e-5);
      assertTrue(seq.getOutletStream().getFlowRate("kg/hr") > 0.0);
    }
    for (ProcessSystem process : new ProcessSystem[] {sequential, optimized}) {
      Map<String, double[]> profile = process.getExecutionProfile();
      assertFalse(profile.isEmpty());
      assertTrue(process.getLastRunElapsedMs() > 0.0);
      assertTrue(profile.containsKey("comp0"));
      for (double[] entry : profile.values()) {
        assertTrue(entry[0] >= 0.0);
        assertTrue(entry[1] >= 1.0);
      }
    }
  }

  @Test
  void serialAndParallelCompressorBatchesAgree() throws Exception {
    ProcessSystem process = IndependentTrainsBenchmark.buildTrains(true, 8);
    process.run();
    List<Compressor> compressors = IndependentTrainsBenchmark.compressors(process);
    assertEquals(8, compressors.size());
    IndependentTrainsBenchmark.runCompressors(compressors, false);
    double[] serialFlow = new double[compressors.size()];
    for (int i = 0; i < compressors.size(); i++) {
      serialFlow[i] = compressors.get(i).getOutletStream().getFlowRate("kg/hr");
      assertTrue(serialFlow[i] > 0.0);
    }
    IndependentTrainsBenchmark.runCompressors(compressors, true);
    for (int i = 0; i < compressors.size(); i++) {
      assertEquals(150.0, compressors.get(i).getOutletStream().getPressure("bara"), 1e-6);
      assertEquals(serialFlow[i], compressors.get(i).getOutletStream().getFlowRate("kg/hr"), 1e-5);
    }
  }

  @Test
  void profileCountersAggregateEquipmentClasses() {
    IndependentTrainsBenchmark.Trains state = new IndependentTrainsBenchmark.Trains();
    state.trainCount = 1;
    state.optimized = false;
    state.setup();
    IndependentTrainsBenchmark.Profile counters = new IndependentTrainsBenchmark.Profile();
    counters.setup(state);
    ProcessSystem cold = IndependentTrainsBenchmark.buildTrains(false, 1);
    cold.setProfilingEnabled(true);
    cold.run();
    counters.record(cold);
    assertEquals(1, counters.runs);
    assertTrue(counters.wallNanos > 0);
    assertTrue(counters.compressorCalls > 0);
    assertEquals(counters.unitCalls, counters.streamCalls + counters.threePhaseSeparatorCalls
        + counters.compressorCalls + counters.coolerCalls + counters.separatorCalls + counters.heaterCalls);
    assertEquals(counters.unitNanos, counters.streamNanos + counters.threePhaseSeparatorNanos
        + counters.compressorNanos + counters.coolerNanos + counters.separatorNanos + counters.heaterNanos);
  }
}
