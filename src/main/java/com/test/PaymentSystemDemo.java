package com.test;
   
import com.payment.core.Driver;
import com.payment.core.Passenger;
import com.payment.core.PaymentRecord;
import com.payment.core.PaymentMethod;
import com.payment.core.PaymentRecordRepository;

import com.payment.statistics.DailyPaymentStatistics;

import java.util.List; 
import java.time.LocalDate;
public class PaymentSystemDemo {
    public static void main(String[] args) {
        // 2. 建立Repository
        PaymentRecordRepository paymentRecordRepository = new PaymentRecordRepository();

        // 3. 建立PaymentRecord
        LocalDate today = LocalDate.now();
        PaymentRecord record1 = new PaymentRecord(150, PaymentMethod.CASH, today);
        PaymentRecord record2 = new PaymentRecord(200, PaymentMethod.CREDIT_CARD, today);
        PaymentRecord record3 = new PaymentRecord(120, PaymentMethod.MOBILE_PAY, today);

        // 4. 存儲PaymentRecord
        paymentRecordRepository.addRecord(record1);
        paymentRecordRepository.addRecord(record2);
        paymentRecordRepository.addRecord(record3);

        // 5. 使用Calculator計算統計
        List<PaymentRecord> allRecords = paymentRecordRepository.findAll();
        DailyPaymentStatistics dailyPaymentStatistics = new DailyPaymentStatistics();
        double averageAmount = dailyPaymentStatistics.getAverageAmount(allRecords);
        double maxAmount = dailyPaymentStatistics.getMaxAmount(allRecords);
        double minAmount = dailyPaymentStatistics.getMinAmount(allRecords);

        // 6. 顯示統計數據
        System.out.println("平均金額: " + averageAmount);
        System.out.println("最大金額: " + maxAmount);
        System.out.println("最小金額: " + minAmount);
    }
}