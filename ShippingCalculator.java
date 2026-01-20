import java.util.Scanner;

public class ShippingCalculator {

    // Constants for Bangkok and surrounding areas
    private static final double BKK_WEIGHT_0_1 = 40;
    private static final double BKK_WEIGHT_1_3 = 60;
    private static final double BKK_WEIGHT_3_5 = 80;
    private static final double BKK_WEIGHT_OVER_5 = 100;

    // Constants for provincial areas
    private static final double PROV_WEIGHT_0_1 = 60;
    private static final double PROV_WEIGHT_1_3 = 90;
    private static final double PROV_WEIGHT_3_5 = 120;
    private static final double PROV_WEIGHT_OVER_5 = 150;

    // Additional service constants
    private static final double EXPRESS_FEE = 30;
    private static final double VIP_DISCOUNT = 0.20;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input weight
        System.out.print("Enter package weight (kg): ");
        double weight = scanner.nextDouble();

        // Input destination
        System.out.println("Select destination:");
        System.out.println("1. Bangkok and surrounding areas");
        System.out.println("2. Provincial areas");
        System.out.print("Enter choice (1 or 2): ");
        int destination = scanner.nextInt();

        // Input express service
        System.out.print("Express service? (y/n): ");
        String expressInput = scanner.next();
        boolean isExpress = expressInput.equalsIgnoreCase("y");

        // Input VIP membership
        System.out.print("VIP member? (y/n): ");
        String vipInput = scanner.next();
        boolean isVip = vipInput.equalsIgnoreCase("y");

        // Calculate shipping cost
        double shippingCost = calculateShippingCost(weight, destination, isExpress, isVip);

        // Display result
        System.out.println("\n========== Shipping Details ==========");
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.println("Destination: " + (destination == 1 ? "Bangkok and surrounding areas" : "Provincial areas"));
        System.out.println("Express service: " + (isExpress ? "Yes" : "No"));
        System.out.println("VIP member: " + (isVip ? "Yes" : "No"));
        System.out.println("=======================================");
        System.out.printf("Total shipping cost: %.2f Baht%n", shippingCost);

        scanner.close();
    }

    public static double calculateShippingCost(double weight, int destination, boolean isExpress, boolean isVip) {
        double baseCost;

        // Calculate base cost based on destination and weight
        if (destination == 1) {
            // Bangkok and surrounding areas
            baseCost = calculateBangkokRate(weight);
        } else {
            // Provincial areas
            baseCost = calculateProvincialRate(weight);
        }

        // Add express fee if applicable
        if (isExpress) {
            baseCost += EXPRESS_FEE;
        }

        // Apply VIP discount if applicable
        if (isVip) {
            baseCost = baseCost * (1 - VIP_DISCOUNT);
        }

        return baseCost;
    }

    private static double calculateBangkokRate(double weight) {
        if (weight <= 1) {
            return BKK_WEIGHT_0_1;
        } else if (weight <= 3) {
            return BKK_WEIGHT_1_3;
        } else if (weight <= 5) {
            return BKK_WEIGHT_3_5;
        } else {
            return BKK_WEIGHT_OVER_5;
        }
    }

    private static double calculateProvincialRate(double weight) {
        if (weight <= 1) {
            return PROV_WEIGHT_0_1;
        } else if (weight <= 3) {
            return PROV_WEIGHT_1_3;
        } else if (weight <= 5) {
            return PROV_WEIGHT_3_5;
        } else {
            return PROV_WEIGHT_OVER_5;
        }
    }
}
