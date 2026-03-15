package s25593.warehousemanagement.storage.inventory;

public class CheckInventory {

    public void checkStockLevel(String productID, int quantity, int minThreshold) {
        if (quantity < minThreshold) {
            System.out.println("[CheckInventory] ALERT: Product ID '" + productID + "' is below minimum threshold. Current: " + quantity + ", Min: " + minThreshold);
        } else {
            System.out.println("[CheckInventory] Product ID '" + productID + "' stock is sufficient. Current: " + quantity);
        }
    }

    public void displayInventoryStatus(String productID) {
        System.out.println("[CheckInventory] Displaying inventory status for product ID: " + productID);
    }

    public void listAllInventory() {
        System.out.println("[CheckInventory] Listing all inventory records in the warehouse.");
    }

    public void validateProductExists(String productID) {
        if (productID != null && !productID.trim().isEmpty()) {
            System.out.println("[CheckInventory] Product ID '" + productID + "' exists in inventory.");
        } else {
            System.out.println("[CheckInventory] ERROR: Product ID not found in inventory.");
        }
    }

    public void generateInventorySnapshot() {
        System.out.println("[CheckInventory] Generating current inventory snapshot.");
    }
}
