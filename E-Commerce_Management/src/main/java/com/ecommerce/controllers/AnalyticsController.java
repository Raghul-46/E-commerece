package com.ecommerce.controllers;

import com.ecommerce.dtos.AnalyticsDto;
import com.ecommerce.services.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "*") // 🚩 ADDED: To allow frontend access
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    // Add or update analytics data
    @PostMapping
    public ResponseEntity<AnalyticsDto> addAnalyticsData(@RequestBody AnalyticsDto analyticsDto) {
        return ResponseEntity.ok(analyticsService.addOrUpdateAnalyticsData(analyticsDto));
    }

    // Get all analytics data (for the list)
    @GetMapping
    public ResponseEntity<List<AnalyticsDto>> getAllAnalytics() {
        return ResponseEntity.ok(analyticsService.getAllAnalytics());
    }

    // Get analytics data by metric name
    @GetMapping("/{metricName}")
    public ResponseEntity<List<AnalyticsDto>> getAnalyticsByMetric(@PathVariable String metricName) {
        return ResponseEntity.ok(analyticsService.getAnalyticsByMetric(metricName));
    }
}