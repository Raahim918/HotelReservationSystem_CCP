public class Room {
    private int number;
    private RoomType roomType;

    public Room(int number, RoomType roomType) {
        if (number <= 0) {
            throw new IllegalArgumentException("Room number must be positive");
        }
        if (roomType == null) {
            throw new IllegalArgumentException("Room type cannot be null");
        }
        this.number = number;
        this.roomType = roomType;
    }

    public int getNumber() {
        return number;
    }

    public RoomType getRoomType() {
        return roomType;
    }
}