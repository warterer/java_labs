package lab10;

import java.io.*;
import java.util.logging.Logger;

public class CaesarService {
    private static final Logger log = LoggerConfig.getLogger();

    public static void encrypt(String inPath, String outPath, char key) throws IOException {
        log.info("Шифрування: " + inPath + " в " + outPath);
        log.finest("Ключ шифрування: " + key);
        try (Reader in = new FileReader(inPath);
             Writer out = new CaesarWriter(new FileWriter(outPath), key)) {
            long count = in.transferTo(out);
            log.fine("Зашифровано символів: " + count);
        }
        log.info("Шифрування завершено");
    }

    public static void decrypt(String inPath, String outPath, char key) throws IOException {
        log.info("Дешифрування: " + inPath + " в " + outPath);
        log.finest("Ключ шифрування: " + key);
        try (Reader in = new CaesarReader(new FileReader(inPath), key);
             Writer out = new FileWriter(outPath)) {
            long count = in.transferTo(out);
            log.fine("Розшифровано символів: " + count);
        }
        log.info("Дешифрування завершено");
    }
}
