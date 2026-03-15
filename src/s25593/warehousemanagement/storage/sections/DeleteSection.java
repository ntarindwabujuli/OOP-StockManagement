package s25593.warehousemanagement.storage.sections;

public class DeleteSection {

    public void validateDeletion(String sectionID) {
        if (sectionID != null && !sectionID.trim().isEmpty()) {
            System.out.println("[DeleteSection] Section ID '" + sectionID + "' is eligible for deletion.");
        } else {
            System.out.println("[DeleteSection] ERROR: Cannot delete. Invalid section ID.");
        }
    }

    public void checkSectionContents(String sectionID) {
        System.out.println("[DeleteSection] Checking if section ID '" + sectionID + "' is empty before deletion.");
    }

    public void deleteSection(String sectionID) {
        System.out.println("[DeleteSection] Section ID '" + sectionID + "' deleted from warehouse.");
    }

    public void confirmDeletion(String sectionID) {
        System.out.println("[DeleteSection] Deletion confirmed for section ID: " + sectionID);
    }

    public void logDeletion(String sectionID) {
        System.out.println("[DeleteSection] LOG: Section ID '" + sectionID + "' removal recorded.");
    }
}
