package s25593.warehousemanagement.storage.sections;

public class ViewSection {

    public void displaySectionDetails(String sectionID) {
        System.out.println("[ViewSection] Displaying details for section ID: " + sectionID);
    }

    public void listAllSections() {
        System.out.println("[ViewSection] Listing all warehouse sections.");
    }

    public void viewSectionCapacity(String sectionID) {
        System.out.println("[ViewSection] Viewing capacity for section ID: " + sectionID);
    }

    public void filterSectionsByArea(String area) {
        System.out.println("[ViewSection] Filtering sections by area: " + area);
    }

    public void generateSectionSummary() {
        System.out.println("[ViewSection] Generating section summary report.");
    }
}
