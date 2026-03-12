package Flight_Booking_System_1a.c_DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import Flight_Booking_System_1a.a_Entity.P3_Passenger;
import Flight_Booking_System_1a.b_Repository.P3_Passenger_Repository;
import Flight_Booking_System_1a.g_Exception.P1_NoRecordAvailableException;
import Flight_Booking_System_1a.g_Exception.P3_IdNotFoundException;

@Repository
public class P3_PassengerDao {
	
	@Autowired
	private P3_Passenger_Repository PassengerRepository;

//3.PASSENGER-------------------------------------->
	
	//1.addPassenger
    public P3_Passenger addPassenger(P3_Passenger passenger) {
		
		return PassengerRepository.save(passenger);
	}
    
    //2.getAllPassenger
	public List<P3_Passenger> getAllPassenger(){
		List<P3_Passenger> passenger = PassengerRepository.findAll();
		
		if(!passenger.isEmpty()) {
			return passenger;
		}
		else {
			throw new P1_NoRecordAvailableException("No Passenger Available");
		}
	}
	
	//3.getPassengerById
	public P3_Passenger getPassengerById(Integer id) {
		
		Optional<P3_Passenger> opt = PassengerRepository.findById(id);
		
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new P3_IdNotFoundException("No Passenger found by this id");
		}
	}
	
	//4.getPassengerByContectNo
	public List<P3_Passenger> getPassengerByContectNo(Long phone) {
		List<P3_Passenger> passenger = PassengerRepository.findByContectNo(phone);
		
		if(!passenger.isEmpty()) {
			return passenger;
		}
		else {
			throw new P1_NoRecordAvailableException("No matching Passenger   found");
		}
	}
	
	//5.UpdatePassenger
	public P3_Passenger UpdatePassenger(P3_Passenger passenger) {
		Optional<P3_Passenger> opt = PassengerRepository.findById(passenger.getId());
		
		//id is null
		if(opt == null) {
			throw new P3_IdNotFoundException("Provide ID not Found");
		}
		else if(opt.isPresent()) {
			return PassengerRepository.save(passenger);
		}
		//id is not matched with existing id like we have 1 to 10 --but they enter 14
		else {
			throw new P3_IdNotFoundException("Invalid Passenger Update request (Id does not exist)");
		}
	}
	
	//6.getPassengerByFlight
}
