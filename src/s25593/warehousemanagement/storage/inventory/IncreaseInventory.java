package s25593.warehousemanagement.storage.inventory;

public class IncreaseInventory {

    public void validateIncreaseRequest(String productID, int quantity) {
        if (quantity > 0) {
            System.out.println("[IncreaseInventory] Increase request valid for product ID '" + productID + "', quantity: " + quantity);
        } else {
            System.out.println("[IncreaseInventory] ERROR: Quantity must be greater than zero.");
        }
    }

    public void increaseStock(String productID, int quantity) {
        System.out.println("[IncreaseInventory] Stock for product ID '" + productID + "' increased by " + quantity + " units.");
    }

    public void updateInventoryRecord(String productID) {
        System.out.println("[IncreaseInventory] Inventory record updated for product ID: " + productID);
    }

    public void confirmIncrease(String productID, int quantity) {
        System.out.println("[IncreaseInventory] Increase of " + quantity + " units confirmed for product ID: " + productID);
    }

    public void logIncrease(String productID, int quantity) {
        System.out.println("[IncreaseInventory] LOG: Product ID '" + productID + "' stock increased by " + quantity + ".");
    }
}
