package trafficmonitoring;

import java.util.ArrayList;
import java.util.List;

public abstract class Simulation {

    private final List<SimulationObserver> observers = new ArrayList<>();

    public void addObserver(SimulationObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(SimulationObserver observer) {
        observers.remove(observer);
    }

    protected void notifyObservers(String event) {
        for (SimulationObserver observer : observers) {
            observer.onEvent(event);
        }
    }

    public abstract void simulate(int steps);
}
