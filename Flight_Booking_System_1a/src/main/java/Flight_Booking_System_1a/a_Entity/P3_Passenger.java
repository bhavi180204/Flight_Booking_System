package Flight_Booking_System_1a.a_Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class P3_Passenger {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private  int age;
	private String gender;
	private Long contectNo;
	private int seatNumber;
	
	@JsonIgnore
	@JoinColumn
	@ManyToOne
	private P2_Booking booking;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Long getContectNo() {
		return contectNo;
	}

	public void setContectNo(Long contectNo) {
		this.contectNo = contectNo;
	}

	public int getSeatNumber() {
		return seatNumber;
	}

	public void setSeatNumber(int seatNumber) {
		this.seatNumber = seatNumber;
	}

	public P2_Booking getBooking() {
		return booking;
	}

	public void setBooking(P2_Booking booking) {
		this.booking = booking;
	}
}
