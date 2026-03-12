package Flight_Booking_System_1a.e_Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Flight_Booking_System_1a.a_Entity.P3_Passenger;
import Flight_Booking_System_1a.d_Service.P3_PassengerService;
import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;

@RestController
@RequestMapping("/passenger")
public class P3_PassengerController {
	
	@Autowired
	private P3_PassengerService passengerService;
	
//3.PASSENGER-------------------------------------->
	
	//1.addPassenger
	@PostMapping
    public ResponseEntity<P1_ResponseStructure<P3_Passenger>> addPassenger(@RequestBody P3_Passenger passenger){
		
		return passengerService.addPassenger(passenger);
	}

   //2.getAllPassenger
   @GetMapping
   public ResponseEntity<P1_ResponseStructure<List<P3_Passenger>>> getAllPassenger(){
		
		return passengerService.getAllPassenger();
		
   }
   
   //3.getPassengerById
	@GetMapping("/{id}")
	public ResponseEntity<P1_ResponseStructure<P3_Passenger>> getPassengerById(@PathVariable Integer id){
		
		return passengerService.getPassengerById(id);
		
	}
	
	//4.getPassengerByContectNo
	@GetMapping("/getPassengerByContectNo/{phone}")
	public ResponseEntity<P1_ResponseStructure<List<P3_Passenger>>> getPassengerByContectNo(@PathVariable Long phone ){
		
		return passengerService.getPassengerByContectNo(phone);
	}
	
	//5.UpdatePassenger
	@PutMapping
	public ResponseEntity<P1_ResponseStructure<P3_Passenger>> UpdatePassenger(@RequestBody P3_Passenger passenger) { 
		
		return passengerService.UpdatePassenger(passenger);
	}
	
	//6.getPassengerByFlight
	
}
