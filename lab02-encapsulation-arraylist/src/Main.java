public class Main {
    public static void main(String[] args) {
        OrderManager orderManager = new OrderManager();

        // 1. Add valid items to the order
        MenuItem americano = new MenuItem("B001", "Iced Americano", 65.00);
        MenuItem latte = new MenuItem("B002", "Matcha Latte", "Beverage", 85.00, 2);
        MenuItem croissant = new MenuItem("K001", "Butter Croissant", "Bakery", 55.00, 3);
        MenuItem brownie = new MenuItem("K002", "Chocolate Brownie", "Bakery", 70.00, 1);

        orderManager.addItem(americano);
        orderManager.addItem(latte);
        orderManager.addItem(croissant);
        orderManager.addItem(brownie);

        System.out.println("--- Initial Order ---");
        orderManager.printOrderSummary();

        // 2. Search and update an item via encapsulation
        System.out.println("\n--- Searching for Item B001 ---");
        MenuItem found = orderManager.findById("B001");
        if (found != null) {
            System.out.println("Found: " + found.getName() + " (Current Qty: " + found.getQuantity() + ")");
            found.setQuantity(2);
            System.out.println("Updated Qty of B001 to " + found.getQuantity());
        }

        // 3. Remove an item by ID
        System.out.println("\n--- Removing Item K002 ---");
        boolean removed = orderManager.removeById("K002");
        System.out.println("Removed K002? " + removed);

        System.out.println("\n--- Updated Order After Search & Remove ---");
        orderManager.printOrderSummary();

        // 4. Test Encapsulation Validation (Invalid Setter & Constructor Inputs)
        System.out.println("\n--- Testing Encapsulation Validation ---");

        try {
            System.out.println("Test 1: Setting negative price (-50.0) on B001...");
            americano.setPrice(-50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            System.out.println("Test 2: Setting zero quantity (0) on B002...");
            latte.setQuantity(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            System.out.println("Test 3: Setting blank name (\"   \") on K001...");
            croissant.setName("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            System.out.println("Test 4: Creating MenuItem with negative quantity (-2) via constructor...");
            new MenuItem("B099", "Espresso", "Beverage", 50.0, -2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
