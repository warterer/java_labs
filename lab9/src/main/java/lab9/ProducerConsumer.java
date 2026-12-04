package lab9;

public class ProducerConsumer {
    private static final int BUFFER_SIZE = 10;

    public static void main(String[] args) throws InterruptedException {
        RingBuffer first = new RingBuffer(BUFFER_SIZE);
        RingBuffer second = new RingBuffer(BUFFER_SIZE);

        for (int i = 1; i <= 5; i++) {
            int number = i;
            startDaemon(() -> {
                int message = 1;
                while (true) {
                    first.put("Потік № " + number + " згенерував повідомлення " + message++);
                }
            });
        }

        for (int i = 6; i <= 7; i++) {
            int number = i;
            startDaemon(() -> {
                while (true) {
                    String message = first.take();
                    second.put("Потік № " + number + " переклав повідомлення: " + message);
                }
            });
        }

        for (int i = 1; i <= 100; i++) {
            System.out.println(i + ". " + second.take());
        }
    }

    private interface Task {
        void run() throws InterruptedException;
    }

    private static void startDaemon(Task task) {
        Thread t = new Thread(() -> {
            try {
                task.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        t.setDaemon(true);
        t.start();
    }
}
