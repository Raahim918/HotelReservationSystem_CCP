import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class HotelTest {
    @Test
    void testHotelCreation() {
        Hotel hotel = new Hotel("Grand Plaza");
        assertEquals("Grand Plaza", hotel.getName());
        assertTrue(hotel.getRooms().isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "\n", "\t"})
    void testHotelCreationWithInvalidName(String name) {
        assertThrows(IllegalArgumentException.class, () -> new Hotel(name));
    }

    @Test
    void testAddRoom() {
        Hotel hotel = new Hotel("Test Hotel");
        Room room = new Room(101, new RoomType(RoomType.RoomKind.SINGLE, 100.0));
        hotel.addRoom(room);
        assertEquals(1, hotel.getRooms().size());
    }

    @Test
    void testAddDuplicateRoom() {
        Hotel hotel = new Hotel("Test Hotel");
        Room room = new Room(101, new RoomType(RoomType.RoomKind.SINGLE, 100.0));
        hotel.addRoom(room);
        assertThrows(IllegalStateException.class, () -> hotel.addRoom(room));
    }
}