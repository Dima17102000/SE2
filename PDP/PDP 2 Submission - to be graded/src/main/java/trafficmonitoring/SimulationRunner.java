package trafficmonitoring;

public class SimulationRunner {

    private Simulation simulation;

    public SimulationRunner(Simulation simulation) {
        this.simulation = simulation;
    }

    public void setSimulation(Simulation simulation) {
        this.simulation = simulation;
    }

    public void run(int steps) {
        simulation.simulate(steps);
    }
}