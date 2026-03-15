package s25593.warehousemanagement.storage.products;

public class SearchProduct {

    public void searchByID(String productID) {
        System.out.println("[SearchProduct] Searching product by ID: " + productID);
    }

    public void searchByName(String name) {
        System.out.println("[SearchProduct] Searching product by name: " + name);
    }

    public void searchByCategory(String category) {
        System.out.println("[SearchProduct] Searching products in category: " + category);
    }

    public void displaySearchResults(String keyword) {
        System.out.println("[SearchProduct] Displaying search results for keyword: " + keyword);
    }

    public void validateSearchInput(String input) {
        if (input != null && !input.trim().isEmpty()) {
            System.out.println("[SearchProduct] Search input '" + input + "' is valid.");
        } else {
            System.out.println("[SearchProduct] ERROR: Search input must not be empty.");
        }
    }
}
