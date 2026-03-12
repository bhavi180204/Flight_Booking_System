package Flight_Booking_System_1a.a_Entity;


import java.util.List;

import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class P2_Booking {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@UpdateTimestamp
	private String bookingDate;
	private String status;
	
	@JoinColumn
	@ManyToOne
	private P1_Flight flight;

	@OneToMany(mappedBy = "booking",cascade = CascadeType.ALL)
	private List<P3_Passenger> passenger; 
	
	@JoinColumn
	@OneToOne(cascade = CascadeType.ALL)
	private P4_Payment payment;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public P1_Flight getFlight() {
		return flight;
	}

	public void setFlight(P1_Flight flight) {
		this.flight = flight;
	}

	public List<P3_Passenger> getPassenger() {
		return passenger;
	}

	public void setPassenger(List<P3_Passenger> passenger) {
		this.passenger = passenger;
	}

	public P4_Payment getPayment() {
		return payment;
	}

	public void setPayment(P4_Payment payment) {
		this.payment = payment;
	}
    
}
