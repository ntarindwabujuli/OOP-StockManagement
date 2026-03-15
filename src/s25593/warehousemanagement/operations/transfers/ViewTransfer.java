package s25593.warehousemanagement.operations.transfers;

public class ViewTransfer {

    public void displayTransferDetails(String transferID) {
        System.out.println("[ViewTransfer] Displaying details for transfer ID: " + transferID);
    }

    public void listAllTransfers() {
        System.out.println("[ViewTransfer] Listing all warehouse transfer records.");
    }

    public void filterBySourceSection(String section) {
        System.out.println("[ViewTransfer] Filtering transfers by source section: " + section);
    }

    public void filterByProduct(String productID) {
        System.out.println("[ViewTransfer] Filtering transfers by product ID: " + productID);
    }

    public void generateTransferSummary() {
        System.out.println("[ViewTransfer] Generating transfer records summary.");
    }
}
