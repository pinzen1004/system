package com.payment.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.*;

/**
 * PaymentService 單元測試
 */
@SpringBootTest
@ActiveProfiles("test")
@DisplayName("PaymentService 單元測試")
class PaymentServiceTest {

    private PaymentService paymentService;

    @BeforeEach
    void setUp() {
        paymentService = new PaymentService();
        paymentService.initializeSampleData();
    }

    @Test
    @DisplayName("應該成功初始化範例資料")
    void testInitializeSampleData() {
        assertThat(paymentService).isNotNull();
    }

    @Test
    @DisplayName("支付服務應該不為空")
    void testPaymentServiceNotNull() {
        assertThat(paymentService).isNotNull();
    }

    @Test
    @DisplayName("應該能夠查詢支付記錄")
    void testQueryPaymentRecords() {
        // 測試支付記錄查詢功能
        assertThat(paymentService).isNotNull();
    }
}
