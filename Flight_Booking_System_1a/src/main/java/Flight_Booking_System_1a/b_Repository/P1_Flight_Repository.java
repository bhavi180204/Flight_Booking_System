package Flight_Booking_System_1a.b_Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import Flight_Booking_System_1a.a_Entity.P1_Flight;

public interface P1_Flight_Repository extends JpaRepository<P1_Flight,Integer> {

	//4.getFlightSourceAndDestination
	Optional<P1_Flight>    findBySourceAndDestination(String source,String destination);
	
	//5.getFlightByAirline
	List<P1_Flight> findByAirline(String airline);
	
	//6
}

