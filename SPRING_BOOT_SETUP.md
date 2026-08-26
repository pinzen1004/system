# Payment System - Spring Boot 專案

## 概述

這是一個基於 Spring Boot 3.3.0 和 Java 17 的支付系統應用程式。該專案已配置以支持單元測試和整合測試。

## 專案結構

```
system/
├── src/
│   ├── main/
│   │   ├── java/com/payment/
│   │   │   ├── PaymentSystemBootApp.java          # Spring Boot 主應用類
│   │   │   ├── controller/                        # REST 控制器
│   │   │   ├── service/                           # 業務邏輯服務
│   │   │   ├── core/                              # 核心模型
│   │   │   ├── statistics/                        # 統計功能
│   │   │   └── ui/                                # UI 相關
│   │   └── resources/
│   │       ├── application.yml                    # 應用配置（生產）
│   │       └── application-test.yml               # 應用配置（測試）
│   └── test/
│       ├── java/com/payment/
│       │   ├── PaymentSystemBootAppIT.java        # 整合測試
│       │   ├── controller/
│       │   │   └── PaymentControllerTest.java     # 控制器測試
│       │   └── service/
│       │       └── PaymentServiceTest.java        # 服務層測試
│       └── resources/
└── pom.xml                                        # Maven 配置

```

## 依賴項

### 主要依賴
- **Spring Boot 3.3.0**
- **Java 17**
- **Spring Data JPA** - ORM 框架
- **Spring Web** - Web MVC 和 REST API
- **MySQL Connector** - MySQL 資料庫驅動
- **H2 Database** - 測試資料庫
- **Lombok** - 減少樣板代碼

### 測試依賴
- **JUnit 5** - 單元測試框架
- **Spring Boot Test** - Spring 測試支持
- **Mockito** - Mock 框架
- **AssertJ** - 流暢的斷言庫
- **RestAssured** - REST API 測試
- **TestContainers** - 容器化集成測試支持

## 運行應用程式

### 1. 使用 Maven 編譯

```bash
mvn clean compile
```

### 2. 啟動應用程式

**使用 Spring Boot Maven Plugin:**
```bash
mvn spring-boot:run
```

**或使用 Maven exec plugin:**
```bash
mvn exec:java -Dexec.mainClass="com.payment.PaymentSystemBootApp"
```

應用程式將在 `http://localhost:8080` 啟動。

## 運行測試

### 1. 單元測試

運行所有單元測試：
```bash
mvn test
```

運行特定的測試類：
```bash
mvn test -Dtest=PaymentServiceTest
```

運行特定的測試方法：
```bash
mvn test -Dtest=PaymentServiceTest#testInitializeSampleData
```

### 2. 整合測試

運行整合測試：
```bash
mvn verify
```

只運行整合測試（跳過單元測試）：
```bash
mvn failsafe:integration-test
```

### 3. 完整測試覆蓋

運行所有測試並生成覆蓋率報告：
```bash
mvn test verify
```

## API 端點

### 支付系統 API

#### 獲取系統狀態
```http
GET http://localhost:8080/api/payment/status
```

**響應：**
```json
{
  "status": "Payment System is running",
  "version": "1.0.0"
}
```

#### 健康檢查
```http
GET http://localhost:8080/api/payment/health
```

**響應：**
```json
{
  "status": "UP",
  "service": "Payment Service"
}
```

#### 初始化系統
```http
POST http://localhost:8080/api/payment/initialize
```

**響應：**
```json
{
  "message": "Payment System initialized successfully"
}
```

## 測試框架概覽

### Spring Boot Test
- 自動配置 Spring 應用上下文
- `@SpringBootTest` 用於集成測試
- `@WebMvcTest` 用於控制器測試
- `@DataJpaTest` 用於數據層測試

### MockMvc
用於測試 HTTP 請求和響應，無需啟動真實的 Tomcat 服務器。

### AssertJ
提供流暢的斷言語法，使測試代碼更易讀：
```java
assertThat(result).isNotNull().contains("test");
```

### Mockito
用於創建 Mock 對象和 Spy 對象，隔離被測試的代碼。

## 配置文件

### application.yml（生產配置）
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/payment_system
    username: root
    password: root
  jpa:
    hibernate:
      ddl-auto: update
```

### application-test.yml（測試配置）
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
  jpa:
    hibernate:
      ddl-auto: create-drop
```

## 開發指南

### 添加新的測試

1. 在 `src/test/java/com/payment/` 中創建測試類
2. 如果是單元測試，使用 `*Test.java` 命名約定
3. 如果是整合測試，使用 `*IT.java` 或 `*IntegrationTest.java` 命名約定

### 創建新的控制器

1. 在 `src/main/java/com/payment/controller/` 創建控制器類
2. 使用 `@RestController` 和 `@RequestMapping` 注解
3. 在 `src/test/java/com/payment/controller/` 創建相應的測試類

### 建立新的服務

1. 在 `src/main/java/com/payment/service/` 創建服務類
2. 使用 `@Service` 注解
3. 編寫相應的測試類進行單元測試

## 常見問題

### Q: 如何運行特定的測試？
A: 使用 `-Dtest` 參數：
```bash
mvn test -Dtest=PaymentServiceTest
```

### Q: 如何調試測試？
A: 在 IDE 中直接運行測試或使用 Maven 遠程調試：
```bash
mvn -Dmaven.surefire.debug test
```

### Q: 如何配置 MySQL 資料庫？
A: 編輯 `application.yml` 並設置正確的 JDBC 連接字符串和認證信息。

### Q: 測試為什麼無法連接到資料庫？
A: 確保使用 `@ActiveProfiles("test")` 來激活測試配置，測試配置使用 H2 內存數據庫。

## 下一步

1. 實現數據模型的 JPA Entity 類
2. 創建 Repository 接口
3. 編寫業務邏輯服務
4. 構建 REST 控制器
5. 編寫完整的測試套件

## 支持

如有任何問題或建議，請聯系項目維護者。
