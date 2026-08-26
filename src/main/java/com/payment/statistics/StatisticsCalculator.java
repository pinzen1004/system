package com.payment.statistics;

import java.util.*;
import java.util.stream.Collectors;
import com.payment.core.RideRecord;
import java.time.LocalDate;

public class StatisticsCalculator {

    public List<StatisticsPoint> calculate(List<RideRecord> records) {
        if (records.isEmpty()) return List.of();
        
        Map<String, Double> summary = records.stream().collect(Collectors.groupingBy(
            RideRecord::getBoardingLocation, 
            Collectors.summingDouble(RideRecord::getEstimatedCost) 
        ));
        
        return summary.entrySet().stream().map(e -> 
            new StatisticsPoint(LocalDate.now(), e.getValue(), e.getKey()))
            .collect(Collectors.toList());
    }

    public Map<String, Double> calculateDriverIncomes(List<RideRecord> records) {
        return records.stream().collect(Collectors.groupingBy(
            RideRecord::getBoardingLocation,
            Collectors.summingDouble(RideRecord::getEstimatedCost)
        ));
    }
}