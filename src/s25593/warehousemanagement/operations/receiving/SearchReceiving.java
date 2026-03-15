package s25593.warehousemanagement.operations.receiving;

public class SearchReceiving {

    public void searchByRecordID(String recordID) {
        System.out.println("[SearchReceiving] Searching receiving record by ID: " + recordID);
    }

    public void searchBySupplier(String supplierID) {
        System.out.println("[SearchReceiving] Searching receiving records by supplier ID: " + supplierID);
    }

    public void searchByProduct(String productID) {
        System.out.println("[SearchReceiving] Searching receiving records by product ID: " + productID);
    }

    public void displaySearchResults(String keyword) {
        System.out.println("[SearchReceiving] Displaying receiving search results for: " + keyword);
    }

    public void validateSearchInput(String input) {
        if (input != null && !input.trim().isEmpty()) {
            System.out.println("[SearchReceiving] Search input '" + input + "' is valid.");
        } else {
            System.out.println("[SearchReceiving] ERROR: Search input must not be empty.");
        }
    }
}
