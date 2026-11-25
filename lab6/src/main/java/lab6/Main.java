package lab6;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final int SIZE = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RedBlackTree tree = new RedBlackTree();
        while (true) {
            System.out.println("\n=== Червоно-чорне дерево ===");
            System.out.println("1. Додати число");
            System.out.println("2. Видалити число");
            System.out.println("3. Обхід (за зростанням)");
            System.out.println("4. Показати дерево");
            System.out.println("5. Заповнити випадковими числами");
            System.out.println("6. Заповнити впорядкованими числами");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Число: ");
                        tree.insert(Integer.parseInt(sc.nextLine().trim()));
                    }
                    case "2" -> {
                        System.out.print("Число: ");
                        if (!tree.delete(Integer.parseInt(sc.nextLine().trim()))) {
                            System.out.println("Такого числа немає в дереві.");
                        }
                    }
                    case "3" -> tree.inorder();
                    case "4" -> tree.print();
                    case "5" -> {
                        int[] a = new Random().ints(SIZE, 0, 100).toArray();
                        tree = fill(a);
                    }
                    case "6" -> {
                        int[] a = new Random().ints(SIZE, 0, 100).toArray();
                        Arrays.sort(a);
                        tree = fill(a);
                    }
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Невідома команда.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: потрібно ввести ціле число.");
            }
        }
    }

    private static RedBlackTree fill(int[] a) {
        System.out.println("Масив: " + Arrays.toString(a));
        RedBlackTree tree = new RedBlackTree();
        for (int x : a) {
            tree.insert(x);
        }
        tree.print();
        return tree;
    }
}
