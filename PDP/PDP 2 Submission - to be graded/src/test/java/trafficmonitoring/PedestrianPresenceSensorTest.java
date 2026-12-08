package trafficmonitoring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PedestrianPresenceSensorTest {
    @Test
    public void testPedestrianSensor() {
        PedestrianPresenceSensor sensor = new PedestrianPresenceSensor("Pedestrian Sensor");

        sensor.setPedestrianPresent(true);
        assertTrue(sensor.isPedestrianPresent());

        sensor.setPedestrianPresent(false);
        assertFalse(sensor.isPedestrianPresent());
    }
}
