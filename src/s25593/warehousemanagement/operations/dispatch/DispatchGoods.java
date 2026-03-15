package s25593.warehousemanagement.operations.dispatch;

public class DispatchGoods {

    public void validateProductExists(String productID) {
        if (productID != null && !productID.trim().isEmpty()) {
            System.out.println("[DispatchGoods] Product ID '" + productID + "' exists in the system.");
        } else {
            System.out.println("[DispatchGoods] ERROR: Product not found. Dispatch cancelled.");
        }
    }

    public void validateInventoryAvailability(String productID, int requestedQty, int availableQty) {
        if (availableQty >= requestedQty) {
            System.out.println("[DispatchGoods] Sufficient inventory for product ID '" + productID + "'. Available: " + availableQty + ", Requested: " + requestedQty);
        } else {
            System.out.println("[DispatchGoods] ERROR: Insufficient inventory for product ID '" + productID + "'. Dispatch cancelled.");
        }
    }

    public void dispatchGoods(String productID, int quantity, String destination) {
        System.out.println("[DispatchGoods] Dispatching " + quantity + " units of product ID '" + productID + "' to '" + destination + "'.");
    }

    public void confirmDispatch(String productID) {
        System.out.println("[DispatchGoods] Dispatch confirmed for product ID: " + productID);
    }

    public void logDispatch(String productID, int quantity, String destination) {
        System.out.println("[DispatchGoods] LOG: " + quantity + " units of product '" + productID + "' dispatched to '" + destination + "'.");
    }
}
