package trafficmonitoring;

import java.util.ArrayList;
import java.util.List;

public abstract class Device {

    private String name;

    private final List<SimulationObserver> observers = new ArrayList<>();

    public Device(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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
}
