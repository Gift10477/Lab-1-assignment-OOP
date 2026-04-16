
public class Sedan extends Vehicle implements Automobile {

    private int     numberOfDoors;
    private boolean hasBootSpace;

    public Sedan(String make, String model, int year,
                 String color, double fuelCapacity,
                 String licensePlate, int numberOfDoors, boolean hasBootSpace) {
        super(make, model, year, color, fuelCapacity, licensePlate);
        this.numberOfDoors = numberOfDoors;
        this.hasBootSpace  = hasBootSpace;
    }

    // Overriding Vehicle abstract methods
    @Override
    public void accelerate(double amount) {
        currentSpeed += amount;
        System.out.println("[Sedan] Accelerating by " + amount
                + " km/h. Speed: " + currentSpeed + " km/h");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("[Sedan] Has stopped.");
    }

    @Override
    public void gas(double liters) {
        fuelLevel += liters;
        System.out.println("[Sedan] Fuel is now: " + fuelLevel + "L");
    }

    // Implementing Automobile interface methods
    @Override public void   startEngine()        { System.out.println("Sedan: hmmm..."); }
    @Override public void   stopEngine()         { System.out.println("Sedan engine off."); }
    @Override public void   honk()               { System.out.println("Sedan: Beep!"); }
    @Override public String getVehicleType()     { return "Sedan"; }
    @Override public int    getPassengerCapacity(){ return 5; }
    @Override public String getFuelType()        { return "Petrol"; }

    // Overloaded accelerate() methods — e. demonstration
    public void accelerate() {
        currentSpeed += 10;
        System.out.println("[Sedan] Default +10 km/h. Speed: " + currentSpeed + " km/h");
    }

    public void accelerate(double amount, int gear) {
        currentSpeed += amount;
        System.out.println("[Sedan] Gear " + gear + ", +" + amount
                + " km/h. Speed: " + currentSpeed + " km/h");
    }

    public void accelerate(double amount, boolean turbo) {
        currentSpeed += turbo ? amount * 1.5 : amount;
        System.out.println("[Sedan] " + (turbo ? "Turbo ON!" : "Normal.")
                + " Speed: " + currentSpeed + " km/h");
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Doors: "      + numberOfDoors
                + " | Boot Space: " + (hasBootSpace ? "Yes" : "No");
    }
}