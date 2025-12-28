package com.digibank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DigibankAdaptor adaptor = new DigibankAdaptor();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== DIGIBANK WEB CONTROLLER SIMULATOR ===");

        while (true) {
            String input = scanner.nextLine();

                System.out.println("[SIMULATOR] HTTP GET /run-digibank isteği alındı.");
                adaptor.startProcess();
                System.out.println("[SIMULATOR] İşlem arka planda başlatıldı. Terminale odaklanın!");
                break; // Simülasyon başladı, döngüden çıkabiliriz
           
        }
        
        // Ana thread'in hemen kapanmaması için basit bir bekletme
        System.out.println("[SIMULATOR] İzleme modunda...");
    }
}