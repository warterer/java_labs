package lab8;

import java.util.Random;
import java.util.concurrent.ForkJoinPool;

public class Main {
    private static final int SIZE = 1_000_000;

    public static void main(String[] args) {
        int[] array = new int[SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            array[i] = random.nextInt(101);
        }

        ForkJoinPool pool = new ForkJoinPool();
        long forkJoinSum = pool.invoke(new SumTask(array, 0, array.length));

        long checkSum = 0;
        for (int x : array) {
            checkSum += x;
        }

        System.out.println("ForkJoin сума:  " + forkJoinSum);
        System.out.println("Звичайна сума:  " + checkSum);
    }
}
