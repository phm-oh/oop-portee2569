public class MenuItem {
    String itemId;
    String name;
    String category;
    double price;
    int quantity;

    // 1. Default constructor
    public MenuItem() {
        this("M000", "Unknown Item", "General", 0.0, 1);
    }

    // 2. 3-argument constructor chaining to the 5-argument constructor
    public MenuItem(String itemId, String name, double price) {
        this(itemId, name, "Beverage", price, 1);
    }

    // 3. Full 5-argument constructor
    public MenuItem(String itemId, String name, String category, double price, int quantity) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateSubtotal() {
        return price * quantity;
    }

    public void displayInfo() {
        System.out.printf("%-6s | %-20s | %-10s | %9.2f | %3d | %9.2f%n",
                itemId, name, category, price, quantity, calculateSubtotal());
    }
}
