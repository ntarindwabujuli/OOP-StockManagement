package s25593.warehousemanagement.operations.reports;

public class InventoryReport {

    public void generateFullInventoryReport() {
        System.out.println("[InventoryReport] Generating full inventory report.");
    }

    public void reportLowStockItems(int threshold) {
        System.out.println("[InventoryReport] Reporting all items below threshold: " + threshold);
    }

    public void reportByCategory(String category) {
        System.out.println("[InventoryReport] Generating inventory report for category: " + category);
    }

    public void reportBySection(String sectionID) {
        System.out.println("[InventoryReport] Generating inventory report for section ID: " + sectionID);
    }

    public void exportReport(String format) {
        System.out.println("[InventoryReport] Exporting inventory report in " + format + " format.");
    }
}
