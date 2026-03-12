package Flight_Booking_System_1a.b_Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Flight_Booking_System_1a.a_Entity.P3_Passenger;

public interface P3_Passenger_Repository extends JpaRepository<P3_Passenger, Integer> {

	//4.getPassengerByContectNo
	List<P3_Passenger> findByContectNo(Long phone);
}
