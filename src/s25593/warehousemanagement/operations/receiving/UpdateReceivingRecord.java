package s25593.warehousemanagement.operations.receiving;

public class UpdateReceivingRecord {

    public void validateUpdateRequest(String recordID) {
        if (recordID != null && !recordID.trim().isEmpty()) {
            System.out.println("[UpdateReceivingRecord] Update request valid for record ID: " + recordID);
        } else {
            System.out.println("[UpdateReceivingRecord] ERROR: Invalid record ID for update.");
        }
    }

    public void updateQuantity(String recordID, int newQuantity) {
        System.out.println("[UpdateReceivingRecord] Record ID '" + recordID + "' quantity updated to " + newQuantity + ".");
    }

    public void updateSupplierReference(String recordID, String newSupplierID) {
        System.out.println("[UpdateReceivingRecord] Record ID '" + recordID + "' supplier updated to '" + newSupplierID + "'.");
    }

    public void confirmUpdate(String recordID) {
        System.out.println("[UpdateReceivingRecord] Update confirmed for receiving record ID: " + recordID);
    }

    public void logUpdate(String recordID) {
        System.out.println("[UpdateReceivingRecord] LOG: Update recorded for receiving record ID: " + recordID);
    }
}
