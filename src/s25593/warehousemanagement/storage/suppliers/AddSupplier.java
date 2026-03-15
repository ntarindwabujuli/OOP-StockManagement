package s25593.warehousemanagement.storage.suppliers;

public class AddSupplier {

    public void validateSupplierID(String supplierID) {
        if (supplierID != null && !supplierID.trim().isEmpty()) {
            System.out.println("[AddSupplier] Supplier ID '" + supplierID + "' is valid.");
        } else {
            System.out.println("[AddSupplier] ERROR: Supplier ID is invalid.");
        }
    }

    public void validateSupplierName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            System.out.println("[AddSupplier] Supplier name '" + name + "' is valid.");
        } else {
            System.out.println("[AddSupplier] ERROR: Supplier name must not be empty.");
        }
    }

    public void addSupplier(String supplierID, String name) {
        System.out.println("[AddSupplier] Supplier '" + name + "' with ID '" + supplierID + "' added to system.");
    }

    public void confirmAddition(String supplierID) {
        System.out.println("[AddSupplier] Supplier addition confirmed for ID: " + supplierID);
    }

    public void logAddition(String supplierID) {
        System.out.println("[AddSupplier] LOG: Supplier ID '" + supplierID + "' recorded in system.");
    }
}
