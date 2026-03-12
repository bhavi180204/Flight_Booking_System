package Flight_Booking_System_1a.c_DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import Flight_Booking_System_1a.a_Entity.P1_Flight;
import Flight_Booking_System_1a.b_Repository.P1_Flight_Repository;
import Flight_Booking_System_1a.g_Exception.P1_NoRecordAvailableException;
import Flight_Booking_System_1a.g_Exception.P3_IdNotFoundException;


@Repository
public class P1_FlightDao {
	@Autowired
	private P1_Flight_Repository flightRepository;
	
//1.FLIGHT--------------------------------->>
	
	//1.addFlight
	public P1_Flight addFlight(P1_Flight flight) {
		
		return flightRepository.save(flight);
	}
	
	//2.getAllFlight
	public List<P1_Flight> getAllFlight(){
		List<P1_Flight> flight = flightRepository.findAll();
		
		if(!flight.isEmpty()) {
			return flight;
		}
		else {
			throw new P1_NoRecordAvailableException("No Flight Available");
		}
	}

	//3.getFlightById
	public P1_Flight getFlightById(Integer id) {
		
		Optional<P1_Flight> opt = flightRepository.findById(id);
		
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new P3_IdNotFoundException("No flight found by this id");
		}
	}
	
	//4.getFlightSourceAndDestination
	public P1_Flight getFlightSourceAndDestination(String source, String destination) {
		Optional<P1_Flight> opt = flightRepository.findBySourceAndDestination(source, destination);
		
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new P1_NoRecordAvailableException("No fligth found with matching source and destination");
		}
	}
	
	//5.getFlightByAirline
	public List<P1_Flight> findByAirline(String airline) {
		List<P1_Flight> flight = flightRepository.findByAirline(airline);
		
		if(!flight.isEmpty()) {
			return flight;
		}
		else {
			throw new P1_NoRecordAvailableException("No matching Arline flight found");
		}
	}
	
	//6.UpdateFlight
	public P1_Flight updateFlight(P1_Flight flight) {
		Optional<P1_Flight> opt = flightRepository.findById(flight.getId());
		
		//id is null
		if(opt == null) {
			throw new P3_IdNotFoundException("Provide ID not Found");
		}
		else if(opt.isPresent()) {
			return flightRepository.save(flight);
		}
		//id is not matched with existing id like we have 1 to 10 --but they enter 14
		else {
			throw new P3_IdNotFoundException("Invalid Update request (Id does not exist)");
		}
	}
	
	//7.DeleteFlight
	public boolean deleteFlight(Integer id) {
		Optional<P1_Flight> opt = flightRepository.findById(id);
		
		if(opt.isPresent()) {
			flightRepository.delete(opt.get());
			return true;
		}
		else {
			throw new P3_IdNotFoundException("Can't delete Flight (Invalid Id)");
		}
	}
	
}
