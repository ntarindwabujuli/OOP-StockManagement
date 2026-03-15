package s25593.warehousemanagement.operations.reports;

public class DispatchReport {

    public void generateDispatchReport(String date) {
        System.out.println("[DispatchReport] Generating dispatch report for date: " + date);
    }

    public void reportByDestination(String destination) {
        System.out.println("[DispatchReport] Generating dispatch report for destination: " + destination);
    }

    public void reportByProduct(String productID) {
        System.out.println("[DispatchReport] Generating dispatch report for product ID: " + productID);
    }

    public void summarizeTotalDispatched(String period) {
        System.out.println("[DispatchReport] Summarizing total dispatched goods for period: " + period);
    }

    public void exportReport(String date, String format) {
        System.out.println("[DispatchReport] Exporting dispatch report for " + date + " in " + format + " format.");
    }
}
