package trafficmonitoring;

public class FourWayIntersectionSimulation extends Simulation {

    private final ConsoleObserver consoleObserver = new ConsoleObserver();

    private final HistoryObserver historyObserver = new HistoryObserver();

    private final DeviceFactory factory = new DeviceFactory(consoleObserver, historyObserver);

    private final TrafficLightSensorActuator northLight = factory.createTrafficLight("North Traffic Light");

    private final TrafficLightSensorActuator southLight = factory.createTrafficLight("South Traffic Light");

    private final TrafficLightSensorActuator eastLight = factory.createTrafficLight("East Traffic Light");

    private final TrafficLightSensorActuator westLight = factory.createTrafficLight("West Traffic Light");

    private final VehiclePresenceSensor northSensor = factory.createVehicleSensor("North Vehicle Sensor");

    private final VehiclePresenceSensor southSensor = factory.createVehicleSensor("South Vehicle Sensor");

    private final VehiclePresenceSensor eastSensor = factory.createVehicleSensor("East Vehicle Sensor");

    private final VehiclePresenceSensor westSensor = factory.createVehicleSensor("West Vehicle Sensor");

    public FourWayIntersectionSimulation() {
        addObserver(consoleObserver);
        addObserver(historyObserver);
    }

    public HistoryObserver getHistoryObserver() {
        return historyObserver;
    }

    public void switchToNorthSouth() {
        if (eastLight.getLightStatus() == LightStatus.GREEN) {
            eastLight.setLightStatus(LightStatus.ORANGE);
        }

        if (westLight.getLightStatus() == LightStatus.GREEN) {
            westLight.setLightStatus(LightStatus.ORANGE);
        }

        eastLight.setLightStatus(LightStatus.RED);
        westLight.setLightStatus(LightStatus.RED);

        northLight.setLightStatus(LightStatus.GREEN);
        southLight.setLightStatus(LightStatus.GREEN);
    }

    public void switchToEastWest() {
        northLight.setLightStatus(LightStatus.ORANGE);
        southLight.setLightStatus(LightStatus.ORANGE);

        northLight.setLightStatus(LightStatus.RED);
        southLight.setLightStatus(LightStatus.RED);

        eastLight.setLightStatus(LightStatus.GREEN);
        westLight.setLightStatus(LightStatus.GREEN);
    }

    @Override
    public void simulate(int steps) {
        for (int i = 0; i < steps; i++) {
            notifyObservers("STEP: " + i);

            if (i % 2 == 0) {
                northSensor.setVehiclePresent(true);
                southSensor.setVehiclePresent(true);

                switchToNorthSouth();

                northSensor.setVehiclePresent(false);
                southSensor.setVehiclePresent(false);

            } else {
                eastSensor.setVehiclePresent(true);
                westSensor.setVehiclePresent(true);

                switchToEastWest();

                eastSensor.setVehiclePresent(false);
                westSensor.setVehiclePresent(false);
            }
        }
    }

}
