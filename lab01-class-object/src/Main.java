public class Main {
    public static void main(String[] args) {
        // Test all 3 overloaded constructors
        MenuItem item1 = new MenuItem();
        MenuItem item2 = new MenuItem("B001", "Iced Americano", 65.00);
        MenuItem item3 = new MenuItem("B002", "Caramel Macchiato", "Beverage", 85.00, 2);
        MenuItem item4 = new MenuItem("K001", "Butter Croissant", "Bakery", 55.00, 3);

        MenuItem[] orderItems = { item1, item2, item3, item4 };

        System.out.println("========================================================================");
        System.out.println("                       COFFEE POS - RECEIPT (LAB 01)                    ");
        System.out.println("========================================================================");
        System.out.printf("%-6s | %-20s | %-10s | %9s | %3s | %9s%n",
                "ID", "Item Name", "Category", "Price", "Qty", "Subtotal");
        System.out.println("------------------------------------------------------------------------");

        double grandTotal = 0.0;
        for (MenuItem item : orderItems) {
            item.displayInfo();
            grandTotal += item.calculateSubtotal();
        }

        System.out.println("------------------------------------------------------------------------");
        System.out.printf("%-57s %10.2f THB%n", "GRAND TOTAL:", grandTotal);
        System.out.println("========================================================================");
    }
}
