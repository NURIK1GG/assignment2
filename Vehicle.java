public abstract class Vehicle implements Servicable {
    protected int id;
    private static int idGen = 1;
    protected String model;
    protected int year;
    protected double basePrice;

    protected Vehicle(String model, int year, double basePrice) {
        this.id = idGen++;
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model cannot be null or empty.");
        }
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2050) {
            throw new IllegalArgumentException("Year must be a reasonable value (1886-2050).");
        }
        this.year = year;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Base price must be greater than 0.");
        }
        this.basePrice = basePrice;
    }

    public int getAge(int currentYear) {
        return currentYear - this.year;
    }

    public abstract double calculateInsuranceFee();

    @Override
    public String toString() {
        return String.format("ID: %d | Model: %s | Year: %d | Base Price: $%.2f",
                id, model, year, basePrice);
    }
}