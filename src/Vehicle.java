// a. Abstract class Vehicle
public abstract class Vehicle {

    private String make;
    private String model;
    private int    year;
    private String color;
    private double fuelCapacity;
    private String licensePlate;
    protected double currentSpeed;
    protected double fuelLevel;

    public Vehicle(String make, String model, int year,
                   String color, double fuelCapacity, String licensePlate) {
        this.make         = make;
        this.model        = model;
        this.year         = year;
        this.color        = color;
        this.fuelCapacity = fuelCapacity;
        this.licensePlate = licensePlate;
        this.currentSpeed = 0;
        this.fuelLevel    = fuelCapacity;
    }

    // Abstract methods
    public abstract void accelerate(double amount);
    public abstract void stop();
    public abstract void gas(double liters);

    // Getters
    public String getMake()         { return make; }
    public String getModel()        { return model; }
    public int    getYear()         { return year; }
    public String getColor()        { return color; }
    public double getFuelCapacity() { return fuelCapacity; }
    public double getFuelLevel()    { return fuelLevel; }
    public double getCurrentSpeed() { return currentSpeed; }
    public String getLicensePlate() { return licensePlate; }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " | " + year + " " + color + " " + make + " " + model
                + " | Plate: " + licensePlate
                + " | Speed: " + currentSpeed + " km/h"
                + " | Fuel: "  + String.format("%.1f", fuelLevel) + "L";
    }
}