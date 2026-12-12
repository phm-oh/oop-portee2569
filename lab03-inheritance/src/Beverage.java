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
    public void displayInfo() {
        String tempLabel = isIced ? "Iced" : "Hot";
        String details = "Size " + size + " / " + tempLabel;
        System.out.printf("%-6s | %-20s | %-18s | %9.2f | %3d | %9.2f%n",
                getItemId(), getName(), details, getBasePrice(), getQuantity(), calculateSubtotal());
    }
}
