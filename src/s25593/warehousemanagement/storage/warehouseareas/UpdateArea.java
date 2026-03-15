package s25593.warehousemanagement.storage.warehouseareas;

public class UpdateArea {

    public void validateUpdateRequest(String areaID) {
        if (areaID != null && !areaID.trim().isEmpty()) {
            System.out.println("[UpdateArea] Update request valid for area ID: " + areaID);
        } else {
            System.out.println("[UpdateArea] ERROR: Invalid area ID for update.");
        }
    }

    public void updateAreaName(String areaID, String newName) {
        System.out.println("[UpdateArea] Area ID '" + areaID + "' name updated to '" + newName + "'.");
    }

    public void updateAreaCapacity(String areaID, int newCapacity) {
        System.out.println("[UpdateArea] Area ID '" + areaID + "' capacity updated to " + newCapacity + ".");
    }

    public void confirmUpdate(String areaID) {
        System.out.println("[UpdateArea] Update confirmed for area ID: " + areaID);
    }

    public void logUpdate(String areaID) {
        System.out.println("[UpdateArea] LOG: Update recorded for area ID: " + areaID);
    }
}
