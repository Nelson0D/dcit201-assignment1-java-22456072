//name: Nelson Owusu Duodu   Student ID: 22456072   Question 2

public class Taxi extends Vehicle{
    private boolean airConditioned;

    Taxi(String reg, double baseFare, boolean airConditioned) {
       super(reg, 4, baseFare);
       this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.2;
        }
        return fare;
    }

    @Override
    public  String getDetails() {
        return super.getDetails() + " | Has A/C: " + airConditioned;
    }

    @Override
    public String getRegistrationNumber() {
        return "test";
    }
}
