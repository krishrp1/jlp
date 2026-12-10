class Counter {
    int count;
    void increment() {
        synchronized (this) {
            count++;
        }
    }
}
class Worker1 extends Thread {
    Counter c;
    Worker1(Counter c) {
        this.c = c;
    }
    public void run() {
        for (int i = 0; i < 1000; i++) c.increment();
    }
}
class Worker2 implements Runnable {
    Counter c;
    Worker2(Counter c) {
        this.c = c;
    }
    public void run() {
        for (int i = 0; i < 1000; i++) c.increment();
    }
}

public class Program9 {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        Thread t1 = new Worker1(c), t2 = new Thread(new Worker2(c));
        t1.setPriority(10);
        t2.setPriority(1);
        System.out.println(t1.isAlive() + " " + t2.isAlive());
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(t1.isAlive() + " " + t2.isAlive());
        System.out.println("Count = " + c.count);
    }
}
