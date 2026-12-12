import java.util.ArrayList;

public class OrderManager {
    private ArrayList<MenuItem> items;

    public OrderManager() {
        this.items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add a null MenuItem to the order.");
        }
        items.add(item);
    }

    public MenuItem findById(String itemId) {
        if (itemId == null || itemId.isBlank()) {
            return null;
        }
        for (MenuItem item : items) {
            if (item.getItemId().equalsIgnoreCase(itemId.trim())) {
                return item;
            }
        }
        return null;
    }

    public boolean removeById(String itemId) {
        MenuItem target = findById(itemId);
        if (target != null) {
            return items.remove(target);
        }
        return false;
    }

    public double calculateGrandTotal() {
        double total = 0.0;
        for (MenuItem item : items) {
            total += item.calculateSubtotal();
        }
        return total;
    }

    public void printOrderSummary() {
        System.out.println("========================================================================");
        System.out.println("                   COFFEE POS - ORDER SUMMARY (LAB 02)                  ");
        System.out.println("========================================================================");
        System.out.printf("%-6s | %-20s | %-10s | %9s | %3s | %9s%n",
                "ID", "Item Name", "Category", "Price", "Qty", "Subtotal");
        System.out.println("------------------------------------------------------------------------");

        if (items.isEmpty()) {
            System.out.println("  (No items in current order)");
        } else {
            for (MenuItem item : items) {
                item.displayInfo();
            }
        }

        System.out.println("------------------------------------------------------------------------");
        System.out.printf("%-57s %10.2f THB%n", "GRAND TOTAL:", calculateGrandTotal());
        System.out.println("========================================================================");
    }
}
