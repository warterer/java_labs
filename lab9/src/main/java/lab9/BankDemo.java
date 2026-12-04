package lab9;

import java.util.Random;

public class BankDemo {
    private static final int ACCOUNTS = 100;
    private static final int THREADS = 5000;

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        Bank bank = new Bank();

        Account[] accounts = new Account[ACCOUNTS];
        for (int i = 0; i < ACCOUNTS; i++) {
            accounts[i] = new Account(i, random.nextInt(1001));
        }
        System.out.println("Сума до переказів:    " + total(accounts));

        Thread[] threads = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) {
            threads[i] = new Thread(() -> {
                Random r = new Random();
                Account from = accounts[r.nextInt(ACCOUNTS)];
                Account to = accounts[r.nextInt(ACCOUNTS)];
                bank.transfer(from, to, r.nextInt(500));
            });
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Сума після переказів: " + total(accounts));
    }

    private static long total(Account[] accounts) {
        long sum = 0;
        for (Account a : accounts) {
            sum += a.getBalance();
        }
        return sum;
    }
}
