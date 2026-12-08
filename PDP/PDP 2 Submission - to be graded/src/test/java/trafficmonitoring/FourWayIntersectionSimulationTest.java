
package trafficmonitoring;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class FourWayIntersectionSimulationTest {

        @Test
        public void testFourWayIntersectionSimulation() {

                FourWayIntersectionSimulation simulation = new FourWayIntersectionSimulation();

                simulation.simulate(2);

                List<String> history = simulation.getHistoryObserver().getHistory();

                assertFalse(history.isEmpty());

                assertEquals("STEP: 0", history.get(0));

                assertTrue(history.contains(
                                "Traffic light status changed: GREEN (Device: North Traffic Light)"));

                assertTrue(history.contains(
                                "Traffic light status changed: GREEN (Device: South Traffic Light)"));

                assertTrue(history.contains(
                                "Traffic light status changed: GREEN (Device: East Traffic Light)"));

                assertTrue(history.contains(
                                "Traffic light status changed: GREEN (Device: West Traffic Light)"));
        }

        @Test
        public void testTrafficLightSwitchingOrder() {

                FourWayIntersectionSimulation simulation = new FourWayIntersectionSimulation();

                simulation.simulate(2);

                List<String> history = simulation.getHistoryObserver().getHistory();

                int northGreen = history.indexOf(
                                "Traffic light status changed: GREEN (Device: North Traffic Light)");

                int northRed = history.indexOf(
                                "Traffic light status changed: RED (Device: North Traffic Light)");

                int eastGreen = history.indexOf(
                                "Traffic light status changed: GREEN (Device: East Traffic Light)");

                assertTrue(northGreen >= 0);
                assertTrue(northRed > northGreen);
                assertTrue(eastGreen > northRed);
        }

        @Test
        public void testVehicleSensors() {
                FourWayIntersectionSimulation simulation = new FourWayIntersectionSimulation();

                simulation.simulate(2);

                List<String> history = simulation.getHistoryObserver().getHistory();

                String[] directions = { "North", "South", "East", "West" };

                for (String direction : directions) {
                        assertTrue(history.contains(
                                        "Vehicle presence status: true (Device: "
                                                        + direction + " Vehicle Sensor)"));

                        assertTrue(history.contains(
                                        "Vehicle presence status: false (Device: "
                                                        + direction + " Vehicle Sensor)"));
                }
        }
}
