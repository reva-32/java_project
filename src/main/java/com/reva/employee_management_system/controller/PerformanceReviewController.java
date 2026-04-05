package com.reva.employee_management_system.controller;

import com.reva.employee_management_system.entity.PerformanceReview;
import com.reva.employee_management_system.service.PerformanceReviewService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reviews")
public class PerformanceReviewController {

    private final PerformanceReviewService service;

    public PerformanceReviewController(PerformanceReviewService service) {
        this.service = service;
    }

    @PostMapping
    public PerformanceReview create(@RequestBody PerformanceReview review) {
        return service.save(review);
    }

    @GetMapping
    public List<PerformanceReview> getAll() {
        return service.getAll();
    }

    @GetMapping("/employee/{id}")
    public List<PerformanceReview> getByEmployee(@PathVariable Long id) {
        return service.getByEmployee(id);
    }

    @GetMapping("/filter")
    public List<PerformanceReview> filter(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {
        return service.filterByPeriod(start, end);
    }
}