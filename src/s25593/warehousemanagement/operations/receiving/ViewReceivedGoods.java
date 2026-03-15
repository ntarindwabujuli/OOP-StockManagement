package s25593.warehousemanagement.operations.receiving;

public class ViewReceivedGoods {

    public void displayReceivingRecord(String recordID) {
        System.out.println("[ViewReceivedGoods] Displaying receiving record ID: " + recordID);
    }

    public void listAllReceivedGoods() {
        System.out.println("[ViewReceivedGoods] Listing all received goods records.");
    }

    public void filterBySupplier(String supplierID) {
        System.out.println("[ViewReceivedGoods] Filtering received goods by supplier ID: " + supplierID);
    }

    public void filterByDate(String date) {
        System.out.println("[ViewReceivedGoods] Filtering received goods by date: " + date);
    }

    public void generateReceivingReport() {
        System.out.println("[ViewReceivedGoods] Generating received goods report.");
    }
}
