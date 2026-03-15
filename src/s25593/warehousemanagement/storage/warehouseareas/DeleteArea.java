package s25593.warehousemanagement.storage.warehouseareas;

public class DeleteArea {

    public void validateDeletion(String areaID) {
        if (areaID != null && !areaID.trim().isEmpty()) {
            System.out.println("[DeleteArea] Area ID '" + areaID + "' is eligible for deletion.");
        } else {
            System.out.println("[DeleteArea] ERROR: Cannot delete. Invalid area ID.");
        }
    }

    public void checkAreaOccupancy(String areaID) {
        System.out.println("[DeleteArea] Checking if area ID '" + areaID + "' is unoccupied.");
    }

    public void deleteArea(String areaID) {
        System.out.println("[DeleteArea] Area ID '" + areaID + "' deleted from warehouse.");
    }

    public void confirmDeletion(String areaID) {
        System.out.println("[DeleteArea] Deletion confirmed for area ID: " + areaID);
    }

    public void logDeletion(String areaID) {
        System.out.println("[DeleteArea] LOG: Area ID '" + areaID + "' removal recorded.");
    }
}
