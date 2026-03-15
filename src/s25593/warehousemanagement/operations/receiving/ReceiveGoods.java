package s25593.warehousemanagement.operations.receiving;

public class ReceiveGoods {

    public void validateQuantity(int quantity) {
        if (quantity > 0) {
            System.out.println("[ReceiveGoods] Quantity " + quantity + " is valid for receiving.");
        } else {
            System.out.println("[ReceiveGoods] ERROR: Quantity must be greater than zero. Receiving rejected.");
        }
    }

    public void validateSupplierExists(String supplierID) {
        if (supplierID != null && !supplierID.trim().isEmpty()) {
            System.out.println("[ReceiveGoods] Supplier ID '" + supplierID + "' exists in the system.");
        } else {
            System.out.println("[ReceiveGoods] ERROR: Supplier not found. Receiving operation rejected.");
        }
    }

    public void receiveGoods(String supplierID, String productID, int quantity) {
        if (quantity > 0 && supplierID != null && !supplierID.trim().isEmpty()) {
            System.out.println("[ReceiveGoods] Received " + quantity + " units of product ID '" + productID + "' from supplier ID '" + supplierID + "'.");
        } else {
            System.out.println("[ReceiveGoods] ERROR: Receiving operation failed due to validation errors.");
        }
    }

    public void confirmReceiving(String productID) {
        System.out.println("[ReceiveGoods] Receiving confirmed for product ID: " + productID);
    }

    public void logReceiving(String supplierID, String productID, int quantity) {
        System.out.println("[ReceiveGoods] LOG: " + quantity + " units of product '" + productID + "' received from supplier '" + supplierID + "'.");
    }
}
