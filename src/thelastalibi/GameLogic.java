
package thelastalibi;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;

public class GameLogic {

    private Map<String, Room> rooms;
    private Inventory inventory;
    private String currentRoomName;

    // Six clues required to finish the investigation
    private static final int TOTAL_CLUES = 6;

    public GameLogic() {
        rooms = new LinkedHashMap<>();
        inventory = new Inventory();

        initializeRooms();

        currentRoomName = "Living Room";
    }

    // Create all game rooms and their objects
    private void initializeRooms() {

        rooms.put("Living Room",
            new Room("Living Room",
                new String[]{"sofa", "table"}));

        rooms.put("Kitchen",
            new Room("Kitchen",
                new String[]{"knife", "cupboard"}));

        rooms.put("Bedroom",
            new Room("Bedroom",
                new String[]{"drawer", "bed"}));

        rooms.put("Study",
            new Room("Study",
                new String[]{"desk", "bookshelf"}));

        rooms.put("Library",
            new Room("Library",
                new String[]{"diary", "book"}));

        rooms.put("Basement",
            new Room("Basement",
                new String[]{"box", "shelf"}));
    }

    // Start a new game
    public void startNewGame() {

        inventory.clearInventory();

        for (Room room : rooms.values()) {
            room.resetRoom();
        }

        currentRoomName = "Living Room";

    }

    // Change the current room
    public boolean changeRoom(String roomName) {

        if (rooms.containsKey(roomName)) {
            currentRoomName = roomName;
            return true;
        }

        return false;
    }

    // Get current room name
    public String getCurrentRoomName() {
        return currentRoomName;
    }

    // Investigate an object in the current room
    public String investigate(String objectId) {

        Room room = rooms.get(currentRoomName);

        if (room.investigateObject(objectId)) {

            return "You investigated: " + objectId;
        }

        return "Object not found in this room.";
    }

    // Add a clue after a puzzle is solved
  public void unlockClue(String clueName) {

    if (clueName != null &&
        !clueName.trim().isEmpty() &&
        inventory.getClueCount() < TOTAL_CLUES) {

        inventory.addClue(clueName);
    }
}
    // Get player inventory
    public List<String> getInventory() {
        return inventory.getInventory();
    }

    // Get all collected clues
    public List<String> getCollectedClues() {
        return inventory.getInventory();
    }

    // Check whether a particular clue is collected
    public boolean hasClue(String clueName) {
        return inventory.hasClue(clueName);
    }

    // Get number of collected clues
    public int getCluesCollected() {
        return inventory.getClueCount();
    }

    // Check whether all six clues are collected
    public boolean canAccuse() {
        return getCluesCollected() == TOTAL_CLUES;
    }

    // Check whether a particular room is explored
    public boolean isRoomExplored(String roomName) {

        if (rooms.containsKey(roomName)) {
            return rooms.get(roomName).isRoomExplored();
        }

        return false;
    }

    // Get exploration status of all rooms
    public Map<String, Boolean> getRoomExplorationStatus() {

        Map<String, Boolean> status = new LinkedHashMap<>();

        for (String roomName : rooms.keySet()) {
            status.put(roomName, isRoomExplored(roomName));
        }

        return status;
    }

    // Get all room names
    public List<String> getRoomNames() {
        return new java.util.ArrayList<>(rooms.keySet());
    }

}
