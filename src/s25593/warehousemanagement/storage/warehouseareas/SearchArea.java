package s25593.warehousemanagement.storage.warehouseareas;

public class SearchArea {

    public void searchByID(String areaID) {
        System.out.println("[SearchArea] Searching area by ID: " + areaID);
    }

    public void searchByName(String name) {
        System.out.println("[SearchArea] Searching area by name: " + name);
    }

    public void searchByCapacity(int minCapacity) {
        System.out.println("[SearchArea] Searching areas with minimum capacity: " + minCapacity);
    }

    public void displaySearchResults(String keyword) {
        System.out.println("[SearchArea] Displaying search results for: " + keyword);
    }

    public void validateSearchInput(String input) {
        if (input != null && !input.trim().isEmpty()) {
            System.out.println("[SearchArea] Search input '" + input + "' is valid.");
        } else {
            System.out.println("[SearchArea] ERROR: Search input must not be empty.");
        }
    }
}
