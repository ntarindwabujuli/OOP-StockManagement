package s25593.warehousemanagement.operations.auditing;

public class AuditLogs {

    public void viewAllLogs() {
        System.out.println("[AuditLogs] Displaying all warehouse audit logs.");
    }

    public void filterLogsByDate(String date) {
        System.out.println("[AuditLogs] Filtering audit logs by date: " + date);
    }

    public void filterLogsByOperation(String operationType) {
        System.out.println("[AuditLogs] Filtering audit logs by operation type: " + operationType);
    }

    public void searchLogsByUser(String userID) {
        System.out.println("[AuditLogs] Searching audit logs for user ID: " + userID);
    }

    public void exportLogs(String format) {
        System.out.println("[AuditLogs] Exporting audit logs in " + format + " format.");
    }
}
