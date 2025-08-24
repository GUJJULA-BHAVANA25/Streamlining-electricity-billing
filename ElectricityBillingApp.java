import java.util.Scanner;

// Base class for electricity bill
abstract class ElectricityBillingSystem {
    protected String customerName;
    protected int unitsConsumed;
    protected double ratePerUnit;

    public ElectricityBillingSystem(String customerName, int unitsConsumed, double ratePerUnit) {
        this.customerName = customerName;
        this.unitsConsumed = unitsConsumed;
        this.ratePerUnit = ratePerUnit;
    }

    public abstract double calculateBill();

    public void displayBill() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Rate Per Unit: Rs." + ratePerUnit);
        System.out.println("Total Bill: Rs." + calculateBill());
    }
}

// Subclass for commercial customers
class CommercialElectricityBillingSystem extends ElectricityBillingSystem {
    private double commercialRateDiscount;

    public CommercialElectricityBillingSystem(String customerName, int unitsConsumed, double ratePerUnit,
            double commercialRateDiscount) {
        super(customerName, unitsConsumed, ratePerUnit);
        this.commercialRateDiscount = commercialRateDiscount;
    }

    @Override
    public double calculateBill() {
        return unitsConsumed * (ratePerUnit - commercialRateDiscount);
    }
}

// Subclass for residential customers
class ResidentialElectricityBillingSystem extends ElectricityBillingSystem {
    private int subsidyUnits;

    public ResidentialElectricityBillingSystem(String customerName, int unitsConsumed, double ratePerUnit,
            int subsidyUnits) {
        super(customerName, unitsConsumed, ratePerUnit);
        this.subsidyUnits = subsidyUnits;
    }

    @Override
    public double calculateBill() {
        if (unitsConsumed <= subsidyUnits) {
            return 0.0; // No bill for the subsidized units
        } else {
            return (unitsConsumed - subsidyUnits) * ratePerUnit;
        }
    }
}

public class ElectricityBillingApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input customer details
        System.out.print("Enter Customer Name: ");
        String customerName = scanner.nextLine();
        System.out.print("Enter Units Consumed: ");
        int unitsConsumed = scanner.nextInt();
        System.out.print("Enter Rate Per Unit: Rs.");
        double ratePerUnit = scanner.nextDouble();
        System.out.print("Enter Customer Type (1 for Commercial, 2 for Residential): ");
        int customerType = scanner.nextInt();

        // Conditional creation of customer billing system
        ElectricityBillingSystem billingSystem;
        if (customerType == 1) {
            System.out.print("Enter Commercial Rate Discount: Rs.");
            double discount = scanner.nextDouble();
            billingSystem = new CommercialElectricityBillingSystem(customerName, unitsConsumed, ratePerUnit, discount);
        } else {
            System.out.print("Enter Subsidy Units for Residential: ");
            int subsidyUnits = scanner.nextInt();
            billingSystem = new ResidentialElectricityBillingSystem(customerName, unitsConsumed, ratePerUnit,
                    subsidyUnits);
        }

        // Display bill
        System.out.println("\nCustomer Bill:");
        billingSystem.displayBill();

        scanner.close();
    }
}