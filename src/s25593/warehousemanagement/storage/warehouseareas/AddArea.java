package s25593.warehousemanagement.storage.warehouseareas;

public class AddArea {

    public void validateAreaID(String areaID) {
        if (areaID != null && !areaID.trim().isEmpty()) {
            System.out.println("[AddArea] Area ID '" + areaID + "' is valid.");
        } else {
            System.out.println("[AddArea] ERROR: Area ID is invalid.");
        }
    }

    public void validateAreaName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            System.out.println("[AddArea] Area name '" + name + "' is valid.");
        } else {
            System.out.println("[AddArea] ERROR: Area name must not be empty.");
        }
    }

    public void addArea(String areaID, String name) {
        System.out.println("[AddArea] Warehouse area '" + name + "' with ID '" + areaID + "' added.");
    }

    public void confirmAddition(String areaID) {
        System.out.println("[AddArea] Area addition confirmed for ID: " + areaID);
    }

    public void logAddition(String areaID) {
        System.out.println("[AddArea] LOG: Area ID '" + areaID + "' recorded in system.");
    }
}
