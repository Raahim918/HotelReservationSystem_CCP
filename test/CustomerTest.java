import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {
    @Test
    void testCustomerCreation() {
        Customer cust = new Customer("John Doe", "john@email.com");
        assertEquals("John Doe", cust.getName());
        assertEquals("john@email.com", cust.getEmail());
    }

    @Test
    void testCustomerInvalidEmail() {
        assertThrows(IllegalArgumentException.class, 
            () -> new Customer("John", "invalid-email"));
    }
}