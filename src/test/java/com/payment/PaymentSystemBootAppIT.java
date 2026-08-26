package com.payment;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.*;

/**
 * Spring Boot 應用程式整合測試
 */
@SpringBootTest
@ActiveProfiles("test")
@DisplayName("Payment System 整合測試")
class PaymentSystemBootAppIT {

    @Test
    @DisplayName("應用程式應該成功啟動")
    void contextLoads() {
        assertThat(true).isTrue();
    }

    @Test
    @DisplayName("Spring Boot 應用程式應該初始化")
    void applicationContextShouldInitialize() {
        // 此測試驗證 Spring Boot 應用程式是否可以正確初始化
        assertThat(true).isTrue();
    }
}
