package s25593.warehousemanagement.storage.suppliers;

public class UpdateSupplier {

    public void validateUpdateRequest(String supplierID) {
        if (supplierID != null && !supplierID.trim().isEmpty()) {
            System.out.println("[UpdateSupplier] Update request valid for supplier ID: " + supplierID);
        } else {
            System.out.println("[UpdateSupplier] ERROR: Invalid supplier ID for update.");
        }
    }

    public void updateSupplierName(String supplierID, String newName) {
        System.out.println("[UpdateSupplier] Supplier ID '" + supplierID + "' name updated to '" + newName + "'.");
    }

    public void updateSupplierContact(String supplierID, String contact) {
        System.out.println("[UpdateSupplier] Supplier ID '" + supplierID + "' contact updated to '" + contact + "'.");
    }

    public void confirmUpdate(String supplierID) {
        System.out.println("[UpdateSupplier] Update confirmed for supplier ID: " + supplierID);
    }

    public void logUpdate(String supplierID) {
        System.out.println("[UpdateSupplier] LOG: Update recorded for supplier ID: " + supplierID);
    }
}
