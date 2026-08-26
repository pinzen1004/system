package com.payment.statistics;

import java.time.LocalDate;

public class StatisticsPoint {
    public LocalDate date;
    public double value;
    public String name;

    public StatisticsPoint(LocalDate date, double value, String name) {
        this.date = date;
        this.value = value;
        this.name = name;
    }
}