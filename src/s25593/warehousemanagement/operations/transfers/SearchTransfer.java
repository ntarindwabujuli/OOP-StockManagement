package s25593.warehousemanagement.operations.transfers;

public class SearchTransfer {

    public void searchByTransferID(String transferID) {
        System.out.println("[SearchTransfer] Searching transfer by ID: " + transferID);
    }

    public void searchByProduct(String productID) {
        System.out.println("[SearchTransfer] Searching transfers by product ID: " + productID);
    }

    public void searchBySection(String section) {
        System.out.println("[SearchTransfer] Searching transfers involving section: " + section);
    }

    public void displaySearchResults(String keyword) {
        System.out.println("[SearchTransfer] Displaying transfer search results for: " + keyword);
    }

    public void validateSearchInput(String input) {
        if (input != null && !input.trim().isEmpty()) {
            System.out.println("[SearchTransfer] Search input '" + input + "' is valid.");
        } else {
            System.out.println("[SearchTransfer] ERROR: Search input must not be empty.");
        }
    }
}
