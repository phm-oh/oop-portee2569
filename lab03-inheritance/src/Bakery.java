public class Bakery extends MenuItem {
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
    public void displayInfo() {
        String serveOption = isWarmedUp ? "Warmed" : "Room Temp";
        System.out.printf("%-6s | %-20s | %-18s | %9.2f | %3d | %9.2f%n",
                getItemId(), getName(), serveOption, getBasePrice(), getQuantity(), calculateSubtotal());
    }
}
