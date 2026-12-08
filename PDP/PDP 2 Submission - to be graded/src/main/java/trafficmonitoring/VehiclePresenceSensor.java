package trafficmonitoring;

public class VehiclePresenceSensor extends Device {
    private boolean vehiclePresent = false;

    public VehiclePresenceSensor(String name) {
        super(name);
    }

    public boolean isVehiclePresent() {
        return vehiclePresent;
    }

    public void setVehiclePresent(boolean presence) {
        vehiclePresent = presence;

        notifyObservers(
                "Vehicle presence status: " + presence
                        + " (Device: " + getName() + ")");
    }
}
