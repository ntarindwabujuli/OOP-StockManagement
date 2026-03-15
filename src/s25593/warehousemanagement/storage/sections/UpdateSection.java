package s25593.warehousemanagement.storage.sections;

public class UpdateSection {

    public void validateUpdateRequest(String sectionID) {
        if (sectionID != null && !sectionID.trim().isEmpty()) {
            System.out.println("[UpdateSection] Update request valid for section ID: " + sectionID);
        } else {
            System.out.println("[UpdateSection] ERROR: Invalid section ID for update.");
        }
    }

    public void updateSectionName(String sectionID, String newName) {
        System.out.println("[UpdateSection] Section ID '" + sectionID + "' name updated to '" + newName + "'.");
    }

    public void updateSectionCapacity(String sectionID, int newCapacity) {
        System.out.println("[UpdateSection] Section ID '" + sectionID + "' capacity updated to " + newCapacity + ".");
    }

    public void confirmUpdate(String sectionID) {
        System.out.println("[UpdateSection] Update confirmed for section ID: " + sectionID);
    }

    public void logUpdate(String sectionID) {
        System.out.println("[UpdateSection] LOG: Update recorded for section ID: " + sectionID);
    }
}
