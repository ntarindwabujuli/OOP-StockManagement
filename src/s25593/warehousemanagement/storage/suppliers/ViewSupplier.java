package s25593.warehousemanagement.storage.suppliers;

public class ViewSupplier {

    public void displaySupplierDetails(String supplierID) {
        System.out.println("[ViewSupplier] Displaying details for supplier ID: " + supplierID);
    }

    public void listAllSuppliers() {
        System.out.println("[ViewSupplier] Listing all registered suppliers.");
    }

    public void viewSupplierProducts(String supplierID) {
        System.out.println("[ViewSupplier] Viewing products supplied by supplier ID: " + supplierID);
    }

    public void filterSuppliersByRegion(String region) {
        System.out.println("[ViewSupplier] Filtering suppliers by region: " + region);
    }

    public void generateSupplierSummary() {
        System.out.println("[ViewSupplier] Generating supplier summary report.");
    }
}
