package trafficmonitoring;

public class SingleTrafficLightSimulation extends Simulation {

    private final ConsoleObserver consoleObserver = new ConsoleObserver();
    private final HistoryObserver historyObserver = new HistoryObserver();
    private final DeviceFactory factory = new DeviceFactory(consoleObserver, historyObserver);

    static final int VEHICLE_TRAFFIC = 0;
    static final int PEDESTRIAN_TRAFFIC = 1;
    static final int VEHICLE_WAITING = 2;
    static final int PEDESTRIAN_WAITING = 3;

    int state = VEHICLE_TRAFFIC;
    String[] simulationStateNames = { "Vehicle Traffic", "Pedestrian Traffic", "Vehicle Waiting",
            "Pedestrian Waiting" };

    PedestrianPresenceSensor pedestrianSensor = factory.createPedestrianSensor("Pedestrian Present");
    VehiclePresenceSensor vehiclePresenceSensorLeftLane = factory.createVehicleSensor("Left Lane Vehicle Present");
    VehiclePresenceSensor vehiclePresenceSensorRightLane = factory.createVehicleSensor("Right Lane Vehicle Present");
    TrafficLightSensorActuator vehicleTrafficLightLeftLane = factory
            .createTrafficLight("Traffic Light Vehicles Left Lane");
    TrafficLightSensorActuator vehicleTrafficLightRightLane = factory.createTrafficLight(
            "Traffic Light Vehicles Right Lane");
    TrafficLightSensorActuator pedestrianTrafficLight1 = factory.createTrafficLight("Traffic Light Pedestrians 1");
    TrafficLightSensorActuator pedestrianTrafficLight2 = factory.createTrafficLight("Traffic Light Pedestrians 2");

    public SingleTrafficLightSimulation() {

        addObserver(consoleObserver);
        addObserver(historyObserver);
    }

    public HistoryObserver getHistoryObserver() {
        return historyObserver;
    }

    public void switchToVehicleTraffic() {
        pedestrianTrafficLight1.setLightStatus(LightStatus.RED);
        pedestrianTrafficLight2.setLightStatus(LightStatus.RED);

        vehicleTrafficLightLeftLane.setLightStatus(LightStatus.ORANGE);
        vehicleTrafficLightRightLane.setLightStatus(LightStatus.ORANGE);

        vehicleTrafficLightLeftLane.setLightStatus(LightStatus.GREEN);
        vehicleTrafficLightRightLane.setLightStatus(LightStatus.GREEN);
    }

    public void switchToPedestrianTraffic() {
        vehicleTrafficLightLeftLane.setLightStatus(LightStatus.ORANGE);
        vehicleTrafficLightRightLane.setLightStatus(LightStatus.ORANGE);

        vehicleTrafficLightLeftLane.setLightStatus(LightStatus.RED);
        vehicleTrafficLightRightLane.setLightStatus(LightStatus.RED);

        pedestrianTrafficLight1.setLightStatus(LightStatus.GREEN);
        pedestrianTrafficLight2.setLightStatus(LightStatus.GREEN);
    }

    @Override
    public void simulate(int steps) {
        for (int i = 0; i < steps; i++) {

            String event = "STEP: " + i
                    + " (State: " + simulationStateNames[state] + ")";

            notifyObservers(event);

            switch (state) {
                case VEHICLE_TRAFFIC -> {
                    // we use the modulo operator to have different simulation results in different
                    // steps,
                    // but keep them deterministic (else we could use a random variable)
                    if (i % 3 == 0) {
                        pedestrianSensor.setPedestrianPresent(true);
                        state = PEDESTRIAN_WAITING;
                    }
                }
                case PEDESTRIAN_WAITING -> {
                    switchToPedestrianTraffic();
                    pedestrianSensor.setPedestrianPresent(false);
                    state = PEDESTRIAN_TRAFFIC;
                }
                case PEDESTRIAN_TRAFFIC -> {
                    if (i % 3 != 0) {
                        // a vehicle arrived
                        if (i % 2 == 0) {
                            vehiclePresenceSensorLeftLane.setVehiclePresent(true);
                        } else {
                            vehiclePresenceSensorRightLane.setVehiclePresent(true);
                        }
                    }
                    state = VEHICLE_WAITING;
                }
                case VEHICLE_WAITING -> {
                    switchToVehicleTraffic();
                    vehiclePresenceSensorRightLane.setVehiclePresent(false);
                    vehiclePresenceSensorLeftLane.setVehiclePresent(false);
                    state = VEHICLE_TRAFFIC;
                }
            }
        }
    }
}