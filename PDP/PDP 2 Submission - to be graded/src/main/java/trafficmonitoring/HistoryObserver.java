package trafficmonitoring;

import java.util.ArrayList;
import java.util.List;

public class HistoryObserver implements SimulationObserver {

    private final List<String> history = new ArrayList<>();

    @Override
    public void onEvent(String event) {
        history.add(event);
    }

    public List<String> getHistory() {
        return List.copyOf(history);
    }
}
