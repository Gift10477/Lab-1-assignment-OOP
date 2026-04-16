
public class Main {
    public static void main(String[] args) {

        System.out.println("SEDAN Demonstration");

        Sedan sedan = new Sedan(
                "Toyota", "Corolla", 2023, "Silver",
                55.0, "SD-2023", 4, true
        );


        System.out.println("\n--- Method Overriding ---");
        System.out.println("Overriding abstract methods from Vehicle:\n");
        sedan.startEngine();                        // from Automobile interface
        sedan.accelerate(30);                       // overrides Vehicle.accelerate()
        sedan.stop();                               // overrides Vehicle.stop()
        sedan.gas(10);                              // overrides Vehicle.gas()
        sedan.honk();                               // from Automobile interface
        System.out.println("Type    : " + sedan.getVehicleType());
        System.out.println("Fuel    : " + sedan.getFuelType());
        System.out.println("Seats   : " + sedan.getPassengerCapacity());
        sedan.displayInfo(sedan.getMake(), sedan.getModel(),
                sedan.getYear(), sedan.getFuelLevel(),
                sedan.getFuelCapacity());


        System.out.println("\n--- Method Overloading (accelerate) ---");

        System.out.println("\n1. accelerate()  — no parameters:");
        sedan.accelerate();

        System.out.println("\n2. accelerate(double)  — one parameter:");
        sedan.accelerate(20.0);

        System.out.println("\n3. accelerate(double, int)  — amount + gear:");
        sedan.accelerate(15.0, 3);

        System.out.println("\n4. accelerate(double, boolean)  — amount + turbo:");
        sedan.accelerate(25.0, true);

        System.out.println("\n--- Final Sedan State ---");
        System.out.println(sedan);


        System.out.println("Other Vehicles Classes");

        Motorcycle moto = new Motorcycle("Yamaha","MT-07",2022,"Black",14.0,"MC-001",false);
        moto.startEngine();
        moto.accelerate(40);
        moto.stop();
        System.out.println(moto);

        LuxuryBus lb = new LuxuryBus("Volvo","9700",2023,"White",300.0,"LB-001","Route 1",true,true);
        lb.startEngine();
        lb.accelerate(60);
        lb.boardPassenger();
        System.out.println(lb);

        SchoolBus sb = new SchoolBus("Ford","E450",2021,"Yellow",150.0,"SB-001","Route 5","Greenwood High");
        sb.startEngine();
        sb.addStudent();
        sb.addStudent();
        sb.accelerate(30);
        sb.stop();
        System.out.println(sb);

        SportsCar sc = new SportsCar("Ferrari","F40",2022,"Red",80.0,"SC-001",320,true);
        sc.startEngine();
        sc.accelerate(100);
        System.out.println(sc);
    }
}