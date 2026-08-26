package com.payment.service;

import java.util.HashMap;
import java.util.Map;
import com.payment.core.*;

public class LoginService {
    private Map<String, User> users;

    public LoginService() {
        users = new HashMap<>();
        initializeDefaultUsers();
    }

    private void initializeDefaultUsers() {
        // 預設司機帳號
        users.put("driver1", new Driver("driver1", "123456", "D01", "王小明"));
        users.put("driver2", new Driver("driver2", "123456", "D02", "李大衛"));
        users.put("driver3", new Driver("driver3", "123456", "D03", "張志明"));

        // 預設乘客帳號
        users.put("passenger1", new Passenger("passenger1", "123456", "P01", "陳小華"));
        users.put("passenger2", new Passenger("passenger2", "123456", "P02", "林美麗"));
        users.put("passenger3", new Passenger("passenger3", "123456", "P03", "黃大華"));

        // 預設管理員帳號
        users.put("admin", new Admin("admin", "admin123", "A01", "系統管理員"));
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.authenticate(password)) {
            return user;
        }
        return null;
    }

    public void addUser(User user) {
        users.put(user.getUsername(), user);
    }

    public boolean userExists(String username) {
        return users.containsKey(username);
    }

    public void displayLoginInstructions() {
        System.out.println("\n=== 預設測試帳號 ===");
        System.out.println("司機登入:");
        System.out.println("  driver1 / 123456 (王小明)");
        System.out.println("  driver2 / 123456 (李大衛)");
        System.out.println("  driver3 / 123456 (張志明)");
        System.out.println("\n乘客登入:");
        System.out.println("  passenger1 / 123456 (陳小華)");
        System.out.println("  passenger2 / 123456 (林美麗)");
        System.out.println("  passenger3 / 123456 (黃大華)");
        System.out.println("\n後台管理:");
        System.out.println("  admin / admin123 (系統管理員)");
        System.out.println("==================\n");
    }
}