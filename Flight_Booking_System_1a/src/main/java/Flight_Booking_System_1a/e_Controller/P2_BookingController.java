package Flight_Booking_System_1a.e_Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Flight_Booking_System_1a.a_Entity.P2_Booking;
import Flight_Booking_System_1a.d_Service.P2_BookingService;
import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;

@RestController
@RequestMapping("/booking")
public class P2_BookingController {
	
	@Autowired
	private P2_BookingService bookingService;
	
//2.BOOKING----------------------------------->>
	
	//1.createBooking
	@PostMapping
	public ResponseEntity<P1_ResponseStructure<P2_Booking>> createBooking(@RequestBody P2_Booking booking){
		
		return bookingService.createBooking(booking);
	}
	
	//2.getAllBooking
	@GetMapping
	public ResponseEntity<P1_ResponseStructure<List<P2_Booking>>> getAllBooking(){
		
		return bookingService.getAllBooking();
		
	}
	
	//3.getBookingById
	@GetMapping("/{id}")
	public ResponseEntity<P1_ResponseStructure<P2_Booking>> getBookingById(@PathVariable Integer id){
		
		return bookingService.getBookingById(id);
		
	}
	
	//4.getBookingByFlight (---------xxxx--------)
	@GetMapping("/getBookingByFlight/{id}")
	public ResponseEntity<P1_ResponseStructure<P2_Booking>> getBookingByFlight(@PathVariable Integer flightId){
		
		return bookingService.findByFlightId(flightId);
		
	}

    //5.getBookingByDate
	@GetMapping("/getBookingByDate/{bookingDate}")
	public ResponseEntity<P1_ResponseStructure<List<P2_Booking>>> getBookingByDate(@PathVariable String bookingDate){
		
		return bookingService.getBookingByDate(bookingDate);
	}
	
	//6.getBookingByStatus
	@GetMapping("/getBookingByStatus/{status}")
	public ResponseEntity<P1_ResponseStructure<List<P2_Booking>>> getBookingByStatus(@PathVariable String status){
		
		return bookingService.getBookingByStatus(status);
	}
	
	//7.gettAllPassengersInABooking

	
	//8.getPaymentDetailsOfABooking
	
	//9.updateBookingStatus
	@PutMapping("/updateBookingStatus")
	public ResponseEntity<P1_ResponseStructure<P2_Booking>> updateBookingStatus(@RequestBody P2_Booking booking) { 
		
		return bookingService.updateBookingStatus(booking);
	}
	
	//10.deleteBooking
	@DeleteMapping("/{id}")
	public ResponseEntity<P1_ResponseStructure<String>> deleteBooking(@PathVariable Integer id) {
	
		return bookingService.deleteBooking(id);
	}
}
