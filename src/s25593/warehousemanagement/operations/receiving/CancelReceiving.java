package s25593.warehousemanagement.operations.receiving;

public class CancelReceiving {

    public void validateCancellation(String recordID) {
        if (recordID != null && !recordID.trim().isEmpty()) {
            System.out.println("[CancelReceiving] Cancellation request valid for record ID: " + recordID);
        } else {
            System.out.println("[CancelReceiving] ERROR: Invalid record ID for cancellation.");
        }
    }

    public void checkCancellationEligibility(String recordID) {
        System.out.println("[CancelReceiving] Checking if receiving record ID '" + recordID + "' is eligible for cancellation.");
    }

    public void cancelReceiving(String recordID) {
        System.out.println("[CancelReceiving] Receiving record ID '" + recordID + "' has been cancelled.");
    }

    public void confirmCancellation(String recordID) {
        System.out.println("[CancelReceiving] Cancellation confirmed for receiving record ID: " + recordID);
    }

    public void logCancellation(String recordID) {
        System.out.println("[CancelReceiving] LOG: Cancellation recorded for receiving record ID: " + recordID);
    }
}
