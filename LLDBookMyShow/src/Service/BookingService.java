package Service;

import Entities.Booking;
import Entities.Payment;
import Entities.Show;
import Entities.User;
import Enums.PaymentStatus;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class BookingService {
    HashMap<UUID, Booking> bookings=new HashMap<>();

    public Booking bookShows(User user, Show show, List<Integer> seats){
        if(!show.lockSeats(seats)){
            throw new RuntimeException("Seats unavailable");
        }
        Payment payment=new Payment(PaymentStatus.SUCCESS);
        if(payment.getPaymentStatus()==PaymentStatus.SUCCESS){
            show.confirmSeats(seats);
            Booking booking=new Booking(seats,user,show,payment);
            bookings.put(booking.getBookingId(),booking);
            return booking;
        }else{
            show.releaseSeats(seats);
            throw new RuntimeException("Payment not successful");
        }

    }
    public Booking getBooking(UUID id){
        return bookings.get(id);
    }
    public List<Booking> getBookingsForUser(User user){
        return bookings.values().stream().filter(a->a.getUser().equals(user)).toList();
    }
}
