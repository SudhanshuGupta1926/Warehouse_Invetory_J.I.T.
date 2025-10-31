package warehouse;

public class Product {
    private final String id;
    private String name;
    private int quantity;
    private int reorderThreshold;

    public Product(String id, String name, int quantity, int reorderThreshold) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.reorderThreshold = reorderThreshold;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public int getReorderThreshold() { return reorderThreshold; }

    public void setName(String name) { this.name = name; }
    public void setReorderThreshold(int reorderThreshold) { this.reorderThreshold = reorderThreshold; }

    public void increaseStock(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Shipment quantity must be positive.");
        this.quantity += amount;
    }

    public void decreaseStock(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Order quantity must be positive.");
        if (amount > quantity) throw new IllegalArgumentException("Insufficient stock for " + name);
        this.quantity -= amount;
    }

    @Override
    public String toString() {
        return String.format("%s (ID: %s) - Qty: %d, Threshold: %d", name, id, quantity, reorderThreshold);
    }
}
