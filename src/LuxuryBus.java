
public class LuxuryBus extends Bus {

    private boolean hasWifi;
    private boolean hasAC;

    public LuxuryBus(String make, String model, int year,
                     String color, double fuelCapacity,
                     String licensePlate, String routeNumber,
                     boolean hasWifi, boolean hasAC) {
        super(make, model, year, color, fuelCapacity, licensePlate, routeNumber);
        this.hasWifi = hasWifi;
        this.hasAC   = hasAC;
    }

    @Override
    public void accelerate(double amount) {
        currentSpeed += amount;
        System.out.println("Luxury Bus glides smoothly: " + currentSpeed + " km/h");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("Luxury Bus has stopped gracefully.");
    }

    @Override
    public void gas(double liters) {
        fuelLevel += liters;
        System.out.println("Luxury Bus refuelled: " + fuelLevel + "L");
    }

    @Override
    public void startEngine() {
        System.out.println("Luxury Bus starts silently...");
    }

    @Override
    public void honk() {
        System.out.println("Luxury Bus: soft horn~");
    }

    @Override
    public String toString() {
        return super.toString()
                + " | WiFi: " + (hasWifi ? "Yes" : "No")
                + " | AC: "   + (hasAC   ? "Yes" : "No");
    }
}
