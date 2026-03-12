package Flight_Booking_System_1a.b_Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Flight_Booking_System_1a.a_Entity.P4_Payment;


public interface P4_Payment_Repository extends JpaRepository<P4_Payment, Integer>{

	//4.getPaymentByStatus
	List<P4_Payment> findByStatus(String status);
	
	//5.getPaymentByModeOfTransaction
	List<P4_Payment> findByModeOfTransaction(String modeOfTransaction);
	
	//7.updatePaymentStatus
	
	//8.fetchPaymentWhereAmountIsGreaterThanAParticularValue
	List<P4_Payment> findByAmountGreaterThan(Double amount);
}
