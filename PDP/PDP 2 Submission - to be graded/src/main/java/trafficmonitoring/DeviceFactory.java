package trafficmonitoring;

public class DeviceFactory {

    private final SimulationObserver[] observers;

    public DeviceFactory(SimulationObserver... observers) {
        this.observers = observers.clone();
    }

    private <T extends Device> T configure(T device) {
        for (SimulationObserver observer : observers) {
            device.addObserver(observer);
        }
        return device;
    }

    public VehiclePresenceSensor createVehicleSensor(String name) {
        return configure(new VehiclePresenceSensor(name));
    }

    public PedestrianPresenceSensor createPedestrianSensor(String name) {
        return configure(new PedestrianPresenceSensor(name));
    }

    public TrafficLightSensorActuator createTrafficLight(String name) {
        return configure(new TrafficLightSensorActuator(name));
    }
}
