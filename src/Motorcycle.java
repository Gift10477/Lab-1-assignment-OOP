// c. Motorcycle — child of Vehicle
public class Motorcycle extends Vehicle {

    private boolean sidecarAttached;

    public Motorcycle(String make, String model, int year,
                      String color, double fuelCapacity,
                      String licensePlate, boolean sidecarAttached) {
        super(make, model, year, color, fuelCapacity, licensePlate);
        this.sidecarAttached = sidecarAttached;
    }

    @Override
    public void accelerate(double amount) {
        currentSpeed += amount;
        System.out.println("Motorcycle speed: " + currentSpeed + " km/h");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("Motorcycle has stopped.");
    }

    @Override
    public void gas(double liters) {
        fuelLevel += liters;
        System.out.println("Motorcycle fuel: " + fuelLevel + "L");
    }

    public void startEngine() {
        System.out.println("Motorcycle: VROOM VROOM!");
    }

    public void honk() {
        System.out.println("Motorcycle: Beep beep!");
    }

    public int getPassengerCapacity() {
        return sidecarAttached ? 2 : 1;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Sidecar: " + (sidecarAttached ? "Yes" : "No");
    }
}