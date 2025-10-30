package com.ecommerce.repositories;

import com.ecommerce.models.AnalyticsData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnalyticsRepository extends JpaRepository<AnalyticsData, Long> {
    List<AnalyticsData> findByMetricName(String metricName);
}
