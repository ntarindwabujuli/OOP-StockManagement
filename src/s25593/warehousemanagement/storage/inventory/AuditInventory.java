package s25593.warehousemanagement.storage.inventory;

public class AuditInventory {

    public void initiateAudit() {
        System.out.println("[AuditInventory] Inventory audit initiated.");
    }

    public void comparePhysicalToSystem(String productID, int physicalCount, int systemCount) {
        if (physicalCount == systemCount) {
            System.out.println("[AuditInventory] Product ID '" + productID + "' counts match. Physical: " + physicalCount + ", System: " + systemCount);
        } else {
            System.out.println("[AuditInventory] DISCREPANCY for product ID '" + productID + "'. Physical: " + physicalCount + ", System: " + systemCount);
        }
    }

    public void recordDiscrepancy(String productID, int difference) {
        System.out.println("[AuditInventory] Discrepancy of " + difference + " units recorded for product ID: " + productID);
    }

    public void generateAuditReport() {
        System.out.println("[AuditInventory] Generating full inventory audit report.");
    }

    public void finalizeAudit() {
        System.out.println("[AuditInventory] Inventory audit finalized and results saved.");
    }
}
