package lab9;

public class RingBuffer {
    private final String[] data;
    private int head = 0;
    private int tail = 0;

    public RingBuffer(int capacity) {
        data = new String[capacity + 1];
    }

    public synchronized void put(String value) throws InterruptedException {
        while (next(tail) == head) {
            wait();
        }
        data[tail] = value;
        tail = next(tail);
        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (head == tail) {
            wait();
        }
        String value = data[head];
        data[head] = null;
        head = next(head);
        notifyAll();
        return value;
    }

    private int next(int index) {
        return (index + 1) % data.length;
    }
}
