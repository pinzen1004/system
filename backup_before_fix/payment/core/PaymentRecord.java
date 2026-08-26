package com.payment.core;
import java.time.LocalDate;

public class PaymentRecord {
    // 改為 public，解決 PaymentService 和 StatisticsCalculator 的存取錯誤
    public double money;
    public String driverId;
    public String paymentMethod;
    public LocalDate date;
    public String passengerId;

    // 建構子 A：支援 5 個參數 (用於 PaymentSystemApp, PaymentService, QuerySystem)
    public PaymentRecord(double money, String driverId, String paymentMethod, LocalDate date, String passengerId) {
        this.money = money;
        this.driverId = driverId;
        this.paymentMethod = paymentMethod;
        this.date = date;
        this.passengerId = passengerId;
    }

    // 建構子 B：支援 3 個參數 (用於 PaymentSystemDemo)
    public PaymentRecord(double money, PaymentMethod method, LocalDate date) {
        this.money = money;
        this.paymentMethod = method.toString();
        this.date = date;
    }

    // --- 以下 Getter 解決 PaymentSystemApp 的 method 呼叫錯誤 ---
    public double getMoney() { return money; }
    public double getAmount() { return money; } // 相容 DailyPaymentStatistics
    public String getDriverId() { return driverId; }
    public String getPassengerId() { return passengerId; }
    public LocalDate getDate() { return date; }
    public String getPaymentMethod() { return paymentMethod; }
}