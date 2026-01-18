import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HotelChainTest {
    @Test
    void testHotelChainCreation() {
        HotelChain chain = new HotelChain("Luxury Stays International");
        assertEquals("Luxury Stays International", chain.getName());
        assertTrue(chain.getHotels().isEmpty());
    }

    @Test
    void testAddHotel() {
        HotelChain chain = new HotelChain("Test Chain");
        Hotel hotel = new Hotel("Sea View");
        chain.addHotel(hotel);
        assertEquals(1, chain.getHotels().size());
        assertTrue(chain.getHotels().contains(hotel));
    }

    @Test
    void testAddDuplicateHotel() {
        HotelChain chain = new HotelChain("Test Chain");
        Hotel hotel = new Hotel("Mountain Resort");
        chain.addHotel(hotel);
        assertThrows(IllegalStateException.class, () -> chain.addHotel(hotel));
    }

    @Test
    void testFindHotelByName() {
        HotelChain chain = new HotelChain("Global Hotels");
        Hotel h1 = new Hotel("Hotel Alpha");
        Hotel h2 = new Hotel("Hotel Beta");
        chain.addHotel(h1);
        chain.addHotel(h2);
        
        assertEquals(h1, chain.findHotelByName("Hotel Alpha").orElse(null));
        assertEquals(h2, chain.findHotelByName("Hotel Beta").orElse(null));
        assertTrue(chain.findHotelByName("Unknown").isEmpty());
    }
}