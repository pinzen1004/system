package com.payment.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

/**
 * PaymentController REST API 測試
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DisplayName("支付系統 REST API 測試")
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /api/payment/status 應該返回 200")
    void testGetStatus() throws Exception {
        mockMvc.perform(get("/api/payment/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Payment System is running"))
                .andExpect(jsonPath("$.version").value("1.0.0"));
    }

    @Test
    @DisplayName("GET /api/payment/health 應該返回 UP 狀態")
    void testGetHealth() throws Exception {
        mockMvc.perform(get("/api/payment/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.service").value("Payment Service"));
    }

    @Test
    @DisplayName("POST /api/payment/initialize 應該初始化系統")
    void testInitialize() throws Exception {
        mockMvc.perform(post("/api/payment/initialize")
                .contentType("application/json"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Payment System initialized successfully"));
    }
}
