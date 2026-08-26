package com.payment.statistics;

import com.payment.core.PaymentRecord;
import java.util.List;

public class DailyPaymentStatistics {

    public double getMaxAmount(List<PaymentRecord> records) {
        if (records == null || records.isEmpty()) return 0;
        double max = 0;
        for (PaymentRecord r : records) {
            if (r.getAmount() > max) max = r.getAmount();
        }
        return max;
    }

    public double getMinAmount(List<PaymentRecord> records) {
        if (records == null || records.isEmpty()) return 0;
        double min = Double.MAX_VALUE;
        for (PaymentRecord r : records) {
            if (r.getAmount() < min) min = r.getAmount();
        }
        return min;
    }

    public double getAverageAmount(List<PaymentRecord> records) {
        if (records == null || records.isEmpty()) return 0;
        double sum = 0;
        for (PaymentRecord r : records) {
            sum += r.getAmount();
        }
        return sum / records.size();
    }
}