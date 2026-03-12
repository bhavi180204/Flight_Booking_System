package Flight_Booking_System_1a.b_Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import Flight_Booking_System_1a.a_Entity.P2_Booking;


public interface P2_Booking_Repository extends JpaRepository<P2_Booking, Integer> {

   //4.getBookingByFlight
   Optional<P2_Booking> findByFlightId(Integer flightId);
   
   //5.getBookingByDate
   List<P2_Booking> findByBookingDate(String bookingDate);
   
   //6.getBookingByStatus
   List<P2_Booking> findByStatus(String status);

   //7.gettAllPassengersInABooking
   
   //8.getPaymentDetailsOfABooking
   
   
   
}
