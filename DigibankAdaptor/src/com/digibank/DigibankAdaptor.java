package com.digibank;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;

public class DigibankAdaptor {
    private static final String EXE_PATH = "C:\\Digibank\\digibank.exe";
    private static final String WORKING_DIR = "C:\\Digibank\\digibank.exe";;
    private Process process;

    public void startProcess() {
        // WebController'daki asenkron yapıyı simüle etmek için yeni bir Thread başlatıyoruz
        new Thread(() -> {
            try {
                System.out.println("[ADAPTOR] EXE başlatılıyor...");
                ProcessBuilder pb = new ProcessBuilder(EXE_PATH);
                pb.directory(new File(WORKING_DIR));
                pb.inheritIO(); // Yüzdelerin görünmesi için koruyoruz
                process = pb.start();
                Robot robot = new Robot();
                addShutdownHook();
                Thread.sleep(490000);                  // 1. Yükleme Bekleme 
                // 2. Yeni Kayıt Ekleme 
                System.out.println("[ADAPTOR] Veriler yazılıyor...");
                typeString(robot, "E");
                typeString(robot, "Cansu");
                typeString(robot, "Aman Akyuz");
                typeString(robot, "1000");
                typeString(robot, "TR01");
                typeString(robot, "Istanbul");
                typeString(robot, "25122025");
                Thread.sleep(2000);
                typeString(robot, "E"); // Onay 1
                Thread.sleep(2000);
                typeString(robot, "H"); // Onay 2 -> Ana menüye atar
                
                // 3. Ana Sayfaya dönüş için bekle ve Listele menüsü
                Thread.sleep(20000); 
                typeString(robot, "L"); // 

                process.waitFor();
                System.out.println("[ADAPTOR] İşlem başarıyla tamamlandı.");

            } catch (Exception e) {
                System.err.println("[HATA] Adaptor çalışırken bir sorun oluştu: " + e.getMessage());
            }
        }).start();
    }


    private void typeString(Robot robot, String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
            boolean isUpperCase = Character.isUpperCase(c);
            
            if (isUpperCase) robot.keyPress(KeyEvent.VK_SHIFT);
            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
            if (isUpperCase) robot.keyRelease(KeyEvent.VK_SHIFT);
            
            Thread.sleep(100);
        }
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(800);
    }

    private void addShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
            }
        }));
    }
}