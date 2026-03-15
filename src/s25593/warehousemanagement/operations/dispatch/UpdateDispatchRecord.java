package s25593.warehousemanagement.operations.dispatch;

public class UpdateDispatchRecord {

    public void validateUpdateRequest(String recordID) {
        if (recordID != null && !recordID.trim().isEmpty()) {
            System.out.println("[UpdateDispatchRecord] Update request valid for dispatch record ID: " + recordID);
        } else {
            System.out.println("[UpdateDispatchRecord] ERROR: Invalid dispatch record ID for update.");
        }
    }

    public void updateDestination(String recordID, String newDestination) {
        System.out.println("[UpdateDispatchRecord] Record ID '" + recordID + "' destination updated to '" + newDestination + "'.");
    }

    public void updateQuantity(String recordID, int newQuantity) {
        System.out.println("[UpdateDispatchRecord] Record ID '" + recordID + "' quantity updated to " + newQuantity + ".");
    }

    public void confirmUpdate(String recordID) {
        System.out.println("[UpdateDispatchRecord] Update confirmed for dispatch record ID: " + recordID);
    }

    public void logUpdate(String recordID) {
        System.out.println("[UpdateDispatchRecord] LOG: Update recorded for dispatch record ID: " + recordID);
    }
}
