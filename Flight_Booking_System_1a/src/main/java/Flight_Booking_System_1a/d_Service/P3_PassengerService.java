package Flight_Booking_System_1a.d_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Flight_Booking_System_1a.a_Entity.P3_Passenger;
import Flight_Booking_System_1a.c_DAO.P3_PassengerDao;
import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;

@Service
public class P3_PassengerService {
	
	@Autowired
	private P3_PassengerDao passengerDao;
	
//3.PASSENGER-------------------------------------->
	
	//1.addPassenger
    public ResponseEntity<P1_ResponseStructure<P3_Passenger>> addPassenger(P3_Passenger passenger){
		
		P1_ResponseStructure<P3_Passenger> response = new P1_ResponseStructure<P3_Passenger>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Passenger is added sucessfully");
		response.setData(passengerDao.addPassenger(passenger));
		
		return new ResponseEntity<P1_ResponseStructure<P3_Passenger>>(response,HttpStatus.CREATED);
	}

    //2.getAllPassenger
	public ResponseEntity<P1_ResponseStructure<List<P3_Passenger>>> getAllPassenger(){
		
		P1_ResponseStructure<List<P3_Passenger>> response = new P1_ResponseStructure<List<P3_Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("All Passenger details");
        response.setData(passengerDao.getAllPassenger());
        
		return new ResponseEntity<P1_ResponseStructure<List<P3_Passenger>>>(response,HttpStatus.OK);
	}
	

	  //3.getPassengerById
	public ResponseEntity<P1_ResponseStructure<P3_Passenger>> getPassengerById(Integer id){
		
		P1_ResponseStructure<P3_Passenger> response= new P1_ResponseStructure<P3_Passenger>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Found 	Passenger by id");
		response.setData(passengerDao.getPassengerById(id));
		
		return new ResponseEntity<P1_ResponseStructure<P3_Passenger>>(response,HttpStatus.OK);
		
	}
	
	//4.getPassengerByContectNo
	 public ResponseEntity<P1_ResponseStructure<List<P3_Passenger>>> getPassengerByContectNo(Long phone){
			
		P1_ResponseStructure<List<P3_Passenger>> response = new P1_ResponseStructure<List<P3_Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching Passenger found");
		response.setData(passengerDao.getPassengerByContectNo(phone));
				
		return new ResponseEntity<P1_ResponseStructure<List<P3_Passenger>>>(response, HttpStatus.OK);
	}
	 
	//5.UpdatePassenger
	 public ResponseEntity<P1_ResponseStructure<P3_Passenger>> UpdatePassenger(P3_Passenger passenger){
			
		P1_ResponseStructure<P3_Passenger> response = new P1_ResponseStructure<P3_Passenger>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger is Updated by Id : " + passenger.getId());
		response.setData(passengerDao.UpdatePassenger(passenger));
			
		return new ResponseEntity<P1_ResponseStructure<P3_Passenger>>(response, HttpStatus.OK);
	}
	 
	//6.getPassengerByFlight

}
