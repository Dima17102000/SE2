package trafficmonitoring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VehiclePresenceSensorTest {
    @Test
    public void testVehicleSensor() {
        VehiclePresenceSensor sensor = new VehiclePresenceSensor("Vehicle Sensor");

        sensor.setVehiclePresent(true);
        assertTrue(sensor.isVehiclePresent());

        sensor.setVehiclePresent(false);
        assertFalse(sensor.isVehiclePresent());
    }
}
