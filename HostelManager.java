import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HostelManager {
    private final List<Room> rooms;

    public HostelManager() {
        rooms = new ArrayList<>();
        for (int roomNumber = 101; roomNumber <= 110; roomNumber++) {
            rooms.add(new Room(roomNumber));
        }
    }

    public List<Room> getRooms() {
        return Collections.unmodifiableList(rooms);
    }

    public Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }
}

