package com.aion.recruitment.repository;
import com.aion.recruitment.domain.Program; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface ProgramRepository extends JpaRepository<Program,Long>{ List<Program> findAllByActiveTrueOrderByName(); }
