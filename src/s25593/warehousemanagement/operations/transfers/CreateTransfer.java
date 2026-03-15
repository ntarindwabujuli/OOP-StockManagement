package s25593.warehousemanagement.operations.transfers;

public class CreateTransfer {

    public void validateSourceInventory(String sourceSection, String productID, int quantity, int availableQty) {
        if (availableQty >= quantity) {
            System.out.println("[CreateTransfer] Source section '" + sourceSection + "' has sufficient inventory for product ID '" + productID + "'.");
        } else {
            System.out.println("[CreateTransfer] ERROR: Insufficient inventory in source section '" + sourceSection + "'. Transfer rejected.");
        }
    }

    public void validateDestinationSection(String destinationSection) {
        if (destinationSection != null && !destinationSection.trim().isEmpty()) {
            System.out.println("[CreateTransfer] Destination section '" + destinationSection + "' is valid.");
        } else {
            System.out.println("[CreateTransfer] ERROR: Invalid destination section.");
        }
    }

    public void createTransfer(String productID, String fromSection, String toSection, int quantity) {
        System.out.println("[CreateTransfer] Transfer created: " + quantity + " units of product '" + productID + "' from '" + fromSection + "' to '" + toSection + "'.");
    }

    public void confirmTransfer(String transferID) {
        System.out.println("[CreateTransfer] Transfer ID '" + transferID + "' confirmed.");
    }

    public void logTransfer(String transferID) {
        System.out.println("[CreateTransfer] LOG: Transfer ID '" + transferID + "' recorded in system.");
    }
}
