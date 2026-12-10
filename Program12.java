enum TrafficLight {
    RED(3),
    GREEN(5),
    YELLOW(2);
    int duration;
    TrafficLight(int duration) {
        this.duration = duration;
    }
    TrafficLight next() {
        switch (this) {
            case RED:
                return GREEN;
            case GREEN:
                return YELLOW;
            case YELLOW:
                return RED;
            default:
                return RED;
        }
    }
}
class SignalThread extends Thread {
    public void run() {
        TrafficLight light = TrafficLight.RED;
        // 10 state changes
        for (int i = 0; i <= 10; i++) {
            System.out.println("Signal: " + light);
            if (i < 10) {
                try {
                    Thread.sleep(light.duration * 1000L);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                light = light.next();
            }
        }
    }
}
public class Program12 {
    public static void main(String[] args) {
        System.out.println("Traffic Light Values:");
        for (TrafficLight t : TrafficLight.values()) {
            System.out.println(t);
        }
        TrafficLight t = TrafficLight.valueOf("RED");
        System.out.println("Value: " + t);
        System.out.println("Ordinal: " + t.ordinal());
        SignalThread st = new SignalThread();
        st.start();
    }
}
