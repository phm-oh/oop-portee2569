public class Beverage extends MenuItem {
    private String size;
    private boolean isIced;

    public Beverage(String itemId, String name, double basePrice, int quantity, String size, boolean isIced) {
        super(itemId, name, basePrice, quantity);
        setSize(size);
        this.isIced = isIced;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if (size == null || (!size.equalsIgnoreCase("S")
                && !size.equalsIgnoreCase("M")
                && !size.equalsIgnoreCase("L"))) {
            throw new IllegalArgumentException("Size must be S, M, or L.");
        }
        this.size = size.toUpperCase();
    }

    public boolean isIced() {
        return isIced;
    }

    public void setIced(boolean iced) {
        isIced = iced;
    }

    @Override
    public double calculateSubtotal() {
        double unitPrice = getBasePrice();
        if (size.equalsIgnoreCase("L")) {
            unitPrice += 10.0;
        }
        if (isIced) {
            unitPrice += 5.0;
        }
        return unitPrice * getQuantity();
    }

    @Override
    public String getDetails() {
        return "Size " + size + " / " + (isIced ? "Iced" : "Hot");
    }

    @Override
    public String getPreparationNote() {
        if (isIced) {
            return "Brew espresso & pour over ice [Size " + size + "]";
        }
        return "Brew espresso & steam milk [Size " + size + "]";
    }

    @Override
    public double applyDiscount(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100.");
        }
        return calculateSubtotal() * (1.0 - (discountPercent / 100.0));
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-6s | %-20s | %-18s | %3d | %9.2f%n",
                getItemId(), getName(), getDetails(), getQuantity(), calculateSubtotal());
    }
}
