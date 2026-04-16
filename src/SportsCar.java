
public class SportsCar extends Vehicle implements Automobile {

    private int     topSpeedKmh;
    private boolean hasWing;

    public SportsCar(String make, String model, int year,
                     String color, double fuelCapacity,
                     String licensePlate, int topSpeedKmh, boolean hasWing) {
        super(make, model, year, color, fuelCapacity, licensePlate);
        this.topSpeedKmh = topSpeedKmh;
        this.hasWing     = hasWing;
    }

    @Override
    public void accelerate(double amount) {
        currentSpeed += amount;
        System.out.println("[SportsCar] Speed: " + currentSpeed + " km/h");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("[SportsCar] Has stopped.");
    }

    @Override
    public void gas(double liters) {
        fuelLevel += liters;
        System.out.println("[SportsCar] Fuel: " + fuelLevel + "L");
    }

    @Override public void   startEngine()         { System.out.println("SportsCar: VROOOOM!"); }
    @Override public void   stopEngine()          { System.out.println("SportsCar engine off."); }
    @Override public void   honk()                { System.out.println("SportsCar: BRAP!"); }
    @Override public String getVehicleType()      { return "Sports Car"; }
    @Override public int    getPassengerCapacity() { return 2; }
    @Override public String getFuelType()         { return "Premium Petrol"; }

    @Override
    public String toString() {
        return super.toString()
                + " | Top Speed: " + topSpeedKmh + " km/h"
                + " | Wing: "      + (hasWing ? "Yes" : "No");
    }
}