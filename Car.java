public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        double fee = getBasePrice() * 0.02;
        if (getAge(2025) > 10) {
            fee += 100;
        }
        return fee;
    }

    @Override
    public void performService() {
        System.out.println("Car Service: Changing oil, checking tire pressure, and replacing filters.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: Car | Doors: " + numberOfDoors;
    }
}