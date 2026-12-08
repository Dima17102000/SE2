package trafficmonitoring;

public class Main {

    public static void main(String[] args) {

        int simulationSteps = 10;

        SimulationRunner runner = new SimulationRunner(
                new SingleTrafficLightSimulation());

        runner.run(simulationSteps);

        System.out.println("\nSwitching simulation strategy...\n");

        runner.setSimulation(
                new FourWayIntersectionSimulation());

        runner.run(simulationSteps);

        System.out.println("Simulation completed.");
    }
}
