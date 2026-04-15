import java.util.HashMap;
import java.util.Map;

public class BookingService {

    private Map<Integer, Boolean> seats = new HashMap<>();

    public BookingService() {
        // Initialize 5 seats
        for (int i = 1; i <= 5; i++) {
            seats.put(i, false);
        }
    }

    public synchronized String bookSeat(int seatNumber) {

        if (!seats.containsKey(seatNumber)) {
            return "Invalid Seat";
        }

        if (seats.get(seatNumber)) {
            return "Seat already booked";
        }

        seats.put(seatNumber, true);
        return "Booking Successful";
    }

    public boolean isSeatAvailable(int seatNumber) {
        return !seats.getOrDefault(seatNumber, true);
    }
}