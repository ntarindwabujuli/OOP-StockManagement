package s25593.warehousemanagement.operations.reports;

public class DailyWarehouseReport {

    public void generateReport(String date) {
        System.out.println("[DailyWarehouseReport] Generating daily warehouse report for date: " + date);
    }

    public void includeDailyReceiving(String date) {
        System.out.println("[DailyWarehouseReport] Including receiving operations for date: " + date);
    }

    public void includeDailyDispatch(String date) {
        System.out.println("[DailyWarehouseReport] Including dispatch operations for date: " + date);
    }

    public void includeDailyTransfers(String date) {
        System.out.println("[DailyWarehouseReport] Including transfer operations for date: " + date);
    }

    public void exportReport(String date, String format) {
        System.out.println("[DailyWarehouseReport] Exporting daily report for " + date + " in " + format + " format.");
    }
}
