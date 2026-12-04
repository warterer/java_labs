package lab10;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.Logger;

public class CaesarApp {
    private static final Logger log = LoggerConfig.getLogger();

    private static final String encryptedFile = "encrypted.txt";
    private static final String decryptedFile = "decrypted.txt";
    private static final char key = 'k';
    private static final String bundle = "location.messages";

    private static ResourceBundle messages = ResourceBundle.getBundle(bundle, Locale.forLanguageTag("uk"));

    public static void main(String[] args) {
        log.info("Програму запущено");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== " + msg("menu.title") + " ===");
            System.out.println(msg("menu.encrypt", encryptedFile));
            System.out.println(msg("menu.decrypt", encryptedFile, decryptedFile));
            System.out.println(msg("menu.language"));
            System.out.println(msg("menu.exit"));
            System.out.print(msg("menu.choice") + " ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print(msg("prompt.file") + " ");
                        CaesarService.encrypt(sc.nextLine().trim(), encryptedFile, key);
                        System.out.println(msg("done", encryptedFile));
                    }
                    case "2" -> {
                        CaesarService.decrypt(encryptedFile, decryptedFile, key);
                        System.out.println(msg("done", decryptedFile));
                    }
                    case "3" -> chooseLanguage(sc);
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

    private static void chooseLanguage(Scanner sc) {
        System.out.println(msg("language.title"));
        System.out.println("1. Українська");
        System.out.println("2. English");
        System.out.print(msg("menu.choice") + " ");
        String tag = switch (sc.nextLine().trim()) {
            case "1" -> "uk";
            case "2" -> "en";
            default -> null;
        };
        if (tag == null) {
            log.warning("Невідома мова");
            return;
        }
        messages = ResourceBundle.getBundle(bundle, Locale.forLanguageTag(tag));
        log.info("Мову змінено на " + tag);
        System.out.println(msg("language.changed"));
    }

    private static String msg(String key, Object... args) {
        return MessageFormat.format(messages.getString(key), args);
    }
}
