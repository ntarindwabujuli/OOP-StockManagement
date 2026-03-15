package s25593.warehousemanagement.operations.reports;

public class MonthlyWarehouseReport {

    public void generateReport(String month, String year) {
        System.out.println("[MonthlyWarehouseReport] Generating monthly warehouse report for: " + month + " " + year);
    }

    public void summarizeMonthlyInventory(String month) {
        System.out.println("[MonthlyWarehouseReport] Summarizing inventory changes for month: " + month);
    }

    public void summarizeMonthlyOperations(String month) {
        System.out.println("[MonthlyWarehouseReport] Summarizing all operations for month: " + month);
    }

    public void compareWithPreviousMonth(String currentMonth, String previousMonth) {
        System.out.println("[MonthlyWarehouseReport] Comparing " + currentMonth + " with " + previousMonth + ".");
    }

    public void exportReport(String month, String year, String format) {
        System.out.println("[MonthlyWarehouseReport] Exporting monthly report for " + month + " " + year + " in " + format + " format.");
    }
}
