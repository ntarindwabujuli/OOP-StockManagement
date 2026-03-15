package s25593.warehousemanagement.operations.dispatch;

public class ViewDispatchRecords {

    public void displayDispatchRecord(String recordID) {
        System.out.println("[ViewDispatchRecords] Displaying dispatch record ID: " + recordID);
    }

    public void listAllDispatchRecords() {
        System.out.println("[ViewDispatchRecords] Listing all dispatch records.");
    }

    public void filterByDestination(String destination) {
        System.out.println("[ViewDispatchRecords] Filtering dispatch records by destination: " + destination);
    }

    public void filterByDate(String date) {
        System.out.println("[ViewDispatchRecords] Filtering dispatch records by date: " + date);
    }

    public void generateDispatchSummary() {
        System.out.println("[ViewDispatchRecords] Generating dispatch records summary.");
    }
}
