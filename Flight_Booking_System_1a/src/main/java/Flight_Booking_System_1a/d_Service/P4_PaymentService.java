package Flight_Booking_System_1a.d_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Flight_Booking_System_1a.a_Entity.P4_Payment;
import Flight_Booking_System_1a.c_DAO.P4_PaymentDao;
import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;

@Service
public class P4_PaymentService {
	
	@Autowired
	private P4_PaymentDao paymentDao;
	
//4.PAYMENT--------------------------------->
	
	//1.recordPayment	
	public ResponseEntity<P1_ResponseStructure<P4_Payment>> recordPaymnet(P4_Payment payment){
		
		P1_ResponseStructure<P4_Payment> response = new P1_ResponseStructure<P4_Payment>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("payment is added sucessfully");
		response.setData(paymentDao.recordPaymnet(payment));
		
		return new ResponseEntity<P1_ResponseStructure<P4_Payment>>(response,HttpStatus.CREATED);
	}
	
	//2.getAllPayment
	public ResponseEntity<P1_ResponseStructure<List<P4_Payment>>> getAllPayment(){
		
		P1_ResponseStructure<List<P4_Payment>> response = new P1_ResponseStructure<List<P4_Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("All Paymnets details");
        response.setData(paymentDao.getAllPayment());
        
		return new ResponseEntity<P1_ResponseStructure<List<P4_Payment>>>(response,HttpStatus.OK);
	}
	

	//3.getPaymentById
	public ResponseEntity<P1_ResponseStructure<P4_Payment>> getPaymentById(Integer id){
		
		P1_ResponseStructure<P4_Payment> response= new P1_ResponseStructure<P4_Payment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Found Payment by id");
		response.setData(paymentDao.getPaymentById(id));
		
		return new ResponseEntity<P1_ResponseStructure<P4_Payment>>(response,HttpStatus.OK);	
	}
	
	//4.getPaymentByStatus
	 public ResponseEntity<P1_ResponseStructure<List<P4_Payment>>> getPaymentByStatus(String status){
			
		P1_ResponseStructure<List<P4_Payment>> response = new P1_ResponseStructure<List<P4_Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching payment status found");
		response.setData(paymentDao.getPaymentByStatus(status));
				
		return new ResponseEntity<P1_ResponseStructure<List<P4_Payment>>>(response, HttpStatus.OK);
	}
	 
	//5.getPaymentByModeOfTransaction
	 public ResponseEntity<P1_ResponseStructure<List<P4_Payment>>> getPaymentByModeOfTransaction(String modeOfTransaction){
			
		P1_ResponseStructure<List<P4_Payment>> response = new P1_ResponseStructure<List<P4_Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching payment modeOfTransaction found");
		response.setData(paymentDao.getPaymentByModeOfTransaction(modeOfTransaction));
					
		return new ResponseEntity<P1_ResponseStructure<List<P4_Payment>>>(response, HttpStatus.OK);
	}
	 
	//6.getPaymentByBooking
	 
	//7.updatePaymentStatus
	 
	//8.fetchPaymentWhereAmountIsGreaterThanAParticularValue
	 public ResponseEntity<P1_ResponseStructure<List<P4_Payment>>> fetchPaymentWhereAmountIsGreaterThanAParticularValue(Double amount){
			
		 P1_ResponseStructure<List<P4_Payment>> response = new P1_ResponseStructure<List<P4_Payment>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("payment found where amount is greater than: " + amount);
			response.setData(paymentDao.fetchPaymentWhereAmountIsGreaterThanAParticularValue(amount));
			
			return new ResponseEntity<P1_ResponseStructure<List<P4_Payment>>>(response, HttpStatus.OK);
		}
}
