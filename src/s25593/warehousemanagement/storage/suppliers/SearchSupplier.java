package s25593.warehousemanagement.storage.suppliers;

public class SearchSupplier {

    public void searchByID(String supplierID) {
        System.out.println("[SearchSupplier] Searching supplier by ID: " + supplierID);
    }

    public void searchByName(String name) {
        System.out.println("[SearchSupplier] Searching supplier by name: " + name);
    }

    public void searchByRegion(String region) {
        System.out.println("[SearchSupplier] Searching suppliers in region: " + region);
    }

    public void displaySearchResults(String keyword) {
        System.out.println("[SearchSupplier] Displaying search results for: " + keyword);
    }

    public void validateSearchInput(String input) {
        if (input != null && !input.trim().isEmpty()) {
            System.out.println("[SearchSupplier] Search input '" + input + "' is valid.");
        } else {
            System.out.println("[SearchSupplier] ERROR: Search input must not be empty.");
        }
    }
}
