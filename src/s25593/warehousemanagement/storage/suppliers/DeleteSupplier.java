package s25593.warehousemanagement.storage.suppliers;

public class DeleteSupplier {

    public void validateDeletion(String supplierID) {
        if (supplierID != null && !supplierID.trim().isEmpty()) {
            System.out.println("[DeleteSupplier] Supplier ID '" + supplierID + "' is eligible for deletion.");
        } else {
            System.out.println("[DeleteSupplier] ERROR: Cannot delete. Invalid supplier ID.");
        }
    }

    public void checkActiveOrders(String supplierID) {
        System.out.println("[DeleteSupplier] Checking active orders for supplier ID: " + supplierID);
    }

    public void deleteSupplier(String supplierID) {
        System.out.println("[DeleteSupplier] Supplier ID '" + supplierID + "' deleted from system.");
    }

    public void confirmDeletion(String supplierID) {
        System.out.println("[DeleteSupplier] Deletion confirmed for supplier ID: " + supplierID);
    }

    public void logDeletion(String supplierID) {
        System.out.println("[DeleteSupplier] LOG: Supplier ID '" + supplierID + "' removal recorded.");
    }
}
