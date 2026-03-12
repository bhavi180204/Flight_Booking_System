package Flight_Booking_System_1a.d_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Flight_Booking_System_1a.a_Entity.P2_Booking;
import Flight_Booking_System_1a.c_DAO.P2_BookingDao;
import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;


@Service
public class P2_BookingService {
	
	@Autowired
	private P2_BookingDao bookingDao;
	
//2.BOOKING----------------------------------->>
	
	//1.CreateBooking
	public ResponseEntity<P1_ResponseStructure<P2_Booking>> createBooking(P2_Booking booking){
		
		P1_ResponseStructure<P2_Booking> response = new P1_ResponseStructure<P2_Booking>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight is booked sucessfully");
		response.setData(bookingDao.createBooking(booking));
		
		return new ResponseEntity<P1_ResponseStructure<P2_Booking>>(response,HttpStatus.CREATED);
	}

	//2.getAllBooking
	public ResponseEntity<P1_ResponseStructure<List<P2_Booking>>> getAllBooking(){
		
		P1_ResponseStructure<List<P2_Booking>> response = new P1_ResponseStructure<List<P2_Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("All Booking details");
        response.setData(bookingDao.getAllBooking());
        
		return new ResponseEntity<P1_ResponseStructure<List<P2_Booking>>>(response,HttpStatus.OK);
	}
	
	//3.getBookingById
	public ResponseEntity<P1_ResponseStructure<P2_Booking>> getBookingById(Integer id){
		
		P1_ResponseStructure<P2_Booking> response= new P1_ResponseStructure<P2_Booking>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Found Booking details by id");
		response.setData(bookingDao.getBookingById(id));
		
		return new ResponseEntity<P1_ResponseStructure<P2_Booking>>(response,HttpStatus.OK);
		
	}
	
	//4.getBookingByFlight
	public ResponseEntity<P1_ResponseStructure<P2_Booking>> findByFlightId(Integer flightId){
		
		P1_ResponseStructure<P2_Booking> response= new P1_ResponseStructure<P2_Booking>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Found Booking details by id");
		response.setData(bookingDao.findByFlightId(flightId));
		
		return new ResponseEntity<P1_ResponseStructure<P2_Booking>>(response,HttpStatus.OK);
		
	}
	
	 //5.getBookingByDate
	 public ResponseEntity<P1_ResponseStructure<List<P2_Booking>>> getBookingByDate(String Author){
			
		P1_ResponseStructure<List<P2_Booking>> response = new P1_ResponseStructure<List<P2_Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching record retrieved");
		response.setData(bookingDao.getBookingByDate(Author));
				
		return new ResponseEntity<P1_ResponseStructure<List<P2_Booking>>>(response, HttpStatus.OK);
	}
	 
	 //6.getBookingByStatus
	 public ResponseEntity<P1_ResponseStructure<List<P2_Booking>>> getBookingByStatus(String status){
			
		P1_ResponseStructure<List<P2_Booking>> response = new P1_ResponseStructure<List<P2_Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching record retrieved");
		response.setData(bookingDao.getBookingByStatus(status));
				
		return new ResponseEntity<P1_ResponseStructure<List<P2_Booking>>>(response, HttpStatus.OK);
	}
	 
	//7.getAllPassengersInABooking

	 
	//8.getPaymentDetailsOfABooking
	 
	//9.updateBookingStatus
	 public ResponseEntity<P1_ResponseStructure<P2_Booking>> updateBookingStatus(P2_Booking booking){
			
			P1_ResponseStructure<P2_Booking> response = new P1_ResponseStructure<P2_Booking>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight Status is Updated by Id ");
			response.setData(bookingDao.updateBookingStatus(booking));
				
			return new ResponseEntity<P1_ResponseStructure<P2_Booking>>(response, HttpStatus.OK);
	}
    
	//10.deleteBooking
	public ResponseEntity<P1_ResponseStructure<String>> deleteBooking(Integer id){

		   P1_ResponseStructure<String> response = new P1_ResponseStructure<>();
				
		   if(bookingDao.deleteBooking(id)) {
			     response.setStatusCode(HttpStatus.OK.value());
			     response.setMessage("Booking deleted successfully");
			     response.setData("Booking has been removed!");
		   }
		   
			return new ResponseEntity<P1_ResponseStructure<String>>(response, HttpStatus.OK);
     }
}
