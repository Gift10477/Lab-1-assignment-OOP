// b. Interface Automobile
public interface Automobile {

    // Constants
    int    MAX_PASSENGERS = 8;
    int    MIN_YEAR       = 1886;
    double MAX_SPEED      = 300.0;

    // Methods
    void   startEngine();
    void   stopEngine();
    void   honk();
    String getVehicleType();
    int    getPassengerCapacity();
    String getFuelType();

    // Default methods
    default boolean isMoving(double speed) {
        return speed > 0;
    }

    default void displayInfo(String make, String model,
                             int year, double fuelLevel,
                             double fuelCapacity) {
        System.out.println("--- Vehicle Info ---");
        System.out.println("Vehicle  : " + year + " " + make + " " + model);
        System.out.println("Fuel     : " + String.format("%.1f", fuelLevel)
                + "L / " + fuelCapacity + "L");
    }
}