package com.aion.recruitment.repository;
import com.aion.recruitment.domain.Applicant; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface ApplicantRepository extends JpaRepository<Applicant,Long>{ Optional<Applicant> findByEmailIgnoreCase(String email); }
