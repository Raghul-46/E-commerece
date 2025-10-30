package com.ecommerce.services;

import com.ecommerce.dtos.AnalyticsDto;
import java.util.List;

public interface AnalyticsService {

    /**
     * Saves a new analytics data point.
     */
    AnalyticsDto addOrUpdateAnalyticsData(AnalyticsDto analyticsDto);

    /**
     * Finds all analytics data points by their metric name.
     */
    List<AnalyticsDto> getAnalyticsByMetric(String metricName);

    /**
     * Retrieves all analytics data from the database.
     * (This is the method you need for the admin list)
     */
    List<AnalyticsDto> getAllAnalytics();
}