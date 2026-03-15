package s25593.warehousemanagement.operations.dispatch;

public class SearchDispatch {

    public void searchByRecordID(String recordID) {
        System.out.println("[SearchDispatch] Searching dispatch record by ID: " + recordID);
    }

    public void searchByProduct(String productID) {
        System.out.println("[SearchDispatch] Searching dispatch records by product ID: " + productID);
    }

    public void searchByDestination(String destination) {
        System.out.println("[SearchDispatch] Searching dispatch records by destination: " + destination);
    }

    public void displaySearchResults(String keyword) {
        System.out.println("[SearchDispatch] Displaying dispatch search results for: " + keyword);
    }

    public void validateSearchInput(String input) {
        if (input != null && !input.trim().isEmpty()) {
            System.out.println("[SearchDispatch] Search input '" + input + "' is valid.");
        } else {
            System.out.println("[SearchDispatch] ERROR: Search input must not be empty.");
        }
    }
}
