# Spring Boot 測試快速開始指南

## ✅ 專案設置完成

你的 Payment System 專案已成功轉換為 Spring Boot 3.3.0 應用程式，包含完整的測試框架支持。

## 🚀 快速開始

### 1. 編譯專案
```bash
mvn clean compile
```

### 2. 運行所有測試
```bash
mvn test
```

**測試結果:** ✅ 6/6 通過
- `PaymentControllerTest`: 3 個測試
- `PaymentServiceTest`: 3 個測試
- `PaymentSystemBootAppIT`: 整合測試

### 3. 啟動應用程式

**方法 A - Spring Boot Maven Plugin**
```bash
mvn spring-boot:run
```

**方法 B - 直接執行**
```bash
mvn exec:java -Dexec.mainClass="com.payment.PaymentSystemBootApp"
```

應用程式將在 `http://localhost:8080` 啟動

## 📋 項目結構

```
system/
├── src/
│   ├── main/
│   │   ├── java/com/payment/
│   │   │   ├── PaymentSystemBootApp.java          ✨ Spring Boot 應用主類
│   │   │   ├── PaymentSystemApp.java              原始控制台應用程式
│   │   │   ├── controller/
│   │   │   │   └── PaymentController.java         REST 控制器
│   │   │   ├── service/                           業務邏輯
│   │   │   └── core/                              資料模型
│   │   └── resources/
│   │       ├── application.yml                    生產配置
│   │       └── application-test.yml               測試配置
│   └── test/
│       ├── java/com/payment/
│       │   ├── PaymentSystemBootAppIT.java        整合測試
│       │   ├── controller/
│       │   │   └── PaymentControllerTest.java     REST API 測試
│       │   └── service/
│       │       └── PaymentServiceTest.java        服務層測試
│       └── resources/
├── pom.xml                                        Maven 配置（已升級）
├── SPRING_BOOT_SETUP.md                          詳細文檔
└── QUICK_START.md                                 本文件
```

## 🌐 REST API 端點

### 系統狀態
```http
GET http://localhost:8080/api/payment/status

{
  "status": "Payment System is running",
  "version": "1.0.0"
}
```

### 健康檢查
```http
GET http://localhost:8080/api/payment/health

{
  "status": "UP",
  "service": "Payment Service"
}
```

### 初始化系統
```http
POST http://localhost:8080/api/payment/initialize

{
  "message": "Payment System initialized successfully"
}
```

## 🧪 測試詳細命令

### 單位測試
```bash
# 運行所有單位測試
mvn test

# 運行特定測試類
mvn test -Dtest=PaymentServiceTest

# 運行特定測試方法
mvn test -Dtest=PaymentServiceTest#testInitializeSampleData
```

### 整合測試
```bash
# 運行整合測試
mvn verify

# 只運行整合測試（跳過單位測試）
mvn failsafe:integration-test
```

### 測試覆蓋率
```bash
# 生成測試覆蓋率報告
mvn test jacoco:report
# 報告在 target/site/jacoco/index.html
```

## 📦 主要依賴

- **Spring Boot 3.3.0** - Web 應用框架
- **Spring Data JPA** - 資料存取層
- **JUnit 5** - 測試框架
- **Mockito** - Mock 框架
- **Spring Test** - Spring 集成測試
- **H2 Database** - 測試資料庫
- **MySQL Connector** - 生產資料庫
- **RestAssured** - REST API 測試
- **TestContainers** - 容器化測試

## ⚙️ 配置說明

### 生產配置 (application.yml)
- MySQL 資料庫連接
- Hibernate ORM 配置
- 日誌級別設定

### 測試配置 (application-test.yml)
- H2 內存資料庫
- 自動建立/刪除表結構
- 測試日誌配置

## 🔍 常見問題

### Q: 測試運行很慢
A: 首次運行需要下載所有 Maven 依賴。之後運行會快得多。

### Q: 無法連接到資料庫
A: 確保已激活測試配置。測試自動使用 H2 內存資料庫，無需外部配置。

### Q: 如何添加新的測試？
A: 在 `src/test/java` 中創建測試類，使用 `*Test.java` 或 `*IT.java` 命名。

### Q: 如何添加新的 REST 端點？
A: 在 `controller` 包中創建新的 `@RestController` 類，並編寫相應的測試。

## 📚 下一步

1. ✅ 編譯和運行測試成功！
2. 接下來可以：
   - 開發新的 REST 端點
   - 添加更多業務邏輯
   - 配置實際的 MySQL 資料庫
   - 編寫更多集成測試
   - 部署到 Docker

## 💡 提示

- 使用 `mvn clean` 清潔舊的構建
- 使用 `mvn install` 安裝到本地倉庫
- 使用 `mvn deploy` 部署到遠程倉庫
- Spring Boot 默認在 8080 端口，可在 `application.yml` 中修改

---

祝你開發愉快！🎉
