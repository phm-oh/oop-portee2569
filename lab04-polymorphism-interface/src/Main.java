import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Upcasting: store mixed Beverage and Bakery objects in a single ArrayList<MenuItem>
        ArrayList<MenuItem> orderList = new ArrayList<>();
        orderList.add(new Beverage("B001", "Iced Matcha Latte", 80.00, 2, "L", true));
        orderList.add(new Beverage("B002", "Hot Cappuccino", 65.00, 1, "M", false));
        orderList.add(new Bakery("K001", "Butter Croissant", 55.00, 2, true));
        orderList.add(new Bakery("K002", "Blueberry Cheesecake", 95.00, 1, false));

        double promoDiscountPercent = 20.0;
        double totalBeforeDiscount = 0.0;
        double totalAfterDiscount = 0.0;

        System.out.println("=========================================================================");
        System.out.println("             COFFEE POS - POLYMORPHIC ORDER SUMMARY (LAB 04)             ");
        System.out.printf("             Applied Promo: %.1f%% (Bakery capped at 15.0%%)               %n",
                promoDiscountPercent);
        System.out.println("=========================================================================");
        System.out.printf("%-6s | %-20s | %-18s | %3s | %9s%n",
                "ID", "Item Name", "Details", "Qty", "Subtotal");
        System.out.println("-------------------------------------------------------------------------");

        // Dynamic Dispatch: JVM resolves each overridden method at runtime without instanceof
        for (MenuItem item : orderList) {
            item.displayInfo();
            double subtotal = item.calculateSubtotal();
            double discounted = item.applyDiscount(promoDiscountPercent);
            System.out.printf("       -> Prep Note      : %s%n", item.getPreparationNote());
            System.out.printf("       -> After Discount : %.2f THB%n", discounted);
            System.out.println("-------------------------------------------------------------------------");

            totalBeforeDiscount += subtotal;
            totalAfterDiscount += discounted;
        }

        System.out.printf("%-53s %13.2f THB%n", "SUBTOTAL (BEFORE DISCOUNT):", totalBeforeDiscount);
        System.out.printf("%-53s %13.2f THB%n", "NET TOTAL (AFTER DISCOUNT):", totalAfterDiscount);
        System.out.printf("%-53s %13.2f THB%n", "YOU SAVED:", totalBeforeDiscount - totalAfterDiscount);
        System.out.println("=========================================================================");
    }
}
