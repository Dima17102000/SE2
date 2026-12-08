package trafficmonitoring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TrafficLightSensorTest {
    @Test
    public void testTrafficLightSensor() {
        TrafficLightSensorActuator sensor = new TrafficLightSensorActuator("Traffic Light Sensor");

        sensor.setLightStatus(LightStatus.GREEN);
        assertEquals(LightStatus.GREEN, sensor.getLightStatus());

        sensor.setLightStatus(LightStatus.ORANGE);
        assertEquals(LightStatus.ORANGE, sensor.getLightStatus());

        sensor.setLightStatus(LightStatus.RED);
        assertEquals(LightStatus.RED, sensor.getLightStatus());
    }
}
