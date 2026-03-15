package s25593.warehousemanagement.storage.products;

public class DeleteProduct {

    public void validateDeletion(String productID) {
        if (productID != null && !productID.trim().isEmpty()) {
            System.out.println("[DeleteProduct] Product ID '" + productID + "' is eligible for deletion.");
        } else {
            System.out.println("[DeleteProduct] ERROR: Cannot delete. Invalid product ID.");
        }
    }

    public void checkProductDependencies(String productID) {
        System.out.println("[DeleteProduct] Checking dependencies for product ID: " + productID);
    }

    public void deleteProduct(String productID) {
        System.out.println("[DeleteProduct] Product ID '" + productID + "' deleted from the warehouse system.");
    }

    public void confirmDeletion(String productID) {
        System.out.println("[DeleteProduct] Deletion confirmed for product ID: " + productID);
    }

    public void logDeletion(String productID) {
        System.out.println("[DeleteProduct] LOG: Product ID '" + productID + "' removal recorded.");
    }
}
