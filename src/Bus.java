
public class Bus extends Vehicle {

    private String routeNumber;
    private int    currentPassengers;

    public Bus(String make, String model, int year,
               String color, double fuelCapacity,
               String licensePlate, String routeNumber) {
        super(make, model, year, color, fuelCapacity, licensePlate);
        this.routeNumber       = routeNumber;
        this.currentPassengers = 0;
    }

    @Override
    public void accelerate(double amount) {
        currentSpeed += amount;
        System.out.println("Bus speed: " + currentSpeed + " km/h");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("Bus has stopped. Route: " + routeNumber);
    }

    @Override
    public void gas(double liters) {
        fuelLevel += liters;
        System.out.println("Bus fuel: " + fuelLevel + "L");
    }

    public void startEngine() {
        System.out.println("Bus: CHUGGA CHUGGA! Route " + routeNumber + " ready.");
    }

    public void honk() {
        System.out.println("Bus: HOOOONK!");
    }

    public void boardPassenger() {
        if (currentPassengers >= 8) { System.out.println("Bus is full!"); return; }
        currentPassengers++;
        System.out.println("Passenger boarded. On board: " + currentPassengers);
    }

    public void exitPassenger() {
        if (currentPassengers <= 0) { System.out.println("No passengers!"); return; }
        currentPassengers--;
        System.out.println("Passenger exited. On board: " + currentPassengers);
    }

    public String getRouteNumber() { return routeNumber; }
    public int getCurrentPassengers() { return currentPassengers; }

    @Override
    public String toString() {
        return super.toString()
                + " | Route: "      + routeNumber
                + " | Passengers: " + currentPassengers + "/8";
    }
}