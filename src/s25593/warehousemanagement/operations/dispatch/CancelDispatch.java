package s25593.warehousemanagement.operations.dispatch;

public class CancelDispatch {

    public void validateCancellation(String recordID) {
        if (recordID != null && !recordID.trim().isEmpty()) {
            System.out.println("[CancelDispatch] Cancellation request valid for dispatch record ID: " + recordID);
        } else {
            System.out.println("[CancelDispatch] ERROR: Invalid dispatch record ID for cancellation.");
        }
    }

    public void checkDispatchStatus(String recordID) {
        System.out.println("[CancelDispatch] Checking dispatch status for record ID: " + recordID);
    }

    public void cancelDispatch(String recordID) {
        System.out.println("[CancelDispatch] Dispatch record ID '" + recordID + "' has been cancelled.");
    }

    public void restoreInventory(String productID, int quantity) {
        System.out.println("[CancelDispatch] Restoring " + quantity + " units to inventory for product ID: " + productID);
    }

    public void logCancellation(String recordID) {
        System.out.println("[CancelDispatch] LOG: Cancellation recorded for dispatch record ID: " + recordID);
    }
}
