public class MenuItem {
    private String itemId;
    private String name;
    private String category;
    private double price;
    private int quantity;

    public MenuItem(String itemId, String name, double price) {
        this(itemId, name, "Beverage", price, 1);
    }

    public MenuItem(String itemId, String name, String category, double price, int quantity) {
        setItemId(itemId);
        setName(name);
        setCategory(category);
        setPrice(price);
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be null or blank.");
        }
        this.category = category.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.price = price;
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
        return price * quantity;
    }

    public void displayInfo() {
        System.out.printf("%-6s | %-20s | %-10s | %9.2f | %3d | %9.2f%n",
                itemId, name, category, price, quantity, calculateSubtotal());
    }
}
