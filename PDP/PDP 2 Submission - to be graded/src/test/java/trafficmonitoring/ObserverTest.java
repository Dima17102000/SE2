package trafficmonitoring;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ObserverTest {

    @Test
    public void testObserverReceivesEvents() {

        VehiclePresenceSensor sensor = new VehiclePresenceSensor("Test Sensor");

        HistoryObserver history = new HistoryObserver();

        sensor.addObserver(history);

        sensor.setVehiclePresent(true);

        assertEquals(1, history.getHistory().size());

        assertEquals(
                "Vehicle presence status: true (Device: Test Sensor)",
                history.getHistory().get(0));
    }

    @Test
    public void testRemoveObserver() {

        VehiclePresenceSensor sensor = new VehiclePresenceSensor("Test Sensor");

        HistoryObserver history = new HistoryObserver();

        sensor.addObserver(history);

        sensor.setVehiclePresent(true);

        sensor.removeObserver(history);

        sensor.setVehiclePresent(false);

        assertEquals(1, history.getHistory().size());
    }

    @Test
    public void testMultipleObservers() {

        VehiclePresenceSensor sensor = new VehiclePresenceSensor("Test Sensor");

        HistoryObserver history1 = new HistoryObserver();
        HistoryObserver history2 = new HistoryObserver();

        sensor.addObserver(history1);
        sensor.addObserver(history2);

        sensor.setVehiclePresent(true);

        assertEquals(1, history1.getHistory().size());
        assertEquals(1, history2.getHistory().size());

        assertEquals(
                history1.getHistory(),
                history2.getHistory());
    }

    @Test
    public void testSimulationObserver() {

        SingleTrafficLightSimulation simulation = new SingleTrafficLightSimulation();

        HistoryObserver history = new HistoryObserver();

        simulation.addObserver(history);

        simulation.simulate(2);

        assertEquals(2, history.getHistory().size());

        assertEquals(
                "STEP: 0 (State: Vehicle Traffic)",
                history.getHistory().get(0));

        assertEquals(
                "STEP: 1 (State: Pedestrian Waiting)",
                history.getHistory().get(1));

        simulation.removeObserver(history);

        simulation.simulate(1);

        assertEquals(2, history.getHistory().size());
    }

}
