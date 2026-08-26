package com.payment.service;

import org.springframework.stereotype.Service;
import com.payment.core.*;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginService {

    private static class UserRecord {
        final String password;
        final String role;

        UserRecord(String password, String role) {
            this.password = password;
            this.role = role;
        }
    }

    // 簡單的 in-memory 使用者清單（測試用，給前端驗證）
    private final Map<String, UserRecord> users = new HashMap<>();

    // 也保留一組 User 物件給 console 應用程式使用（PaymentSystemApp）
    private final Map<String, User> userObjects = new HashMap<>();

    public LoginService() {
        // 預設三位使用者：乘客、司機、管理員（密碼同時放在 users 與 userObjects）
        users.put("passenger1", new UserRecord("pass123", "PASSENGER"));
        users.put("driver1", new UserRecord("driver123", "DRIVER"));
        users.put("admin", new UserRecord("admin123", "ADMIN"));

        userObjects.put("passenger1", new Passenger("passenger1", "pass123", "P01", "測試乘客"));
        userObjects.put("driver1", new Driver("driver1", "driver123", "D01", "測試司機"));
        userObjects.put("admin", new Admin("admin", "admin123", "A01", "系統管理員"));
    }

    /**
     * 驗證帳號密碼，成功回傳 role，失敗回傳 null
     */
    public String authenticate(String username, String password) {
        if (username == null || password == null) return null;
        UserRecord r = users.get(username);
        if (r == null) return null;
        return r.password.equals(password) ? r.role : null;
    }

    // 以下為 PaymentSystemApp 期望的方法：
    public void displayLoginInstructions() {
        System.out.println("\n=== 預設測試帳號 ===");
        System.out.println("司機登入:");
        System.out.println("  driver1 / driver123 (測試司機)");
        System.out.println("\n乘客登入:");
        System.out.println("  passenger1 / pass123 (測試乘客)");
        System.out.println("\n後台管理:");
        System.out.println("  admin / admin123 (系統管理員)");
        System.out.println("==================\n");
    }

    public User login(String username, String password) {
        if (username == null || password == null) return null;
        User u = userObjects.get(username);
        if (u != null && u.authenticate(password)) return u;
        return null;
    }

}