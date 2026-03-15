package s25593.warehousemanagement.operations.reports;

public class WeeklyWarehouseReport {

    public void generateReport(String weekStartDate) {
        System.out.println("[WeeklyWarehouseReport] Generating weekly warehouse report starting: " + weekStartDate);
    }

    public void summarizeWeeklyReceiving(String weekStartDate) {
        System.out.println("[WeeklyWarehouseReport] Summarizing weekly receiving operations from: " + weekStartDate);
    }

    public void summarizeWeeklyDispatch(String weekStartDate) {
        System.out.println("[WeeklyWarehouseReport] Summarizing weekly dispatch operations from: " + weekStartDate);
    }

    public void highlightWeeklyTrends() {
        System.out.println("[WeeklyWarehouseReport] Highlighting key trends for the week.");
    }

    public void exportReport(String weekStartDate, String format) {
        System.out.println("[WeeklyWarehouseReport] Exporting weekly report for week of " + weekStartDate + " in " + format + " format.");
    }
}
