package s25593.warehousemanagement.operations.transfers;

public class CancelTransfer {

    public void validateCancellation(String transferID) {
        if (transferID != null && !transferID.trim().isEmpty()) {
            System.out.println("[CancelTransfer] Cancellation request valid for transfer ID: " + transferID);
        } else {
            System.out.println("[CancelTransfer] ERROR: Invalid transfer ID for cancellation.");
        }
    }

    public void checkTransferStatus(String transferID) {
        System.out.println("[CancelTransfer] Checking status of transfer ID: " + transferID);
    }

    public void cancelTransfer(String transferID) {
        System.out.println("[CancelTransfer] Transfer ID '" + transferID + "' has been cancelled.");
    }

    public void revertInventoryChanges(String transferID) {
        System.out.println("[CancelTransfer] Reverting inventory changes for cancelled transfer ID: " + transferID);
    }

    public void logCancellation(String transferID) {
        System.out.println("[CancelTransfer] LOG: Cancellation recorded for transfer ID: " + transferID);
    }
}
