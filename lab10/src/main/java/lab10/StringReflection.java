package lab10;

import java.lang.reflect.Field;
import java.util.Scanner;

public class StringReflection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            String literal = "Hello";
            System.out.println("Літерал до зміни:    " + literal);
            changeString(literal, "World");
            System.out.println("Літерал після зміни: " + literal);

            String sameLiteral = "Hello";
            System.out.println("Інша змінна з літералом \"Hello\": " + sameLiteral);

            System.out.print("\nВведіть рядок: ");
            String input = sc.nextLine();
            System.out.print("Введіть нове значення: ");
            String replacement = sc.nextLine();

            System.out.println("До зміни:    " + input);
            changeString(input, replacement);
            System.out.println("Після зміни: " + input);
        } catch (ReflectiveOperationException | RuntimeException e) {
            System.out.println("Помилка рефлексії: " + e);
            System.out.println("--add-opens java.base/java.lang=ALL-UNNAMED");
        }
    }

    private static void changeString(String target, String newValue) throws ReflectiveOperationException {
        Field value = String.class.getDeclaredField("value");
        Field coder = String.class.getDeclaredField("coder");
        value.setAccessible(true);
        coder.setAccessible(true);

        value.set(target, value.get(newValue));
        coder.set(target, coder.get(newValue));
    }
}
