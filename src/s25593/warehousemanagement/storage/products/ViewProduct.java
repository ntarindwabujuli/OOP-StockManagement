package s25593.warehousemanagement.storage.products;

public class ViewProduct {

    public void displayProductDetails(String productID) {
        System.out.println("[ViewProduct] Displaying details for product ID: " + productID);
    }

    public void listAllProducts() {
        System.out.println("[ViewProduct] Listing all products in the warehouse.");
    }

    public void searchProductByID(String productID) {
        System.out.println("[ViewProduct] Searching for product with ID: " + productID);
    }

    public void filterProductsByCategory(String category) {
        System.out.println("[ViewProduct] Filtering products by category: " + category);
    }

    public void generateProductSummary() {
        System.out.println("[ViewProduct] Generating product summary report.");
    }
}
