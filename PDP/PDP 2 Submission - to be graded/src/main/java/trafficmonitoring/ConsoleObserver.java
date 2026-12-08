package trafficmonitoring;

public class ConsoleObserver implements SimulationObserver {

    @Override
    public void onEvent(String event) {
        System.out.println(event);
    }
}
