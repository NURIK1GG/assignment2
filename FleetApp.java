import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FleetApp {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private static final int CURRENT_YEAR = 2025;

    public static void main(String[] args) {
        FleetApp app = new FleetApp();

        Servicable s = new Car("DemoCar", 2024, 25000, 4);
        s.performService();

        app.run();
    }

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    printAllVehicles();
                    break;
                case 2:
                    addCar();
                    break;
                case 3:
                    addBus();
                    break;
                case 4:
                    showTotalInsurance();
                    break;
                case 5:
                    showOlderVehicles();
                    break;
                case 6:
                    performServiceAll();
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting Fleet Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("=== Fleet Management System ===");
        System.out.println("1. Print all vehicles");
        System.out.println("2. Add new car");
        System.out.println("3. Add new bus");
        System.out.println("4. Show total yearly insurance fees");
        System.out.println("5. Show vehicles older than N years");
        System.out.println("6. Perform service for all vehicles");
        System.out.println("7. Quit");
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet.");
        } else {
            for (Vehicle v : vehicles) {
                System.out.println(v);
            }
        }
    }

    private void addCar() {
        try {
            System.out.print("Enter Model: ");
            String model = scanner.nextLine();

            System.out.print("Enter Year: ");
            int year = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Base Price: ");
            double price = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter Number of Doors: ");
            int doors = Integer.parseInt(scanner.nextLine());

            vehicles.add(new Car(model, year, price, doors));
            System.out.println("Car added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addBus() {
        try {
            System.out.print("Enter Model: ");
            String model = scanner.nextLine();

            System.out.print("Enter Year: ");
            int year = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Base Price: ");
            double price = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter Passenger Capacity: ");
            int capacity = Integer.parseInt(scanner.nextLine());

            vehicles.add(new Bus(model, year, price, capacity));
            System.out.println("Bus added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showTotalInsurance() {
        double total = 0;
        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.printf("Total Yearly Insurance Fees: $%.2f%n", total);
    }

    private void showOlderVehicles() {
        try {
            System.out.print("Enter age limit (N years): ");
            int n = Integer.parseInt(scanner.nextLine());

            boolean found = false;
            for (Vehicle v : vehicles) {
                if (v.getAge(CURRENT_YEAR) > n) {
                    System.out.println(v);
                    found = true;
                }
            }
            if (!found) System.out.println("No vehicles found older than " + n + " years.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private void performServiceAll() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles to service.");
            return;
        }

        System.out.println("Performing service on fleet...");
        for (Vehicle v : vehicles) {
            System.out.print(v.getModel() + ": ");
            v.performService();
        }
    }
}