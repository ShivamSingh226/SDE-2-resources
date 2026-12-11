package Controllers;

import Entities.Booking;
import Entities.Show;
import Entities.User;
import Service.BookingService;

import java.util.List;
import java.util.UUID;

public class BookingController {
    private final BookingService bookingService;
    public BookingController() {
        this.bookingService = new BookingService();
    }
    public Booking createBooking(User user, Show show, List<Integer> seats){
        return bookingService.bookShows(user,show,seats);
    }
    public Booking getBookingId(UUID id){
        return bookingService.getBooking(id);
    }
    public List<Booking> getBookingsForUser(User user){
        return bookingService.getBookingsForUser(user);
    }
}
