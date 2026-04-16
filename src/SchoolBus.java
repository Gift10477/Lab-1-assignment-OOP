
public class SchoolBus extends Bus {

    private String schoolName;
    private int    studentCount;

    public SchoolBus(String make, String model, int year,
                     String color, double fuelCapacity,
                     String licensePlate, String routeNumber,
                     String schoolName) {
        super(make, model, year, color, fuelCapacity, licensePlate, routeNumber);
        this.schoolName   = schoolName;
        this.studentCount = 0;
    }

    @Override
    public void accelerate(double amount) {
        currentSpeed += amount;
        System.out.println("School Bus speed: " + currentSpeed + " km/h (students on board!)");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("School Bus stopped. Safe drop-off for " + schoolName);
    }

    @Override
    public void gas(double liters) {
        fuelLevel += liters;
        System.out.println("School Bus refuelled: " + fuelLevel + "L");
    }

    @Override
    public void startEngine() {
        System.out.println("School Bus for " + schoolName + " is ready!");
    }

    @Override
    public void honk() {
        System.out.println("School Bus: Toot toot!");
    }

    public void addStudent() {
        studentCount++;
        System.out.println("Student boarded. Students: " + studentCount);
    }

    @Override
    public String toString() {
        return super.toString()
                + " | School: "   + schoolName
                + " | Students: " + studentCount;
    }
}