package s25593.warehousemanagement.storage.products;

public class AddProduct {

    public void validateProductID(String productID) {
        if (productID != null && !productID.trim().isEmpty()) {
            System.out.println("[AddProduct] Product ID '" + productID + "' is valid.");
        } else {
            System.out.println("[AddProduct] ERROR: Product ID is invalid or empty.");
        }
    }

    public void validateProductName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            System.out.println("[AddProduct] Product name '" + name + "' is valid.");
        } else {
            System.out.println("[AddProduct] ERROR: Product name must not be empty.");
        }
    }

    public void addProduct(String productID, String name) {
        if (productID != null && !productID.trim().isEmpty() && name != null && !name.trim().isEmpty()) {
            System.out.println("[AddProduct] Product '" + name + "' with ID '" + productID + "' added successfully.");
        } else {
            System.out.println("[AddProduct] ERROR: Failed to add product. Validation failed.");
        }
    }

    public void confirmAddition(String productID) {
        System.out.println("[AddProduct] Addition confirmed for product ID: " + productID);
    }

    public void logAddition(String productID, String name) {
        System.out.println("[AddProduct] LOG: Product [" + productID + " - " + name + "] recorded in warehouse system.");
    }
}
