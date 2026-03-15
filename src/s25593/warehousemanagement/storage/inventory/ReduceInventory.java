package s25593.warehousemanagement.storage.inventory;

public class ReduceInventory {

    public void validateReductionRequest(String productID, int quantity, int currentStock) {
        if (quantity > 0 && quantity <= currentStock) {
            System.out.println("[ReduceInventory] Reduction request valid for product ID '" + productID + "'.");
        } else {
            System.out.println("[ReduceInventory] ERROR: Insufficient stock or invalid quantity for product ID '" + productID + "'.");
        }
    }

    public void reduceStock(String productID, int quantity) {
        System.out.println("[ReduceInventory] Stock for product ID '" + productID + "' reduced by " + quantity + " units.");
    }

    public void updateInventoryRecord(String productID) {
        System.out.println("[ReduceInventory] Inventory record updated for product ID: " + productID);
    }

    public void confirmReduction(String productID, int quantity) {
        System.out.println("[ReduceInventory] Reduction of " + quantity + " units confirmed for product ID: " + productID);
    }

    public void logReduction(String productID, int quantity) {
        System.out.println("[ReduceInventory] LOG: Product ID '" + productID + "' stock reduced by " + quantity + ".");
    }
}
