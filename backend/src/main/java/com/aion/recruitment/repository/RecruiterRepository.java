package com.aion.recruitment.repository;
import com.aion.recruitment.domain.Recruiter; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface RecruiterRepository extends JpaRepository<Recruiter,Long>{ List<Recruiter> findAllByActiveTrueOrderByName(); }
