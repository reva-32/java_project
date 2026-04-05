package com.reva.employee_management_system.repository;

import com.reva.employee_management_system.entity.PerformanceReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Long> {

    List<PerformanceReview> findByReviewPeriodStartBetween(LocalDate start, LocalDate end);

    List<PerformanceReview> findByEmployeeId(Long employeeId);
}