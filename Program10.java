class MyThread extends Thread {
    volatile boolean paused, stopped;
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                synchronized (this) {
                    while (paused && !stopped) wait();
                }
                if (stopped)
                    break;
                System.out.println(getName() + " " + i);
                sleep(200);
            }
        } catch (InterruptedException e) {
        }
    }
    void pause() {
        paused = true;
    }
    synchronized void unpause() {
        paused = false;
        notify();
    }
    synchronized void end() {
        stopped = true;
        notify();
    }
}

public class Program10 {
    static void states(MyThread[] t) {
        for (MyThread x : t)
            System.out.println(x.getName() + " " + x.getState());
    }
    public static void main(String[] args) throws InterruptedException {
        MyThread[] t = {new MyThread(), new MyThread(), new MyThread()};
        t[0].setPriority(1);
        t[2].setPriority(10);
        states(t);
        for (MyThread x : t) x.start();
        states(t);
        Thread.sleep(300);
        t[0].pause();
        System.out.println("Suspended first");
        Thread.sleep(400);
        t[0].unpause();
        System.out.println("Resumed first");
        t[1].end();
        System.out.println("Stopped second");
        for (MyThread x : t) x.join();
        states(t);
    }
}
