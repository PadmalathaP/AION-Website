package com.aion.admin.repository;

import com.aion.admin.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    List<Faculty> findByFacultyType(Faculty.FacultyType facultyType);
}