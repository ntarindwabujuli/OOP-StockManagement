package s25593.warehousemanagement.operations.transfers;

public class UpdateTransfer {

    public void validateUpdateRequest(String transferID) {
        if (transferID != null && !transferID.trim().isEmpty()) {
            System.out.println("[UpdateTransfer] Update request valid for transfer ID: " + transferID);
        } else {
            System.out.println("[UpdateTransfer] ERROR: Invalid transfer ID for update.");
        }
    }

    public void updateQuantity(String transferID, int newQuantity) {
        System.out.println("[UpdateTransfer] Transfer ID '" + transferID + "' quantity updated to " + newQuantity + ".");
    }

    public void updateDestinationSection(String transferID, String newSection) {
        System.out.println("[UpdateTransfer] Transfer ID '" + transferID + "' destination updated to '" + newSection + "'.");
    }

    public void confirmUpdate(String transferID) {
        System.out.println("[UpdateTransfer] Update confirmed for transfer ID: " + transferID);
    }

    public void logUpdate(String transferID) {
        System.out.println("[UpdateTransfer] LOG: Update recorded for transfer ID: " + transferID);
    }
}
