package s25593.warehousemanagement.storage.inventory;

public class AlertLowInventory {

    public void checkThreshold(String productID, int quantity, int threshold) {
        if (quantity < threshold) {
            System.out.println("[AlertLowInventory] WARNING: Product ID '" + productID + "' is below threshold! Qty: " + quantity + ", Threshold: " + threshold);
        } else {
            System.out.println("[AlertLowInventory] Product ID '" + productID + "' is above threshold. No alert needed.");
        }
    }

    public void triggerAlert(String productID) {
        System.out.println("[AlertLowInventory] ALERT TRIGGERED for product ID: " + productID + ". Reorder required.");
    }

    public void notifyWarehouseManager(String productID) {
        System.out.println("[AlertLowInventory] Warehouse manager notified about low stock for product ID: " + productID);
    }

    public void listLowStockItems() {
        System.out.println("[AlertLowInventory] Listing all items currently below minimum stock threshold.");
    }

    public void logAlert(String productID) {
        System.out.println("[AlertLowInventory] LOG: Low inventory alert recorded for product ID: " + productID);
    }
}
