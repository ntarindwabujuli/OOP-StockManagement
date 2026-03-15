package s25593.warehousemanagement.storage.warehouseareas;

public class ViewArea {

    public void displayAreaDetails(String areaID) {
        System.out.println("[ViewArea] Displaying details for area ID: " + areaID);
    }

    public void listAllAreas() {
        System.out.println("[ViewArea] Listing all warehouse areas.");
    }

    public void viewAreaSections(String areaID) {
        System.out.println("[ViewArea] Viewing sections within area ID: " + areaID);
    }

    public void viewAreaCapacity(String areaID) {
        System.out.println("[ViewArea] Viewing capacity for area ID: " + areaID);
    }

    public void generateAreaSummary() {
        System.out.println("[ViewArea] Generating warehouse area summary report.");
    }
}
