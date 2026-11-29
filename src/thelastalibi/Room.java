package thelastalibi;
import java.util.HashSet;
import java.util.Set;

public class Room {

    private String roomName;
    private Set<String> objects;
    private Set<String> investigatedObjects;

    public Room(String roomName, String[] objects) {
        this.roomName = roomName;

        this.objects = new HashSet<>();
        this.investigatedObjects = new HashSet<>();

        for (String object : objects) {
            this.objects.add(object);
        }
    }

    public String getRoomName() {
        return roomName;
    }

    public boolean investigateObject(String objectId) {

        if (objects.contains(objectId)) {
            investigatedObjects.add(objectId);
            return true;
        }

        return false;
    }

    public boolean isRoomExplored() {
        return investigatedObjects.containsAll(objects);
    }

    public boolean isObjectInvestigated(String objectId) {
        return investigatedObjects.contains(objectId);
    }

    public Set<String> getInvestigatedObjects() {
        return new HashSet<>(investigatedObjects);
    }

    public void resetRoom() {
        investigatedObjects.clear();
    }
}
