package com.equinor.neqsim.benchmark.process;

import java.util.concurrent.TimeUnit;
import neqsim.process.equipment.distillation.DistillationColumn;
import neqsim.process.equipment.stream.Stream;
import neqsim.thermo.system.SystemInterface;
import neqsim.thermo.system.SystemSrkEos;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/**
 * Cold build-and-solve workloads migrated from NeqSim's timing-only SolverSpeedBenchmark.
 * Core DistillationSolverBenchmarkTest remains the solver correctness authority.
 * Solver selection uses the real API: unsupported NeqSim versions fail, never substitute a solver.
 */
@State(Scope.Thread)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Warmup(iterations = 2, time = 3)
@Measurement(iterations = 5, time = 3)
@Fork(1)
public class DistillationSolverBenchmark {

  @Param({"DIRECT_SUBSTITUTION", "INSIDE_OUT", "MATRIX_INSIDE_OUT", "NEWTON",
      "NAPHTALI_SANDHOLM", "MESH_RESIDUAL", "AUTO"})
  public String solver;

  /** Additional cases beyond the original external five-tray deethanizer. */
  @State(Scope.Thread)
  public static class RepresentativeCase {
    @Param({"deethanizer_10", "depropanizer", "debutanizer", "lean_demethanizer"})
    public String caseName;
  }

  /** Returns a fresh standard deethanizer feed. */
  public static SystemInterface deethanizerFeed() {
    SystemInterface gas = new SystemSrkEos(216, 30.00);
    gas.addComponent("nitrogen", 1.67366E-3);
    gas.addComponent("CO2", 1.06819E-4);
    gas.addComponent("methane", 5.14168E-1);
    gas.addComponent("ethane", 1.92528E-1);
    gas.addComponent("propane", 1.70001E-1);
    gas.addComponent("i-butane", 3.14561E-2);
    gas.addComponent("n-butane", 5.58678E-2);
    gas.addComponent("i-pentane", 1.29573E-2);
    gas.addComponent("n-pentane", 1.23719E-2);
    gas.addComponent("n-hexane", 5.12878E-3);
    gas.addComponent("n-heptane", 1.0E-2);
    gas.setMixingRule("classic");
    return gas;
  }

  /**
   * Builds a fresh column using the original core case specifications, without solving it.
   *
   * @param caseName one of the five migrated case names
   * @param solverType requested solver
   * @return configured column with a flashed feed
   */
  public static DistillationColumn createColumn(
      String caseName, DistillationColumn.SolverType solverType) {
    DistillationColumn column;
    switch (caseName) {
      case "deethanizer_5":
      case "deethanizer_10":
        int trays = "deethanizer_5".equals(caseName) ? 5 : 10;
        column = new DistillationColumn(caseName, trays, true, false);
        column.addFeedStream(feed(caseName, deethanizerFeed(), 100.0), trays);
        column.getReboiler().setOutletTemperature(378.15);
        column.setTopPressure(30.0);
        column.setBottomPressure(32.0);
        column.setMaxNumberOfIterations(trays == 5 ? 50 : 80);
        break;
      case "depropanizer":
        column = fractionator(caseName, "propane", "n-butane", "n-pentane",
            10.0, 318.15, 303.15, 363.15);
        break;
      case "debutanizer":
        column = fractionator(caseName, "n-butane", "n-pentane", "n-hexane",
            6.0, 353.15, 318.15, 403.15);
        break;
      case "lean_demethanizer":
        SystemInterface fluid = new SystemSrkEos(216.0, 30.0);
        fluid.addComponent("methane", 0.55);
        fluid.addComponent("ethane", 0.20);
        fluid.addComponent("propane", 0.15);
        fluid.addComponent("n-butane", 0.07);
        fluid.addComponent("n-pentane", 0.03);
        fluid.setMixingRule("classic");
        column = new DistillationColumn(caseName, 7, true, false);
        column.addFeedStream(feed(caseName, fluid, 100.0), 4);
        column.setTopPressure(30.0);
        column.setBottomPressure(31.0);
        column.getReboiler().setOutletTemperature(373.15);
        configureRepresentativeTolerances(column);
        break;
      default:
        throw new IllegalArgumentException("Unknown distillation workload: " + caseName);
    }
    column.setSolverType(solverType);
    if (solverType == DistillationColumn.SolverType.INSIDE_OUT
        || solverType == DistillationColumn.SolverType.MATRIX_INSIDE_OUT) {
      column.setInnerLoopSteps(2);
    }
    return column;
  }

  /** Flashes a fresh feed outside any shared mutable fixture. */
  private static Stream feed(String name, SystemInterface fluid, double flowKgPerHour) {
    Stream feed = new Stream("feed_" + name, fluid);
    feed.setFlowRate(flowKgPerHour, "kg/hr");
    feed.run();
    return feed;
  }

  /** Builds either of the original three-component fractionators. */
  private static DistillationColumn fractionator(String name, String light, String middle,
      String heavy, double pressure, double feedTemperature, double condenserTemperature,
      double reboilerTemperature) {
    SystemInterface fluid = new SystemSrkEos(feedTemperature, pressure);
    fluid.addComponent(light, 0.35);
    fluid.addComponent(middle, 0.45);
    fluid.addComponent(heavy, 0.20);
    fluid.setMixingRule("classic");
    DistillationColumn column = new DistillationColumn(name, 6, true, true);
    column.addFeedStream(feed(name, fluid, 250.0), 3);
    column.setTopPressure(pressure);
    column.setBottomPressure(pressure + 0.2);
    column.getCondenser().setOutletTemperature(condenserTemperature);
    column.getReboiler().setOutletTemperature(reboilerTemperature);
    column.setCondenserRefluxRatio(1.8);
    configureRepresentativeTolerances(column);
    return column;
  }

  /** Preserves the explicit tolerances of the original representative cases. */
  private static void configureRepresentativeTolerances(DistillationColumn column) {
    column.setMaxNumberOfIterations(80);
    column.setTemperatureTolerance(1.0e-1);
    column.setMassBalanceTolerance(2.0e-1);
    column.setEnthalpyBalanceTolerance(2.0e-1);
  }

  /** Builds and solves a migrated case, rejecting an unsuccessful solve explicitly. */
  public static DistillationColumn runColumn(
      String caseName, DistillationColumn.SolverType solverType) {
    DistillationColumn column = createColumn(caseName, solverType);
    column.run();
    if (!column.solved()) {
      throw new IllegalStateException(caseName + "/" + solverType + ": "
          + column.getConvergenceDiagnostics());
    }
    return column;
  }

  /** Retains the original external helper and five-tray workload. */
  public static DistillationColumn runDeethanizer(DistillationColumn.SolverType solverType) {
    return runColumn("deethanizer_5", solverType);
  }

  /** Builds and solves a five-tray deethanizer; setup and feed flash are timed. */
  @Benchmark
  public double deethanizer() {
    DistillationColumn column = runDeethanizer(DistillationColumn.SolverType.valueOf(solver));
    return column.getGasOutStream().getFlowRate("kg/hr") + column.getLiquidOutStream().getTemperature();
  }

  /** Builds and solves each additional representative case on the same cold-start basis. */
  @Benchmark
  public DistillationColumn representativeColumn(RepresentativeCase workload) {
    return runColumn(workload.caseName, DistillationColumn.SolverType.valueOf(solver));
  }
}
