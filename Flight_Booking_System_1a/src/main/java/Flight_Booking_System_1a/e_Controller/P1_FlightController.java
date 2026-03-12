package Flight_Booking_System_1a.e_Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Flight_Booking_System_1a.a_Entity.P1_Flight;
import Flight_Booking_System_1a.d_Service.P1_FlightService;
import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;

//@CrossOrigin(origins="*")
//   or better use this //MOST IMPORTANT-->
@CrossOrigin(origins="http://127.0.0.1:5500") //---> Allow my API to be used by any website.


@RestController
@RequestMapping("/flight")
public class P1_FlightController {
	
	@Autowired
	private P1_FlightService flightService;
	

//1.FLIGHT--------------------------------->>
	
	//1.addFlight
	@PostMapping
	public ResponseEntity<P1_ResponseStructure<P1_Flight>> addFlight(@RequestBody P1_Flight flight){
		
		return flightService.addFlight(flight);
	}

	//2.getAllFlight
	@GetMapping
	public ResponseEntity<P1_ResponseStructure<List<P1_Flight>>> getAllFlights(){
		
		return flightService.getAllFlight();
		
	}
	
	//3.getFlightById
	@GetMapping("/{id}")
	public ResponseEntity<P1_ResponseStructure<P1_Flight>> getFlightById(@PathVariable Integer id){
		
		return flightService.getFlightById(id);
		
	}
	
	//4.getFlightSourceAndDestination
	@GetMapping("SourceAndDestination/{source}/{destination}")
	public ResponseEntity<P1_ResponseStructure<P1_Flight>> getFlightSourceAndDestination(@PathVariable String source,@PathVariable String destination){
		
		return flightService.getFlightSourceAndDestination(source,destination);
	}
	
	//5.getFlightByAirline
	@GetMapping("airline/{airline}")
	public ResponseEntity<P1_ResponseStructure<List<P1_Flight>>> findByAirline(@PathVariable String airline ){
		
		return flightService.findByAirline(airline);
	}
	
	//6.UpdateFlight
	@PutMapping
	public ResponseEntity<P1_ResponseStructure<P1_Flight>> updateFlight(@RequestBody P1_Flight flight) { 
		
		return flightService.updateFlight(flight);
	}
	
	//7.DeleteFlight
	@DeleteMapping("/{id}")
	public ResponseEntity<P1_ResponseStructure<String>> deleteFlight(@PathVariable Integer id) {
	
		return flightService.deleteFlight(id);
	}	
	
}
