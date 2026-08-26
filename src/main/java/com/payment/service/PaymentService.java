package com.payment.service;

import com.payment.core.PaymentRecord;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    // 確保 records 變數存在
    public List<PaymentRecord> records = new ArrayList<>();
    // 儲存付款方式清單
    public Set<String> paymentMethods = new HashSet<>(Arrays.asList("Cash", "CreditCard", "LinePay"));

    // 1. 初始化資料
    public void initializeSampleData() {
        if (records.isEmpty()) {
            records.add(new PaymentRecord(100.0, "D01", "Cash", LocalDate.now(), "P01"));
        }
    }

    // 2. 計算司機總收入
    public double getDriverTotalIncome(String driverId) {
        return records.stream()
                .filter(r -> r.driverId.equals(driverId))
                .mapToDouble(r -> r.money)
                .sum();
    }

    // 3. 依司機統計每日金額
    public Map<LocalDate, Double> getDriverDailyIncome(String driverId) {
        return records.stream()
                .filter(r -> r.driverId.equals(driverId))
                .collect(Collectors.groupingBy(
                        r -> r.date,
                        Collectors.summingDouble(r -> r.money)
                ));
    }

    

    // 4. 獲取所有紀錄 (解決 getAllPaymentRecords 錯誤)
    public List<PaymentRecord> getAllPaymentRecords() {
        return this.records;
    }

    // 5. 依付款方式統計金額 (解決 getPaymentMethodStatistics 錯誤)
    public Map<String, Double> getPaymentMethodStatistics() {
        return records.stream()
                .collect(Collectors.groupingBy(
                        r -> r.paymentMethod,
                        Collectors.summingDouble(r -> r.money)
                ));
    }

    // 6. 新增付款紀錄 (解決 addPaymentRecord 錯誤)
    public void addPaymentRecord(PaymentRecord record) {
        this.records.add(record);
    }

    // 7. 獲取目前的付款方式選單 (解決 getPaymentMethods 錯誤)
    public Set<String> getPaymentMethods() {
        return this.paymentMethods;
    }

    // 8. 擴充付款方式
    public boolean addPaymentMethod(String method) {
        return paymentMethods.add(method);
    }
} 