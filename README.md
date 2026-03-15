# Warehouse Management System
**Course:** Object-Oriented Programming in Java  
**Student ID:** 25593

A Java-based Warehouse Management System built using packages, subpackages, and classes to simulate real-world warehouse operations.

## Project Structure

```
src/
└── s25593/
    └── warehousemanagement/
        ├── Main.java
        ├── storage/
        │   ├── products/       : AddProduct, ViewProduct, UpdateProduct, DeleteProduct, SearchProduct
        │   ├── sections/       : AddSection, ViewSection, UpdateSection, DeleteSection, SearchSection
        │   ├── suppliers/      : AddSupplier, ViewSupplier, UpdateSupplier, DeleteSupplier, SearchSupplier
        │   ├── warehouseareas/ : AddArea, ViewArea, UpdateArea, DeleteArea, SearchArea
        │   └── inventory/      : CheckInventory, IncreaseInventory, ReduceInventory, AlertLowInventory, AuditInventory
        └── operations/
            ├── receiving/      : ReceiveGoods, ViewReceivedGoods, UpdateReceivingRecord, CancelReceiving, SearchReceiving
            ├── dispatch/       : DispatchGoods, ViewDispatchRecords, UpdateDispatchRecord, CancelDispatch, SearchDispatch
            ├── transfers/      : CreateTransfer, ViewTransfer, UpdateTransfer, CancelTransfer, SearchTransfer
            ├── reports/        : DailyWarehouseReport, WeeklyWarehouseReport, MonthlyWarehouseReport, InventoryReport, DispatchReport
            └── auditing/       : AuditWarehouseInventory, AuditReceivingOperations, AuditDispatchOperations, AuditTransfers, AuditLogs
```

## Stats
- 1 main package, 2 subpackages, 10 second-level subpackages
- 50 classes, 250 methods
- No instance variables — methods only (as per assignment requirements)

## Validation Logic Implemented
- **Product** : validates ID and name before adding
- **Inventory** : triggers low stock alert when below threshold
- **Receiving** : validates quantity > 0 and supplier exists
- **Dispatch** : verifies product exists and stock is sufficient
- **Transfer** : verifies source section has enough inventory

## How to Run

**Compile:**
```bash
javac -d out $(find src -name "*.java")
```

**Run:**
```bash
java -cp out s25593.warehousemanagement.Main
```
