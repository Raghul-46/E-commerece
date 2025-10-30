package com.ecommerce.services;

import com.ecommerce.dtos.AnalyticsDto;
import com.ecommerce.models.AnalyticsData;
import com.ecommerce.repositories.AnalyticsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    @Autowired
    private AnalyticsRepository analyticsRepository;

    // 🚩 ADDED: Helper method for consistent DTO conversion
    private AnalyticsDto convertToDto(AnalyticsData data) {
        AnalyticsDto dto = new AnalyticsDto();
        BeanUtils.copyProperties(data, dto);
        return dto;
    }

    @Override
    public AnalyticsDto addOrUpdateAnalyticsData(AnalyticsDto analyticsDto) {
        AnalyticsData data = new AnalyticsData();
        BeanUtils.copyProperties(analyticsDto, data);
        data = analyticsRepository.save(data);
        // Use the helper method
        return convertToDto(data); 
    }

    @Override
    public List<AnalyticsDto> getAnalyticsByMetric(String metricName) {
        List<AnalyticsData> list = analyticsRepository.findByMetricName(metricName);
        return list.stream()
                .map(this::convertToDto) // Use the helper method
                .collect(Collectors.toList());
    }

    // 🚩 ADDED: The missing implementation for getAllAnalytics
    @Override
    public List<AnalyticsDto> getAllAnalytics() {
        List<AnalyticsData> allData = analyticsRepository.findAll();
        return allData.stream()
                .map(this::convertToDto) // Use the helper method
                .collect(Collectors.toList());
    }
}