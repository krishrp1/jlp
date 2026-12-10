class Buffer {
    int value;
    boolean available = false;
    synchronized void produce(int n) throws InterruptedException {
        while (available) {
            wait();
        }
        value = n;
        available = true;
        System.out.println("Produced: " + value);
        notifyAll();
    }
    synchronized int consume() throws InterruptedException {
        while (!available) {
            wait();
        }
        int n = value;
        available = false;
        System.out.println("Consumed: " + n);
        notifyAll();
        return n;
    }
}
class Producer extends Thread {
    Buffer b;
    Producer(Buffer b) {
        this.b = b;
    }
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                b.produce(i);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
class Consumer extends Thread {
    Buffer b;
    Consumer(Buffer b) {
        this.b = b;
    }
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                b.consume();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
public class Program11 {
    public static void main(String[] args) throws InterruptedException {
        Buffer b = new Buffer();
        Producer p = new Producer(b);
        Consumer c = new Consumer(b);
        p.start();
        c.start();
        p.join();
        c.join();
        System.out.println("Done");
    }
}
