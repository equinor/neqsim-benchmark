package com.equinor.neqsim.benchmark.process;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.stream.Stream;
import neqsim.process.equipment.distillation.DistillationColumn;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openjdk.jmh.annotations.Param;

/** CI-safe checks of every JMH solver/case pair using the selected NeqSim artifact. */
class DistillationSolverBenchmarkTest {

  static Stream<Arguments> workloads() throws ReflectiveOperationException {
    String[] solvers = DistillationSolverBenchmark.class.getField("solver")
        .getAnnotation(Param.class).value();
    String[] additional = DistillationSolverBenchmark.RepresentativeCase.class.getField("caseName")
        .getAnnotation(Param.class).value();
    return Stream.concat(Stream.of("deethanizer_5"), Arrays.stream(additional))
        .flatMap(name -> Arrays.stream(solvers).map(solver -> Arguments.of(name, solver)));
  }

  @ParameterizedTest(name = "{0}/{1}")
  @MethodSource("workloads")
  void migratedWorkloadConvergesAndClosesMass(String name, String solver) {
    DistillationColumn column = DistillationSolverBenchmark.runColumn(
        name, DistillationColumn.SolverType.valueOf(solver));
    assertTrue(column.solved(), column::getConvergenceDiagnostics);
    assertNotNull(column.getLastSolverTypeUsed());
    assertNotNull(column.getLastSolveStatus());
    assertFalse(column.getLastSolveStatusReason().trim().isEmpty());
    assertTrue(column.getLastSolveStatus() == DistillationColumn.SolveStatus.RIGOROUS_CONVERGED
        || column.getLastSolveStatus() == DistillationColumn.SolveStatus.RECONCILED_PRODUCTS,
        column::getConvergenceDiagnostics);
    double expectedFeed = name.equals("depropanizer") || name.equals("debutanizer") ? 250.0 : 100.0;
    double gas = column.getGasOutStream().getFlowRate("kg/hr");
    double liquid = column.getLiquidOutStream().getFlowRate("kg/hr");
    assertTrue(Double.isFinite(gas) && gas >= 0.0);
    assertTrue(Double.isFinite(liquid) && liquid >= 0.0);
    // Same 0.5% external product closure contract as the retained core solver comparison.
    assertEquals(expectedFeed, gas + liquid, expectedFeed * 0.005);
    assertTrue(Double.isFinite(column.getGasOutStream().getTemperature()));
    assertTrue(Double.isFinite(column.getLiquidOutStream().getTemperature()));
  }

  @Test
  void invalidWorkloadAndSolverFailExplicitly() {
    assertThrows(IllegalArgumentException.class, () -> DistillationSolverBenchmark.createColumn(
        "unknown", DistillationColumn.SolverType.DIRECT_SUBSTITUTION));
    DistillationSolverBenchmark benchmark = new DistillationSolverBenchmark();
    benchmark.solver = "UNSUPPORTED_SOLVER";
    assertThrows(IllegalArgumentException.class, benchmark::deethanizer);
  }
}
