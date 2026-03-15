package s25593.warehousemanagement.storage.sections;

public class SearchSection {

    public void searchByID(String sectionID) {
        System.out.println("[SearchSection] Searching section by ID: " + sectionID);
    }

    public void searchByName(String name) {
        System.out.println("[SearchSection] Searching section by name: " + name);
    }

    public void searchByArea(String area) {
        System.out.println("[SearchSection] Searching sections in area: " + area);
    }

    public void displaySearchResults(String keyword) {
        System.out.println("[SearchSection] Displaying search results for: " + keyword);
    }

    public void validateSearchInput(String input) {
        if (input != null && !input.trim().isEmpty()) {
            System.out.println("[SearchSection] Search input '" + input + "' is valid.");
        } else {
            System.out.println("[SearchSection] ERROR: Search input must not be empty.");
        }
    }
}
