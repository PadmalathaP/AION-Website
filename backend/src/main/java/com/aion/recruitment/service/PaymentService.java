package com.aion.recruitment.service;
import com.aion.recruitment.domain.ApplicationPayment; import com.aion.recruitment.dto.*; import com.aion.recruitment.repository.PaymentRepository; import org.slf4j.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.*;
@Service
public class PaymentService {
 private static final Logger log=LoggerFactory.getLogger(PaymentService.class); private final ApplicationService applications; private final PaymentRepository payments; public PaymentService(ApplicationService applications,PaymentRepository payments){this.applications=applications;this.payments=payments;}
 @Transactional(readOnly=true) public PaymentStatusResponse get(String number){applications.find(number);return response(number,applications.payment(number));}
 @Transactional public PaymentStatusResponse update(String number,PaymentStatusUpdateRequest request){applications.find(number);ApplicationPayment p=applications.payment(number);p.setStatus(request.status());p.setTransactionReference(blankToNull(request.transactionReference()));payments.saveAndFlush(p);log.info("Payment status updated for {} to {}",number,request.status());return response(number,p);}
 private PaymentStatusResponse response(String n,ApplicationPayment p){return new PaymentStatusResponse(n,p.getStatus(),p.getTransactionReference(),p.getUpdatedAt());} private String blankToNull(String s){return s==null||s.isBlank()?null:s.trim();}
}
