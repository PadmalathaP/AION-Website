package com.aion.recruitment.repository;
import com.aion.recruitment.domain.Faculty; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface FacultyRepository extends JpaRepository<Faculty,Long>{ List<Faculty> findAllByActiveTrueOrderByName(); }
