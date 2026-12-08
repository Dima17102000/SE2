package trafficmonitoring;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class SingleTrafficLightSimulationTest {

        @Test
        public void testSingleTrafficLightSimulationRun() {

                SingleTrafficLightSimulation simulation = new SingleTrafficLightSimulation();

                simulation.simulate(2);

                List<String> history = simulation.getHistoryObserver().getHistory();

                assertFalse(history.isEmpty());

                assertEquals(
                                "STEP: 0 (State: Vehicle Traffic)",
                                history.get(0));

                assertTrue(history.contains(
                                "Pedestrian presence status: true (Device: Pedestrian Present)"));

                assertTrue(history.contains(
                                "STEP: 1 (State: Pedestrian Waiting)"));

                assertTrue(history.contains(
                                "Traffic light status changed: GREEN (Device: Traffic Light Pedestrians 1)"));
        }
}
