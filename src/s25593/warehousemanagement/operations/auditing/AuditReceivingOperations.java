package s25593.warehousemanagement.operations.auditing;

public class AuditReceivingOperations {

    public void initiateReceivingAudit(String period) {
        System.out.println("[AuditReceivingOperations] Initiating receiving operations audit for period: " + period);
    }

    public void reviewReceivingRecords(String period) {
        System.out.println("[AuditReceivingOperations] Reviewing all receiving records for period: " + period);
    }

    public void verifySupplierCompliance(String supplierID) {
        System.out.println("[AuditReceivingOperations] Verifying compliance for supplier ID: " + supplierID);
    }

    public void flagIrregularities(String recordID) {
        System.out.println("[AuditReceivingOperations] Flagging irregularities in receiving record ID: " + recordID);
    }

    public void generateReceivingAuditReport(String period) {
        System.out.println("[AuditReceivingOperations] Generating receiving audit report for period: " + period);
    }
}
