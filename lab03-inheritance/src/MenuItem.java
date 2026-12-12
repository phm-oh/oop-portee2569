public class MenuItem {
    private String itemId;
    private String name;
    private double basePrice;
    private int quantity;

    public MenuItem(String itemId, String name, double basePrice, int quantity) {
        setItemId(itemId);
        setName(name);
        setBasePrice(basePrice);
        setQuantity(quantity);
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("Item ID cannot be null or blank.");
        }
        this.itemId = itemId.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Item name cannot be null or blank.");
        }
        this.name = name.trim();
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Base price cannot be negative: " + basePrice);
        }
        this.basePrice = basePrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0: " + quantity);
        }
        this.quantity = quantity;
    }

    public double calculateSubtotal() {
        return basePrice * quantity;
    }

    public void displayInfo() {
        System.out.printf("%-6s | %-20s | %-18s | %9.2f | %3d | %9.2f%n",
                itemId, name, "Standard", basePrice, quantity, calculateSubtotal());
    }
}
