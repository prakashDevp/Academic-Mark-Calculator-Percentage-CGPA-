package com.example.PercentageCalculator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.PercentageCalculator.model.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {}
