package Flight_Booking_System_1a.c_DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import Flight_Booking_System_1a.a_Entity.P4_Payment;
import Flight_Booking_System_1a.b_Repository.P4_Payment_Repository;
import Flight_Booking_System_1a.g_Exception.P1_NoRecordAvailableException;
import Flight_Booking_System_1a.g_Exception.P3_IdNotFoundException;

@Repository
public class P4_PaymentDao {
	
	@Autowired
	private P4_Payment_Repository paymentRepository;

//4.PAYMENT--------------------------------->
	
	//1.recordPayment
	public P4_Payment recordPaymnet(P4_Payment payment) {
		
		return paymentRepository.save(payment);
	}

	//2.getAllPayment
	public List<P4_Payment> getAllPayment(){
		List<P4_Payment> payment = paymentRepository.findAll();
		
		if(!payment.isEmpty()) {
			return payment;
		}
		else {
			throw new P1_NoRecordAvailableException("No payment Available");
		}
	}
	
	//3.getPaymentById
	public P4_Payment getPaymentById(Integer id) {
		
		Optional<P4_Payment> opt = paymentRepository.findById(id);
		
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new P3_IdNotFoundException("No payment found by this id");
		}
	}
	
	//4.getPaymentByStatus
	public List<P4_Payment> getPaymentByStatus(String status) {
		List<P4_Payment> payment = paymentRepository.findByStatus(status);
		
		if(!payment.isEmpty()) {
			return payment;
		}
		else {
			throw new P1_NoRecordAvailableException("No matching payment status found");
		}
	}
	
	//5.getPaymentByModeOfTransaction
	public List<P4_Payment> getPaymentByModeOfTransaction(String modeOfTransaction) {
		List<P4_Payment> payment = paymentRepository.findByModeOfTransaction(modeOfTransaction);
		
		if(!payment.isEmpty()) {
			return payment;
		}
		else {
			throw new P1_NoRecordAvailableException("No matching payment modeOfTransaction found");
		}
	}
	
	//6.getPaymentByBooking
	
	//7.updatePaymentStatus
	
	//8.fetchPaymentWhereAmountIsGreaterThanAParticularValue
	public List<P4_Payment> fetchPaymentWhereAmountIsGreaterThanAParticularValue(Double amount) {
		List<P4_Payment> payment = paymentRepository.findByAmountGreaterThan(amount);
		
		if(!payment.isEmpty()) {
			return payment;
		}
		else {
			throw new P1_NoRecordAvailableException("No payment record found with amount greater than: " + amount);
		}
	}

}
