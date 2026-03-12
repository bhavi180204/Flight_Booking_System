package Flight_Booking_System_1a.c_DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import Flight_Booking_System_1a.a_Entity.P2_Booking;
import Flight_Booking_System_1a.b_Repository.P2_Booking_Repository;
import Flight_Booking_System_1a.g_Exception.P1_NoRecordAvailableException;
import Flight_Booking_System_1a.g_Exception.P3_IdNotFoundException;


@Repository
public class P2_BookingDao {
	
	@Autowired
	private P2_Booking_Repository bookingRepository;
	
//2.BOOKING----------------------------------->>
	
		
	//1.CreateBooking
	public P2_Booking createBooking(P2_Booking booking) {
		
		return bookingRepository.save(booking);
	}
	
	//2.getAllBooking
	public List<P2_Booking> getAllBooking(){
		List<P2_Booking> booking = bookingRepository.findAll();
		
		if(!booking.isEmpty()) {
			return booking;
		}
		else {
			throw new P1_NoRecordAvailableException("No Booking Available");
		}
	}
	
	//3.getBookingById
	public P2_Booking getBookingById(Integer id) {
		
		Optional<P2_Booking> opt = bookingRepository.findById(id);
		
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new P3_IdNotFoundException("No flight found by this id");
		}
	}

	//4.getBookingByFlight
	public P2_Booking findByFlightId(Integer flightId) {
		
		Optional<P2_Booking> opt = bookingRepository.findByFlightId(flightId);
		
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new P1_NoRecordAvailableException("No Booking of this flight id are available");
		}
	}
	
	//5.getBookingByDate
	public List<P2_Booking> getBookingByDate(String bookingDate) {
		List<P2_Booking> booking = bookingRepository.findByBookingDate(bookingDate);
		
		if(!booking.isEmpty()) {
			return booking;
		}
		else {
			throw new P1_NoRecordAvailableException("No bookingDate are available");
		}
	}
	
	//6.getBookingByStatus
	public List<P2_Booking> getBookingByStatus(String status) {
		List<P2_Booking> booking = bookingRepository.findByStatus(status);
			
		if(!booking.isEmpty()) {
				return booking;
		}
		else {
				throw new P1_NoRecordAvailableException("No status booking are available");
		}
	}
	
	//7.gettAllPassengersInABooking
	
	//8.getPaymentDetailsOfABooking
	
	//9.updateBookingStatus
	public P2_Booking updateBookingStatus(P2_Booking booking) {
		Optional<P2_Booking> opt = bookingRepository.findById(booking.getId());
		
		//id is null
		if(opt == null) {
			throw new P3_IdNotFoundException("Provide ID not Found");
		}
		else if(opt.isPresent()) {
			return bookingRepository.save(booking);
		}
		//id is not matched with existing id like we have 1 to 10 --but they enter 14
		else {
			throw new P3_IdNotFoundException("Invalid Update request (Id does not exist)");
		}
	}	
	
	//10.deleteBooking
	public boolean deleteBooking(Integer id) {
		Optional<P2_Booking> opt = bookingRepository.findById(id);
			
		if(opt.isPresent()) {
			bookingRepository.delete(opt.get());
			return true;
		}
		else {
				throw new P3_IdNotFoundException("Can't delete Booking (Invalid Id)");
		}
	}
	
}
