package com.klu.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.backend.entity.Student;

public interface studentRepository extends JpaRepository<Student, Long>{

}