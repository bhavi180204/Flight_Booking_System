package Flight_Booking_System_1a.e_Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Flight_Booking_System_1a.a_Entity.P4_Payment;
import Flight_Booking_System_1a.d_Service.P4_PaymentService;
import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;

@RestController
@RequestMapping("/payment")
public class P4_PaymentController {
	
	@Autowired
	private P4_PaymentService paymentService;
	
//4.PAYMENT--------------------------------->
	
	//1.recordPayment
	@PostMapping
	public ResponseEntity<P1_ResponseStructure<P4_Payment>> recordPaymnet(@RequestBody P4_Payment payment){
		
		return paymentService.recordPaymnet(payment);
	}
	
	//2.getAllPayment
	@GetMapping
	public ResponseEntity<P1_ResponseStructure<List<P4_Payment>>> getAllPayment(){
		
		return paymentService.getAllPayment();
		
	}

	//3.getPaymentById
	@GetMapping("/{id}")
	public ResponseEntity<P1_ResponseStructure<P4_Payment>> getPaymentById(@PathVariable Integer id){
		
		return paymentService.getPaymentById(id);
		
	}
	
	//4.getPaymentByStatus
	@GetMapping("/getPaymentByStatus/{status}")
	public ResponseEntity<P1_ResponseStructure<List<P4_Payment>>> getPaymentByStatus(@PathVariable String status ){
		
		return paymentService.getPaymentByStatus(status);
	}
	
	//5.getPaymentByModeOfTransaction
	@GetMapping("/getPaymentByModeOfTransaction/{modeOfTransaction}")
	public ResponseEntity<P1_ResponseStructure<List<P4_Payment>>> getPaymentByModeOfTransaction(@PathVariable String modeOfTransaction ){
			
		return paymentService.getPaymentByModeOfTransaction(modeOfTransaction);
	}
	
	//6.getPaymentByBooking
	
	//7.updatePaymentStatus
	
	//8.fetchPaymentWhereAmountIsGreaterThanAParticularValue
	@GetMapping("/fetchPaymentWhereAmountIsGreaterThanAParticularValue/{amount}")
	public ResponseEntity<P1_ResponseStructure<List<P4_Payment>>> fetchPaymentWhereAmountIsGreaterThanAParticularValue(@PathVariable Double amount){
		
		return paymentService.fetchPaymentWhereAmountIsGreaterThanAParticularValue(amount);
		
	}
	
}
