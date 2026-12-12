public class Bakery extends MenuItem {
    private static final double MAX_BAKERY_DISCOUNT = 15.0;
    private boolean isWarmedUp;

    public Bakery(String itemId, String name, double basePrice, int quantity, boolean isWarmedUp) {
        super(itemId, name, basePrice, quantity);
        this.isWarmedUp = isWarmedUp;
    }

    public boolean isWarmedUp() {
        return isWarmedUp;
    }

    public void setWarmedUp(boolean warmedUp) {
        isWarmedUp = warmedUp;
    }

    @Override
    public String getDetails() {
        return isWarmedUp ? "Warmed" : "Room Temp";
    }

    @Override
    public String getPreparationNote() {
        if (isWarmedUp) {
            return "Warm in oven for 45 seconds before serving";
        }
        return "Serve fresh at room temperature";
    }

    @Override
    public double applyDiscount(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100.");
        }
        double effectiveDiscount = Math.min(discountPercent, MAX_BAKERY_DISCOUNT);
        return calculateSubtotal() * (1.0 - (effectiveDiscount / 100.0));
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-6s | %-20s | %-18s | %3d | %9.2f%n",
                getItemId(), getName(), getDetails(), getQuantity(), calculateSubtotal());
    }
}
