// Name: Nana Kojo Sika Adu | Student ID: 22443617 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.00, true),
            new IntercityBus("AS-2468-22", 45, 20.00, "STC"),
            new VipBus("GW-1357-25", 30, 20.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
        }
    }
}