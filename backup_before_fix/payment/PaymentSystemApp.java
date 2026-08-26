package com.payment;

import com.payment.core.*;
import com.payment.core.User;
import com.payment.core.PaymentRecord;
import com.payment.core.Passenger;
import com.payment.core.Driver;
import com.payment.core.Admin;
import com.payment.service.PaymentService;
import com.payment.service.LoginService;
import java.util.*;
import java.time.LocalDate;

public class PaymentSystemApp {
    private static PaymentService paymentService;
    private static LoginService loginService;
    private static User currentUser;

    public static void main(String[] args) {
        paymentService = new PaymentService();
        paymentService.initializeSampleData();
        
        loginService = new LoginService();
        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("      歡迎使用乘車系統      ");
        System.out.println("================================");

        if (!performLogin(scanner)) {
            System.out.println("登入失敗，程式結束。");
            scanner.close();
            return;
        }

        showRoleBasedMenu(scanner);
        scanner.close();
    }

    private static boolean performLogin(Scanner scanner) {
        loginService.displayLoginInstructions();

        while (true) {
            int maxAttempts = 3;
            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                String loginType;
                while (true) {
                    System.out.println("\n=== 登入系統 ===");
                    System.out.println("請選擇登入身份:");
                    System.out.println("1. 乘客登入");
                    System.out.println("2. 司機登入");
                    System.out.println("3. 後台管理登入");
                    System.out.println("0. 離開系統");
                    System.out.print("請輸入選擇: ");

                    loginType = scanner.nextLine().trim();
                    if (loginType.equals("0") || loginType.equals("1") || loginType.equals("2") || loginType.equals("3")) {
                        break;
                    }
                }

                if (loginType.equals("0")) return false;

                System.out.print("請輸入帳號: ");
                String username = scanner.nextLine().trim();
                System.out.print("請輸入密碼: ");
                String password = scanner.nextLine().trim();

                currentUser = loginService.login(username, password);

                if (currentUser != null) {
                    String expectedRole = getExpectedRole(loginType);
                    if (currentUser.getRole().equals(expectedRole)) {
                        System.out.println("\n登入成功！歡迎 " + getUserDisplayName() + " 使用系統");
                        if (currentUser instanceof Passenger) {
                            loadPassengerData((Passenger) currentUser);
                        }
                        return true;
                    } else {
                        System.out.println("登入失敗：帳號類型不匹配。");
                    }
                } else {
                    System.out.println("登入失敗：帳號或密碼錯誤。剩餘嘗試次數: " + (maxAttempts - attempt));
                }
            }
            System.out.println("\n登入失敗次數過多，請等待...") ;
            try { Thread.sleep(2000); } catch (InterruptedException e) {}
        }
    }

    private static String getExpectedRole(String loginType) {
        return switch (loginType) {
            case "1" -> "PASSENGER";
            case "2" -> "DRIVER";
            case "3" -> "ADMIN";
            default -> "";
        };
    }

    private static String getUserDisplayName() {
        if (currentUser instanceof Driver) return ((Driver) currentUser).getName() + " 司機";
        if (currentUser instanceof Passenger) return ((Passenger) currentUser).getName() + " 乘客";
        if (currentUser instanceof Admin) return ((Admin) currentUser).getName();
        return currentUser.getUsername();
    }

    private static void showRoleBasedMenu(Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== " + getUserDisplayName() + " 的功能選單 ===");
            if (currentUser.getRole().equals("DRIVER")) showDriverMenu();
            else if (currentUser.getRole().equals("PASSENGER")) showPassengerMenu();
            else if (currentUser.getRole().equals("ADMIN")) showAdminMenu();

            System.out.print("請輸入選擇: ");
            String choice = scanner.nextLine().trim();
            running = processChoice(choice, scanner);
        }
    }

    private static void showDriverMenu() {
        System.out.println("1. 查詢我的總收入\n2. 查詢我的每日收入\n3. 查看我的行程\n0. 登出");
    }

    private static void showPassengerMenu() {
        System.out.println("1. 修改個人資料\n2. 輸入上車地\n3. 查看我的付款記錄\n4. 統計查詢選單\n0. 登出");
    }

    private static void showAdminMenu() {
        System.out.println("1. 查詢司機總收入\n2. 查詢司機每日收入\n3. 查詢乘客付款記錄\n4. 查詢乘車紀錄\n5. 查詢所有付款項目\n6. 統計付款方式使用情況\n7. 顯示所有付款方式\n8. 用戶管理\n9. 用戶評價管理\n0. 登出");
    }

    private static boolean processChoice(String choice, Scanner scanner) {
        if (choice.equals("0")) return false;
        String role = currentUser.getRole();
        if (role.equals("DRIVER")) processDriverChoice(choice, scanner);
        else if (role.equals("PASSENGER")) processPassengerChoice(choice, scanner);
        else if (role.equals("ADMIN")) processAdminChoice(choice, scanner);
        return true;
    }

    private static void processDriverChoice(String choice, Scanner scanner) {
        Driver driver = (Driver) currentUser;
        String driverId = driver.getDriverId();
        switch (choice) {
            case "1" -> System.out.println("您的總收入: " + paymentService.getDriverTotalIncome(driverId) + " 元");
            case "2" -> {
                Map<LocalDate, Double> daily = paymentService.getDriverDailyIncome(driverId);
                daily.forEach((date, amt) -> System.out.println(date + ": " + amt + " 元"));
            }
            case "3" -> {
                paymentService.getAllPaymentRecords().stream()
                    .filter(r -> r.getDriverId().equals(driverId))
                    .forEach(r -> System.out.println(r.getDate() + " 金額: " + r.getMoney()));
            }
        }
    }

    private static void processPassengerChoice(String choice, Scanner scanner) {
        Passenger passenger = (Passenger) currentUser;
        switch (choice) {
            case "1" -> modifyPassengerProfile(scanner, passenger);
            case "2" -> inputRideDetails(scanner, passenger);
            case "3" -> {
                paymentService.getAllPaymentRecords().stream()
                    .filter(r -> r.getPassengerId().equals(passenger.getPassengerId()))
                    .forEach(r -> System.out.println(r.getDate() + " 支付: " + r.getMoney()));
            }
            case "4" -> showPassengerStatisticsMenu(scanner, passenger.getPassengerId());
        }
    }

    private static void showPassengerStatisticsMenu(Scanner scanner, String passengerId) {
        System.out.println("\n1. 查看付款方式統計\n2. 查看某日付款金額\n0. 返回");
        String choice = scanner.nextLine().trim();
        if (choice.equals("1")) {
            paymentService.getPaymentMethodStatistics().forEach((m, a) -> System.out.println(m + ": " + a + " 元"));
        } else if (choice.equals("2")) {
            queryPassengerDailyPayment(scanner, passengerId);
        }
    }

    private static void queryPassengerDailyPayment(Scanner scanner, String passengerId) {
        try {
            System.out.print("請輸入日期 (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(scanner.nextLine().trim());
            // 修正：將 PaymentRecord::getMoney 改為 lambda 寫法，避免編譯器混淆
            double total = paymentService.getAllPaymentRecords().stream()
                    .filter(r -> r.getPassengerId().equals(passengerId) && r.getDate().equals(date))
                    .mapToDouble(r -> r.getMoney()).sum();
            System.out.println(date + " 總計付款: " + total + " 元");
        } catch (Exception e) { System.out.println("格式錯誤"); }
    }

    private static void processAdminChoice(String choice, Scanner scanner) {
        switch (choice) {
            case "1" -> {
                System.out.print("司機ID: ");
                String id = scanner.nextLine().trim();
                System.out.println("總收入: " + paymentService.getDriverTotalIncome(id));
            }
            case "3" -> addPaymentRecord(paymentService, scanner);
            case "5" -> queryAllPaymentRecords(paymentService);
            case "6" -> showPaymentMethodStatistics(paymentService);
            case "7" -> showAllPaymentMethods(paymentService);
        }
    }

    private static void addPaymentRecord(PaymentService service, Scanner scanner) {
        try {
            System.out.print("金額: ");
            double money = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("司機ID: "); String dId = scanner.nextLine().trim();
            System.out.print("付款方式: "); String method = scanner.nextLine().trim();
            System.out.print("乘客ID: "); String pId = scanner.nextLine().trim();
            service.addPaymentRecord(new PaymentRecord(money, dId, method, LocalDate.now(), pId));
            System.out.println("新增成功");
        } catch (Exception e) { System.out.println("輸入錯誤"); }
    }

    private static void queryAllPaymentRecords(PaymentService service) {
        service.getAllPaymentRecords().forEach(r -> System.out.println(r.getMoney() + "元, 司機:" + r.getDriverId()));
    }

    private static void showPaymentMethodStatistics(PaymentService service) {
        service.getPaymentMethodStatistics().forEach((k, v) -> System.out.println(k + ": " + v));
    }

    private static void showAllPaymentMethods(PaymentService service) {
        System.out.println("付款方式: " + service.getPaymentMethods());
    }

    private static void modifyPassengerProfile(Scanner scanner, Passenger passenger) {
        System.out.print("新姓名 (留空不變): ");
        String name = scanner.nextLine().trim();
        if(!name.isEmpty()) passenger.setName(name);
        
        System.out.print("新電話 (10位數字): ");
        String phone = scanner.nextLine().trim();
        if(phone.matches("\\d{10}")) passenger.setPhone(phone);

        savePassengerData(passenger);
        System.out.println("更新完成");
    }

    private static void inputRideDetails(Scanner scanner, Passenger passenger) {
        System.out.print("上車地: "); passenger.setPickupLocation(scanner.nextLine().trim());
        System.out.print("下車地: "); passenger.setDropoffLocation(scanner.nextLine().trim());
        System.out.println("乘車任務已建立！");
    }

    private static void loadPassengerData(Passenger passenger) {}

    private static void savePassengerData(Passenger passenger) {
        try (java.io.FileWriter writer = new java.io.FileWriter("passenger_" + passenger.getPassengerId() + ".txt")) {
            writer.write("姓名: " + passenger.getName() + "\n");
            writer.write("電話: " + passenger.getPhone() + "\n");
        } catch (Exception e) { System.out.println("儲存失敗"); }
    }
}