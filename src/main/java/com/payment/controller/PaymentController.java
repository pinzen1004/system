package com.payment.controller;

import com.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

/**
 * 支付系統 REST 控制器
 */
@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping({"", "/"})
    public ResponseEntity<Map<String, String>> root() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Payment API is running");
        response.put("status", "OK");
        return ResponseEntity.ok(response);
    }

    /**
     * 獲取支付系統狀態
     */
    @GetMapping("/status")
    public ResponseEntity<Map<String, String>> getStatus() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "Payment System is running");
        status.put("version", "1.0.0");
        return ResponseEntity.ok(status);
    }

    /**
     * 健康檢查端點
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "Payment Service");
        return ResponseEntity.ok(health);
    }

    /**
     * 初始化支付系統
     */
    @PostMapping("/initialize")
    public ResponseEntity<Map<String, String>> initialize() {
        paymentService.initializeSampleData();
        Map<String, String> response = new HashMap<>();
        response.put("message", "Payment System initialized successfully");
        return ResponseEntity.ok(response);
    }
}
