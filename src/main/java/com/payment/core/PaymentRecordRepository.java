package com.payment.core;

import java.util.ArrayList;
import java.util.List;

public class PaymentRecordRepository {
    private List<PaymentRecord> records;

    public PaymentRecordRepository() {
        records = new ArrayList<>();
    }

    public List<PaymentRecord> findAll() {
        return records;
    }

    public void addRecord(PaymentRecord record) {
        records.add(record);
    }
}