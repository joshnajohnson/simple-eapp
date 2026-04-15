import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BookingServiceTest {

    BookingService service = new BookingService();

    @Test
    void testBooking() {
        assertEquals("Booking Successful", service.bookSeat(1));
    }

    @Test
    void testDuplicateBooking() {
        service.bookSeat(1);
        assertEquals("Seat already booked", service.bookSeat(1));
    }
}