package com.aion.recruitment.repository;
import com.aion.recruitment.domain.ApplicationPayment; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface PaymentRepository extends JpaRepository<ApplicationPayment,Long>{ Optional<ApplicationPayment> findByApplicationApplicationNumber(String number); Optional<ApplicationPayment> findByOrderId(String orderId); }
