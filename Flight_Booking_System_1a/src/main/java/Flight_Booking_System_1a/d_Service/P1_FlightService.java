package Flight_Booking_System_1a.d_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Flight_Booking_System_1a.a_Entity.P1_Flight;
import Flight_Booking_System_1a.c_DAO.P1_FlightDao;
import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;


@Service
public class P1_FlightService {
	
	@Autowired
	private P1_FlightDao flightDao;
	
//1.FLIGHT--------------------------------->>
	
	//1.addFlight
	public ResponseEntity<P1_ResponseStructure<P1_Flight>> addFlight(P1_Flight flight){
		
		P1_ResponseStructure<P1_Flight> response = new P1_ResponseStructure<P1_Flight>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight is added sucessfully");
		response.setData(flightDao.addFlight(flight));
		
		return new ResponseEntity<P1_ResponseStructure<P1_Flight>>(response,HttpStatus.CREATED);
	}

	//2.getAllFlight
	public ResponseEntity<P1_ResponseStructure<List<P1_Flight>>> getAllFlight(){
		
		P1_ResponseStructure<List<P1_Flight>> response = new P1_ResponseStructure<List<P1_Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("All flights details");
        response.setData(flightDao.getAllFlight());
        
		return new ResponseEntity<P1_ResponseStructure<List<P1_Flight>>>(response,HttpStatus.OK);
	}
	
	//3.getFlightById
	public ResponseEntity<P1_ResponseStructure<P1_Flight>> getFlightById(Integer id){
		
		P1_ResponseStructure<P1_Flight> response= new P1_ResponseStructure<P1_Flight>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Found Flight by id");
		response.setData(flightDao.getFlightById(id));
		
		return new ResponseEntity<P1_ResponseStructure<P1_Flight>>(response,HttpStatus.OK);
		
	}
	
	//4.getFlightSourceAndDestination
	public ResponseEntity<P1_ResponseStructure<P1_Flight>> getFlightSourceAndDestination(String source, String destination){
		
		P1_ResponseStructure<P1_Flight> response = new P1_ResponseStructure<P1_Flight>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Found flight by matching source and destination");
		response.setData(flightDao.getFlightSourceAndDestination(source, destination));
		
		return new ResponseEntity<P1_ResponseStructure<P1_Flight>>(response, HttpStatus.OK);
	}
	
	//5.getFlightByAirline
	 public ResponseEntity<P1_ResponseStructure<List<P1_Flight>>> findByAirline(String airline){
			
		P1_ResponseStructure<List<P1_Flight>> response = new P1_ResponseStructure<List<P1_Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching airline flight found");
		response.setData(flightDao.findByAirline(airline));
				
		return new ResponseEntity<P1_ResponseStructure<List<P1_Flight>>>(response, HttpStatus.OK);
	}
	 
	//6.UpdateFlight
	 public ResponseEntity<P1_ResponseStructure<P1_Flight>> updateFlight(P1_Flight flight){
			
		P1_ResponseStructure<P1_Flight> response = new P1_ResponseStructure<P1_Flight>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flight is Updated by Id : " + flight.getId());
		response.setData(flightDao.updateFlight(flight));
			
		return new ResponseEntity<P1_ResponseStructure<P1_Flight>>(response, HttpStatus.OK);
	}

	//7.DeleteFlight
	 public ResponseEntity<P1_ResponseStructure<String>> deleteFlight(Integer id){

	   P1_ResponseStructure<String> response = new P1_ResponseStructure<>();
			
	   if(flightDao.deleteFlight(id)) {
		     response.setStatusCode(HttpStatus.OK.value());
		     response.setMessage("Flight deleted successfully");
		     response.setData("Flight has been removed!");
	   }
	   
		return new ResponseEntity<P1_ResponseStructure<String>>(response, HttpStatus.OK);
	 }
}