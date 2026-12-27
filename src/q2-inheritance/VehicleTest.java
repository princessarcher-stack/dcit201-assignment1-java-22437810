// Name: Princess Archer | ID: 22437810 | Q2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
                new Taxi("GW-5511-24", 10.0, true),
                new IntercityBus("AS-900-24", 45, 30.0, "STC"),
                new VipBus("GT-777-24", 40, 35.0, "VIP Jeoun", true)
        };

        for (Vehicle v : fleet) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(20));
        }
    }
}