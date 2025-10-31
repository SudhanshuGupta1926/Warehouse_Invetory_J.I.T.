package warehouse;

import java.util.HashMap;
import java.util.Map;

public class Warehouse {
    private final String warehouseName;
    private final Map<String, Product> inventory;
    private StockObserver observer;

    public Warehouse(String warehouseName) {
        this.warehouseName = warehouseName;
        this.inventory = new HashMap<>();
    }

    public void registerObserver(StockObserver observer) {
        this.observer = observer;
    }

    public void addProduct(Product product) {
        if (inventory.containsKey(product.getId())) {
            System.out.println("Product already exists with ID: " + product.getId());
            return;
        }
        inventory.put(product.getId(), product);
        System.out.println("✅ Added product: " + product);
    }

    public void receiveShipment(String productId, int quantity) {
        Product product = inventory.get(productId);
        if (product == null) {
            System.out.println("❌ Product not found: " + productId);
            return;
        }
        product.increaseStock(quantity);
        System.out.println("📦 Shipment received for " + product.getName() + ": +" + quantity);
    }

    public void fulfillOrder(String productId, int quantity) {
        Product product = inventory.get(productId);
        if (product == null) {
            System.out.println("❌ Product not found: " + productId);
            return;
        }
        try {
            product.decreaseStock(quantity);
            System.out.println("🛒 Order fulfilled for " + product.getName() + ": -" + quantity);

            if (product.getQuantity() < product.getReorderThreshold() && observer != null) {
                observer.onLowStock(product);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    public void displayInventory() {
        System.out.println("\n=== Inventory of " + warehouseName + " ===");
        inventory.values().forEach(System.out::println);
    }
}

