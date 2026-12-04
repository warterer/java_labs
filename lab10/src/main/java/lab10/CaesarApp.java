package lab10;

import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Logger;

public class CaesarApp {
    private static final Logger log = LoggerConfig.getLogger();

    private static final String encryptedFile = "encrypted.txt";
    private static final String decryptedFile = "decrypted.txt";
    private static final char key = 'k';

    public static void main(String[] args) {
        log.info("Програму запущено");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Шифрування ===");
            System.out.println("1. Зашифрувати файл в " + encryptedFile);
            System.out.println("2. Розшифрувати " + encryptedFile + " в " + decryptedFile);
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Файл для шифрування: ");
                        CaesarService.encrypt(sc.nextLine().trim(), encryptedFile, key);
                        System.out.println(encryptedFile);
                    }
                    case "2" -> {
                        CaesarService.decrypt(encryptedFile, decryptedFile, key);
                        System.out.println(decryptedFile);
                    }
                    case "0" -> {
                        log.info("Програму завершено");
                        return;
                    }
                    default -> log.warning("Невідома команда: " + choice);
                }
            } catch (IOException e) {
                log.severe("Помилка роботи з файлом: " + e.getMessage());
            }
        }
    }
}
