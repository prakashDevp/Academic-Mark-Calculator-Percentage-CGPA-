package com.example.PercentageCalculator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.PercentageCalculator.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {}
