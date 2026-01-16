import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String name;
    private List<Room> rooms;

    public Hotel(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Hotel name cannot be empty");
        }
        this.name = name;
        this.rooms = new ArrayList<>();
    }

    // Add room to hotel
    public void addRoom(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        rooms.add(room);
    }

    // Check room availability
    public boolean isRoomAvailable(int roomNumber) {
        for (Room room : rooms) {
            if (room.getNumber() == roomNumber) {
                return true;
            }
        }
        return false;
    }

    // Get all rooms
    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    // Get specific room by number
    public Room getRoomByNumber(int roomNumber) {
        for (Room room : rooms) {
            if (room.getNumber() == roomNumber) {
                return room;
            }
        }
        throw new IllegalArgumentException("Room not found: " + roomNumber);
    }

    public String getName() {
        return name;
    }

    public int getTotalRooms() {
        return rooms.size();
    }
}