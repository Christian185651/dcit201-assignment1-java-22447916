public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 5.0, "Madina to Circle"),

            new Taxi("GT-5678-24", 10.0, true),

            new IntercityBus("AS-4321-24", 45, 20.0, "STC"),

            new VipBus("GW-9876-24", 50, 30.0, "VIP Transport", true)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                              vehicle.calculateFare(20));

            System.out.println();
        }
    }
}