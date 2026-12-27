//name: Nelson Owusu Duodu   Student ID: 22456072   Question 2

class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-56", 15, 5.0, "Haatso-Madina"),
                new Taxi("GR-5678-90", 15.0, true),
                new IntercityBus("GE-1234-89", 30, 25.0, "InterBus"),
                new VipBus("GE-3874-98", 25,30.0, "VIP Bus", true)
        };

        for (Vehicle v: vehicles) {
            System.out.println("Details: " + v.getDetails());
            System.out.println("Fare for 20KM GHS " + v.calculateFare(20.0));
        }
    }
}