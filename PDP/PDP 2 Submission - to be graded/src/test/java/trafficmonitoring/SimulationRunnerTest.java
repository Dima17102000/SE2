
package trafficmonitoring;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimulationRunnerTest {

    @Test
    public void testSwitchSimulationStrategy() {

        SingleTrafficLightSimulation single = new SingleTrafficLightSimulation();

        FourWayIntersectionSimulation fourWay = new FourWayIntersectionSimulation();

        SimulationRunner runner = new SimulationRunner(single);

        runner.run(2);

        assertFalse(single.getHistoryObserver().getHistory().isEmpty());
        assertTrue(fourWay.getHistoryObserver().getHistory().isEmpty());

        int singleHistorySize = single.getHistoryObserver().getHistory().size();

        runner.setSimulation(fourWay);

        runner.run(2);

        assertFalse(fourWay.getHistoryObserver().getHistory().isEmpty());

        assertEquals(
                singleHistorySize,
                single.getHistoryObserver().getHistory().size());
    }
}
