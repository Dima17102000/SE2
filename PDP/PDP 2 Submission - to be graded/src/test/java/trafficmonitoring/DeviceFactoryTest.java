package trafficmonitoring;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DeviceFactoryTest {

    @Test
    public void testCreateVehicleSensor() {

        HistoryObserver history = new HistoryObserver();

        DeviceFactory factory = new DeviceFactory(history);

        VehiclePresenceSensor sensor = factory.createVehicleSensor("Test Vehicle Sensor");

        assertNotNull(sensor);
        assertEquals("Test Vehicle Sensor", sensor.getName());

        sensor.setVehiclePresent(true);

        assertEquals(1, history.getHistory().size());

        assertEquals(
                "Vehicle presence status: true (Device: Test Vehicle Sensor)",
                history.getHistory().get(0));
    }

    @Test
    public void testCreatePedestrianSensor() {

        HistoryObserver history = new HistoryObserver();

        DeviceFactory factory = new DeviceFactory(history);

        PedestrianPresenceSensor sensor = factory.createPedestrianSensor("Test Pedestrian Sensor");

        assertNotNull(sensor);
        assertEquals("Test Pedestrian Sensor", sensor.getName());

        sensor.setPedestrianPresent(true);

        assertEquals(1, history.getHistory().size());

        assertEquals(
                "Pedestrian presence status: true (Device: Test Pedestrian Sensor)",
                history.getHistory().get(0));
    }

    @Test
    public void testCreateTrafficLight() {

        HistoryObserver history = new HistoryObserver();

        DeviceFactory factory = new DeviceFactory(history);

        TrafficLightSensorActuator light = factory.createTrafficLight("Test Traffic Light");

        assertNotNull(light);
        assertEquals("Test Traffic Light", light.getName());

        light.setLightStatus(LightStatus.GREEN);

        assertEquals(LightStatus.GREEN, light.getLightStatus());

        assertEquals(1, history.getHistory().size());

        assertEquals(
                "Traffic light status changed: GREEN (Device: Test Traffic Light)",
                history.getHistory().get(0));
    }

}
