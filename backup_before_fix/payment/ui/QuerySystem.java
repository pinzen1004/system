package com.payment.ui;

import com.payment.core.RideRecord;
import com.payment.statistics.StatisticsCalculator;
import java.util.*;

public class QuerySystem {
    public static void main(String[] args) {
        // 1. 準備模擬資料 (現在不需要傳入金額，程式會自動算 距離 * 25)
        // 參數：起點, 終點, 距離, 時間
        List<RideRecord> data = Arrays.asList(
            new RideRecord("台北車站", "101大樓", 5.0, 15.0),  // 自動算 125.0
            new RideRecord("台北車站", "西門町", 2.0, 10.0),   // 自動算 50.0
            new RideRecord("機場", "台北車站", 40.0, 50.0),    // 自動算 1000.0
            new RideRecord("板橋車站", "府中", 1.5, 8.0)       // 自動算 37.5
        );

        // 2. 透過計算器取得統計
        StatisticsCalculator calculator = new StatisticsCalculator();
        // 注意：StatisticsCalculator 內部也要確認是用 getBoardingLocation 分組
        Map<String, Double> driverIncomes = calculator.calculateDriverIncomes(data);

        // 3. 啟動互動界面
        Scanner scanner = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("   歡迎使用行程收入查詢系統    ");
        System.out.println("========================================");
        System.out.println("目前系統內含起點：台北車站、機場、板橋車站");
        
        while (true) {
            System.out.print("\n請輸入查詢起點 (輸入 'exit' 離開): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("系統已關閉，再見！");
                break;
            }

            // 4. 比對並輸出結果
            if (driverIncomes.containsKey(input)) {
                double total = driverIncomes.get(input);
                System.out.println(">>> [查詢成功]");
                System.out.println(">>> 點位: " + input);
                System.out.println(">>> 累計預估收入: " + total + " 元");
            } else {
                System.out.println(">>> [錯誤]: 找不到起點 [" + input + "] 的資料，請重新輸入。");
            }
        }
        scanner.close();
    }
}