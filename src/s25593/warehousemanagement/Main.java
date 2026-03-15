package s25593.warehousemanagement;

// Storage - Products
import s25593.warehousemanagement.storage.products.*;
// Storage - Sections
import s25593.warehousemanagement.storage.sections.*;
// Storage - Suppliers
import s25593.warehousemanagement.storage.suppliers.*;
// Storage - Warehouse Areas
import s25593.warehousemanagement.storage.warehouseareas.*;
// Storage - Inventory
import s25593.warehousemanagement.storage.inventory.*;
// Operations - Receiving
import s25593.warehousemanagement.operations.receiving.*;
// Operations - Dispatch
import s25593.warehousemanagement.operations.dispatch.*;
// Operations - Transfers
import s25593.warehousemanagement.operations.transfers.*;
// Operations - Reports
import s25593.warehousemanagement.operations.reports.*;
// Operations - Auditing
import s25593.warehousemanagement.operations.auditing.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  WAREHOUSE MANAGEMENT SYSTEM - DEMO   ");
        System.out.println("========================================\n");

        // ---- PRODUCTS ----
        System.out.println("--- Product Management ---");
        AddProduct addProduct = new AddProduct();
        addProduct.validateProductID("P001");
        addProduct.validateProductName("Industrial Bolt");
        addProduct.addProduct("P001", "Industrial Bolt");
        addProduct.validateProductID("");           // Validation failure demo
        addProduct.addProduct("", "NoName");        // Validation failure demo

        ViewProduct viewProduct = new ViewProduct();
        viewProduct.listAllProducts();
        viewProduct.displayProductDetails("P001");

        UpdateProduct updateProduct = new UpdateProduct();
        updateProduct.validateUpdateRequest("P001");
        updateProduct.updateProductName("P001", "Heavy-Duty Bolt");
        updateProduct.confirmUpdate("P001");

        DeleteProduct deleteProduct = new DeleteProduct();
        deleteProduct.validateDeletion("P002");
        deleteProduct.deleteProduct("P002");

        SearchProduct searchProduct = new SearchProduct();
        searchProduct.validateSearchInput("Bolt");
        searchProduct.searchByName("Bolt");

        // ---- SECTIONS ----
        System.out.println("\n--- Section Management ---");
        AddSection addSection = new AddSection();
        addSection.validateSectionID("S01");
        addSection.validateSectionName("Cold Storage");
        addSection.addSection("S01", "Cold Storage");

        ViewSection viewSection = new ViewSection();
        viewSection.listAllSections();
        viewSection.viewSectionCapacity("S01");

        UpdateSection updateSection = new UpdateSection();
        updateSection.updateSectionCapacity("S01", 500);
        updateSection.confirmUpdate("S01");

        DeleteSection deleteSection = new DeleteSection();
        deleteSection.validateDeletion("S02");
        deleteSection.deleteSection("S02");

        SearchSection searchSection = new SearchSection();
        searchSection.searchByName("Cold Storage");

        // ---- SUPPLIERS ----
        System.out.println("\n--- Supplier Management ---");
        AddSupplier addSupplier = new AddSupplier();
        addSupplier.validateSupplierID("SUP001");
        addSupplier.validateSupplierName("Global Supplies Co.");
        addSupplier.addSupplier("SUP001", "Global Supplies Co.");

        ViewSupplier viewSupplier = new ViewSupplier();
        viewSupplier.listAllSuppliers();
        viewSupplier.viewSupplierProducts("SUP001");

        UpdateSupplier updateSupplier = new UpdateSupplier();
        updateSupplier.updateSupplierContact("SUP001", "contact@globalsupplies.com");
        updateSupplier.confirmUpdate("SUP001");

        DeleteSupplier deleteSupplier = new DeleteSupplier();
        deleteSupplier.validateDeletion("SUP002");
        deleteSupplier.deleteSupplier("SUP002");

        SearchSupplier searchSupplier = new SearchSupplier();
        searchSupplier.searchByName("Global");

        // ---- WAREHOUSE AREAS ----
        System.out.println("\n--- Warehouse Area Management ---");
        AddArea addArea = new AddArea();
        addArea.validateAreaID("A01");
        addArea.validateAreaName("Zone A - Bulk Storage");
        addArea.addArea("A01", "Zone A - Bulk Storage");

        ViewArea viewArea = new ViewArea();
        viewArea.listAllAreas();
        viewArea.viewAreaSections("A01");

      

        UpdateArea updateArea = new UpdateArea();
        updateArea.updateAreaCapacity("A01", 1000);
        updateArea.confirmUpdate("A01");

        DeleteArea deleteArea = new DeleteArea();
        deleteArea.validateDeletion("A02");
        deleteArea.deleteArea("A02");

        SearchArea searchArea = new SearchArea();
        searchArea.searchByName("Zone A");

        // ---- INVENTORY ----
        System.out.println("\n--- Inventory Management ---");
        CheckInventory checkInventory = new CheckInventory();
        checkInventory.checkStockLevel("P001", 15, 20);   // Below threshold - triggers alert
        checkInventory.checkStockLevel("P001", 50, 20);   // Sufficient stock
        checkInventory.listAllInventory();

        IncreaseInventory increaseInventory = new IncreaseInventory();
        increaseInventory.validateIncreaseRequest("P001", 100);
        increaseInventory.increaseStock("P001", 100);
        increaseInventory.confirmIncrease("P001", 100);

        ReduceInventory reduceInventory = new ReduceInventory();
        reduceInventory.validateReductionRequest("P001", 10, 150);
        reduceInventory.reduceStock("P001", 10);

        AlertLowInventory alertLow = new AlertLowInventory();
        alertLow.checkThreshold("P001", 5, 20);   // Below threshold
        alertLow.triggerAlert("P001");
        alertLow.notifyWarehouseManager("P001");

        AuditInventory auditInventory = new AuditInventory();
        auditInventory.initiateAudit();
        auditInventory.comparePhysicalToSystem("P001", 140, 140);  // Match
        auditInventory.comparePhysicalToSystem("P002", 30, 35);    // Discrepancy
        auditInventory.generateAuditReport();

        // ---- RECEIVING ----
        System.out.println("\n--- Receiving Operations ---");
        ReceiveGoods receiveGoods = new ReceiveGoods();
        receiveGoods.validateSupplierExists("SUP001");
        receiveGoods.validateQuantity(200);
        receiveGoods.receiveGoods("SUP001", "P001", 200);
        receiveGoods.validateQuantity(0);                          // Validation failure
        receiveGoods.receiveGoods("", "P001", 0);                  // Validation failure

        ViewReceivedGoods viewReceived = new ViewReceivedGoods();
        viewReceived.listAllReceivedGoods();
        viewReceived.filterBySupplier("SUP001");

        UpdateReceivingRecord updateReceiving = new UpdateReceivingRecord();
        updateReceiving.validateUpdateRequest("REC001");
        updateReceiving.updateQuantity("REC001", 250);

        CancelReceiving cancelReceiving = new CancelReceiving();
        cancelReceiving.validateCancellation("REC002");
        cancelReceiving.cancelReceiving("REC002");

        SearchReceiving searchReceiving = new SearchReceiving();
        searchReceiving.searchBySupplier("SUP001");

        // ---- DISPATCH ----
        System.out.println("\n--- Dispatch Operations ---");
        DispatchGoods dispatchGoods = new DispatchGoods();
        dispatchGoods.validateProductExists("P001");
        dispatchGoods.validateInventoryAvailability("P001", 50, 140);   // Sufficient
        dispatchGoods.dispatchGoods("P001", 50, "Customer Warehouse B");
        dispatchGoods.validateInventoryAvailability("P001", 200, 90);   // Insufficient
        dispatchGoods.validateProductExists("");                         // Validation failure

        ViewDispatchRecords viewDispatch = new ViewDispatchRecords();
        viewDispatch.listAllDispatchRecords();
        viewDispatch.filterByDestination("Customer Warehouse B");

        UpdateDispatchRecord updateDispatch = new UpdateDispatchRecord();
        updateDispatch.validateUpdateRequest("DIS001");
        updateDispatch.updateDestination("DIS001", "Customer Warehouse C");

        CancelDispatch cancelDispatch = new CancelDispatch();
        cancelDispatch.validateCancellation("DIS002");
        cancelDispatch.cancelDispatch("DIS002");
        cancelDispatch.restoreInventory("P001", 50);

        SearchDispatch searchDispatch = new SearchDispatch();
        searchDispatch.searchByProduct("P001");

        // ---- TRANSFERS ----
        System.out.println("\n--- Transfer Operations ---");
        CreateTransfer createTransfer = new CreateTransfer();
        createTransfer.validateSourceInventory("S01", "P001", 30, 90);  // Sufficient
        createTransfer.validateDestinationSection("S02");
        createTransfer.createTransfer("P001", "S01", "S02", 30);
        createTransfer.validateSourceInventory("S01", "P001", 200, 90); // Insufficient

        ViewTransfer viewTransfer = new ViewTransfer();
        viewTransfer.listAllTransfers();
        viewTransfer.filterByProduct("P001");

        UpdateTransfer updateTransfer = new UpdateTransfer();
        updateTransfer.validateUpdateRequest("TRF001");
        updateTransfer.updateQuantity("TRF001", 25);

        CancelTransfer cancelTransfer = new CancelTransfer();
        cancelTransfer.validateCancellation("TRF002");
        cancelTransfer.cancelTransfer("TRF002");
        cancelTransfer.revertInventoryChanges("TRF002");

        SearchTransfer searchTransfer = new SearchTransfer();
        searchTransfer.searchBySection("S01");

        // ---- REPORTS ----
        System.out.println("\n--- Reports ---");
        DailyWarehouseReport dailyReport = new DailyWarehouseReport();
        dailyReport.generateReport("2026-03-15");
        dailyReport.includeDailyReceiving("2026-03-15");
        dailyReport.includeDailyDispatch("2026-03-15");

        WeeklyWarehouseReport weeklyReport = new WeeklyWarehouseReport();
        weeklyReport.generateReport("2026-03-09");
        weeklyReport.highlightWeeklyTrends();

        MonthlyWarehouseReport monthlyReport = new MonthlyWarehouseReport();
        monthlyReport.generateReport("March", "2026");
        monthlyReport.compareWithPreviousMonth("March", "February");

        InventoryReport inventoryReport = new InventoryReport();
        inventoryReport.generateFullInventoryReport();
        inventoryReport.reportLowStockItems(20);

        DispatchReport dispatchReport = new DispatchReport();
        dispatchReport.generateDispatchReport("2026-03-15");
        dispatchReport.summarizeTotalDispatched("March 2026");

        // ---- AUDITING ----
        System.out.println("\n--- Auditing ---");
        AuditWarehouseInventory auditWarehouse = new AuditWarehouseInventory();
        auditWarehouse.initiateInventoryAudit();
        auditWarehouse.verifyStockCounts("S01");
        auditWarehouse.identifyDiscrepancies();
        auditWarehouse.generateAuditFindings();
        auditWarehouse.finalizeAudit();

        AuditReceivingOperations auditReceiving = new AuditReceivingOperations();
        auditReceiving.initiateReceivingAudit("March 2026");
        auditReceiving.reviewReceivingRecords("March 2026");
        auditReceiving.verifySupplierCompliance("SUP001");

        AuditDispatchOperations auditDispatch = new AuditDispatchOperations();
        auditDispatch.initiateDispatchAudit("March 2026");
        auditDispatch.flagUnauthorizedDispatches("March 2026");
        auditDispatch.generateDispatchAuditReport("March 2026");

        AuditTransfers auditTransfers = new AuditTransfers();
        auditTransfers.initiateTransferAudit("March 2026");
        auditTransfers.flagIncompleteTransfers("March 2026");
        auditTransfers.generateTransferAuditReport("March 2026");

        AuditLogs auditLogs = new AuditLogs();
        auditLogs.viewAllLogs();
        auditLogs.filterLogsByDate("2026-03-15");
        auditLogs.filterLogsByOperation("DISPATCH");
        auditLogs.exportLogs("PDF");

        System.out.println("\n========================================");
        System.out.println("  SYSTEM DEMONSTRATION COMPLETE         ");
        System.out.println("========================================");
    }
}
