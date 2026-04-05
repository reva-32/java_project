package com.reva.employee_management_system.service;

import com.reva.employee_management_system.entity.PerformanceReview;
import com.reva.employee_management_system.repository.PerformanceReviewRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PerformanceReviewService {

    private final PerformanceReviewRepository repository;

    public PerformanceReviewService(PerformanceReviewRepository repository) {
        this.repository = repository;
    }

    public PerformanceReview save(PerformanceReview review) {
        review.setReviewDate(LocalDate.now());
        return repository.save(review);
    }

    public List<PerformanceReview> getAll() {
        return repository.findAll();
    }

    public List<PerformanceReview> filterByPeriod(LocalDate start, LocalDate end) {
        return repository.findByReviewPeriodStartBetween(start, end);
    }

    public List<PerformanceReview> getByEmployee(Long employeeId) {
        return repository.findByEmployeeId(employeeId);
    }
}