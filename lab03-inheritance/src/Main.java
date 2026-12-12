public class Main {
    public static void main(String[] args) {
        Beverage espressoHot = new Beverage("B001", "Espresso", 55.00, 1, "S", false);
        Beverage latteIcedL = new Beverage("B002", "Caramel Latte", 75.00, 2, "L", true);
        Bakery croissant = new Bakery("K001", "Butter Croissant", 55.00, 2, true);
        Bakery cheesecake = new Bakery("K002", "Blueberry Cheesecake", 95.00, 1, false);

        System.out.println("================================================================================");
        System.out.println("                    COFFEE POS - ORDER SUMMARY (LAB 03)                         ");
        System.out.println("================================================================================");
        System.out.printf("%-6s | %-20s | %-18s | %9s | %3s | %9s%n",
                "ID", "Item Name", "Details", "Base", "Qty", "Subtotal");
        System.out.println("--------------------------------------------------------------------------------");

        espressoHot.displayInfo();
        latteIcedL.displayInfo();
        croissant.displayInfo();
        cheesecake.displayInfo();

        double grandTotal = espressoHot.calculateSubtotal()
                + latteIcedL.calculateSubtotal()
                + croissant.calculateSubtotal()
                + cheesecake.calculateSubtotal();

        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-65s %10.2f THB%n", "GRAND TOTAL:", grandTotal);
        System.out.println("================================================================================");
    }
}
