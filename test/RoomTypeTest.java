import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import static org.junit.jupiter.api.Assertions.*;

public class RoomTypeTest {
    @ParameterizedTest
    @EnumSource(RoomType.RoomKind.class)
    void testRoomTypeCreation(RoomType.RoomKind kind) {
        RoomType type = new RoomType(kind, 100.0);
        assertEquals(kind, type.getKind());
        assertEquals(100.0, type.getPricePerNight(), 0.001);
    }

    @Test
    void testRoomTypeEquality() {
        RoomType type1 = new RoomType(RoomType.RoomKind.DOUBLE, 150.0);
        RoomType type2 = new RoomType(RoomType.RoomKind.DOUBLE, 150.0);
        RoomType type3 = new RoomType(RoomType.RoomKind.SINGLE, 150.0);
        
        assertEquals(type1, type2);
        assertNotEquals(type1, type3);
    }

    @Test
    void testRoomTypeToString() {
        RoomType type = new RoomType(RoomType.RoomKind.SUITE, 300.0);
        String str = type.toString();
        assertTrue(str.contains("SUITE"));
        assertTrue(str.contains("300.0"));
    }
}