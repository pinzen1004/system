package com.payment.core;

public class Admin extends User {
    private String adminId;
    private String name;

    public Admin(String username, String password, String adminId, String name) {
        super(username, password, "ADMIN");
        this.adminId = adminId;
        this.name = name;
    }

    public String getAdminId() { return adminId; }
    public String getName() { return name; }
}