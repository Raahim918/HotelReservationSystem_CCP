import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {
    @Test
    void testRoomCreation() {
        RoomType type = new RoomType(RoomType.RoomKind.DOUBLE, 150.0);
        Room room = new Room(201, type);
        assertEquals(201, room.getRoomNumber());
        assertEquals(type, room.getRoomType());
        assertTrue(room.isAvailable());
    }

    @Test
    void testRoomCreationWithInvalidNumber() {
        RoomType type = new RoomType(RoomType.RoomKind.SINGLE, 100.0);
        assertThrows(IllegalArgumentException.class, () -> new Room(0, type));
        assertThrows(IllegalArgumentException.class, () -> new Room(-101, type));
    }

    @Test
    void testSetAvailability() {
        RoomType type = new RoomType(RoomType.RoomKind.SUITE, 300.0);
        Room room = new Room(301, type);
        room.setAvailable(false);
        assertFalse(room.isAvailable());
        room.setAvailable(true);
        assertTrue(room.isAvailable());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -50.0, -0.01})
    void testRoomWithInvalidPrice(double price) {
        assertThrows(IllegalArgumentException.class, 
            () -> new RoomType(RoomType.RoomKind.SINGLE, price));
    }
}