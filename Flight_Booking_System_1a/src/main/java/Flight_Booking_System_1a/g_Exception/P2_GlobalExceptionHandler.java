package Flight_Booking_System_1a.g_Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import Flight_Booking_System_1a.f_DTO.P1_ResponseStructure;

@ControllerAdvice
public class P2_GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(P1_NoRecordAvailableException.class)
	public ResponseEntity<P1_ResponseStructure<String>> handleNoRecordAvailableException(P1_NoRecordAvailableException exception){
		P1_ResponseStructure<String> response = new P1_ResponseStructure<String>();
		
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage("Failure");
		response.setData(exception.getMessage());
		return new ResponseEntity<P1_ResponseStructure<String>>(response,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(P3_IdNotFoundException.class)
	public ResponseEntity<P1_ResponseStructure<String>> handleINFE(P3_IdNotFoundException exception){
		
		P1_ResponseStructure<String> response = new P1_ResponseStructure<String>();
		
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage("Failure");
		response.setData(exception.getMessage());
		
		return new ResponseEntity<P1_ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);
}

}
