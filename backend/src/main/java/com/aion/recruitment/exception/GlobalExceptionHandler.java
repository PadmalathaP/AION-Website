package com.aion.recruitment.exception;
import jakarta.servlet.http.HttpServletRequest; import org.slf4j.*; import org.springframework.dao.DataIntegrityViolationException; import org.springframework.http.*; import org.springframework.http.converter.HttpMessageNotReadableException; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.time.Instant; import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 private static final Logger log=LoggerFactory.getLogger(GlobalExceptionHandler.class);
 @ExceptionHandler(ResourceNotFoundException.class) ResponseEntity<ApiError> notFound(ResourceNotFoundException e,HttpServletRequest r){return error(HttpStatus.NOT_FOUND,e.getMessage(),r,Map.of());}
 @ExceptionHandler({ConflictException.class,DataIntegrityViolationException.class}) ResponseEntity<ApiError> conflict(Exception e,HttpServletRequest r){return error(HttpStatus.CONFLICT,e instanceof ConflictException?e.getMessage():"The request conflicts with existing data",r,Map.of());}
 @ExceptionHandler(BusinessValidationException.class) ResponseEntity<ApiError> business(BusinessValidationException e,HttpServletRequest r){return error(HttpStatus.UNPROCESSABLE_ENTITY,e.getMessage(),r,Map.of());}
 @ExceptionHandler(PaymentIntegrationException.class) ResponseEntity<ApiError> payment(PaymentIntegrationException e,HttpServletRequest r){log.warn("Payment integration failure: {}",e.getMessage());return error(HttpStatus.BAD_GATEWAY,e.getMessage(),r,Map.of());}
 @ExceptionHandler(HttpMessageNotReadableException.class) ResponseEntity<ApiError> malformed(HttpMessageNotReadableException e,HttpServletRequest r){return error(HttpStatus.BAD_REQUEST,"Malformed request or unsupported enum value",r,Map.of());}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ApiError> validation(MethodArgumentNotValidException e,HttpServletRequest r){Map<String,String> fields=new LinkedHashMap<>(); e.getBindingResult().getFieldErrors().forEach(x->fields.putIfAbsent(x.getField(),x.getDefaultMessage())); return error(HttpStatus.BAD_REQUEST,"Validation failed",r,fields);}
 @ExceptionHandler(Exception.class) ResponseEntity<ApiError> unexpected(Exception e,HttpServletRequest r){log.error("Unexpected request failure",e);return error(HttpStatus.INTERNAL_SERVER_ERROR,"An unexpected error occurred",r,Map.of());}
 private ResponseEntity<ApiError> error(HttpStatus s,String m,HttpServletRequest r,Map<String,String> f){return ResponseEntity.status(s).body(new ApiError(Instant.now(),s.value(),s.getReasonPhrase(),m,r.getRequestURI(),f));}
}
