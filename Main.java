package warehouse;

public class Main {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse("Central Warehouse");
        AlertService alertService = new AlertService();
        warehouse.registerObserver(alertService);

        // Add product
        Product laptop = new Product("P101", "Laptop", 0, 5);
        warehouse.addProduct(laptop);

        // Receive shipment
        warehouse.receiveShipment("P101", 10);

        // Fulfill some orders
        warehouse.fulfillOrder("P101", 6); // Should trigger alert (4 left)

        warehouse.displayInventory();
    }
}

