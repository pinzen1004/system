package com.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Spring Boot 應用程式主類
 * 
 * 用於啟動 Payment System Spring Boot 應用
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.payment")
public class PaymentSystemBootApp {

    public static void main(String[] args) {
        SpringApplication.run(PaymentSystemBootApp.class, args);
    }
}
