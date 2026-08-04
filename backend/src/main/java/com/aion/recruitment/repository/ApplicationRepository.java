package com.aion.recruitment.repository;
import com.aion.recruitment.domain.RecruitmentApplication; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface ApplicationRepository extends JpaRepository<RecruitmentApplication,Long>{ Optional<RecruitmentApplication> findByApplicationNumber(String number); boolean existsByApplicantEmailIgnoreCaseAndProgramId(String email,Long programId); }
