import java.util.InputMismatchException;
import java.util.Scanner;

enum CustomerCategory {
    DOMESTIC,
    COMMERCIAL
}

class InvalidUnitsException extends Exception {
    InvalidUnitsException(String message) {
        super(message);
    }
}

interface ElectricityBill {
    double calculateBill(int units);
    CustomerCategory getCategory();
}

class Domestic implements ElectricityBill {
    @Override
    public CustomerCategory getCategory() {
        return CustomerCategory.DOMESTIC;
    }

    @Override
    public double calculateBill(int units) {
        if (units <= 100) {
            return units * 3.0;
        } else if (units <= 300) {
            return 100 * 3.0 + (units - 100) * 5.0;
        } else {
            return 100 * 3.0 + 200 * 5.0 + (units - 300) * 7.0;
        }
    }
}

class Commercial implements ElectricityBill {
    @Override
    public CustomerCategory getCategory() {
        return CustomerCategory.COMMERCIAL;
    }

    @Override
    public double calculateBill(int units) {
        if (units <= 100) {
            return units * 6.0;
        } else {
            return 100 * 6.0 + (units - 100) * 8.0;
        }
    }
}

public class Exp07_ElectricityBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter customer name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Customer name cannot be empty.");
            }

            System.out.println("Select Customer Category:");
            System.out.println("1. " + CustomerCategory.DOMESTIC);
            System.out.println("2. " + CustomerCategory.COMMERCIAL);
            System.out.print("Enter choice (1 or 2): ");
            int type = sc.nextInt();

            System.out.print("Enter electricity units consumed: ");
            int units = sc.nextInt();

            if (units < 0) {
                throw new InvalidUnitsException("Units cannot be negative.");
            }

            ElectricityBill bill;
            if (type == 1) {
                bill = new Domestic();
            } else if (type == 2) {
                bill = new Commercial();
            } else {
                throw new IllegalArgumentException("Invalid customer category selected.");
            }

            double totalAmount = bill.calculateBill(units);

            System.out.println("\n=== Electricity Bill ===");
            System.out.println("Customer Name : " + name);
            System.out.println("Category      : " + bill.getCategory());
            System.out.println("Units Used    : " + units);
            System.out.printf("Total Bill    : Rs. %.2f%n", totalAmount);

        } catch (InvalidUnitsException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integer values for category and units.");
        } finally {
            sc.close();
        }
    }
}
