package s25593.warehousemanagement.storage.products;

public class UpdateProduct {

    public void validateUpdateRequest(String productID) {
        if (productID != null && !productID.trim().isEmpty()) {
            System.out.println("[UpdateProduct] Update request valid for product ID: " + productID);
        } else {
            System.out.println("[UpdateProduct] ERROR: Invalid product ID for update.");
        }
    }

    public void updateProductName(String productID, String newName) {
        System.out.println("[UpdateProduct] Product ID '" + productID + "' name updated to '" + newName + "'.");
    }

    public void updateProductCategory(String productID, String newCategory) {
        System.out.println("[UpdateProduct] Product ID '" + productID + "' category updated to '" + newCategory + "'.");
    }

    public void confirmUpdate(String productID) {
        System.out.println("[UpdateProduct] Update confirmed for product ID: " + productID);
    }

    public void logUpdate(String productID) {
        System.out.println("[UpdateProduct] LOG: Update recorded for product ID: " + productID);
    }
}
