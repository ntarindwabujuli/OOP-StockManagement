package s25593.warehousemanagement.storage.sections;

public class AddSection {

    public void validateSectionID(String sectionID) {
        if (sectionID != null && !sectionID.trim().isEmpty()) {
            System.out.println("[AddSection] Section ID '" + sectionID + "' is valid.");
        } else {
            System.out.println("[AddSection] ERROR: Section ID is invalid.");
        }
    }

    public void validateSectionName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            System.out.println("[AddSection] Section name '" + name + "' is valid.");
        } else {
            System.out.println("[AddSection] ERROR: Section name must not be empty.");
        }
    }

    public void addSection(String sectionID, String name) {
        System.out.println("[AddSection] Section '" + name + "' with ID '" + sectionID + "' added to warehouse.");
    }

    public void confirmAddition(String sectionID) {
        System.out.println("[AddSection] Section addition confirmed for ID: " + sectionID);
    }

    public void logAddition(String sectionID) {
        System.out.println("[AddSection] LOG: Section ID '" + sectionID + "' recorded in system.");
    }
}
