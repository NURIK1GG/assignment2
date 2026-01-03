public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        return (getBasePrice() * 0.03) + (passengerCapacity * 50);
    }

    @Override
    public void performService() {
        System.out.println("Bus Service: Checking air brakes, inspecting hydraulic doors, and cleaning interior.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 25000;
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: Bus | Capacity: " + passengerCapacity + " ppl";
    }
}