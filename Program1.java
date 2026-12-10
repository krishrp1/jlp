interface Chargeable {
    void charge();
}

class Vehicle {
    Vehicle(String s) {
        System.out.println("Vehicle constructor: " + s);
    }
    void display() {
        System.out.println("Vehicle");
    }
}
class Car extends Vehicle {
    Car(String s) {
        super(s);
        System.out.println("Car constructor");
    }
    void display() {
        super.display();
        System.out.println("Car");
    }
}
class ElectricCar extends Car implements Chargeable {
    ElectricCar(String s) {
        super(s);
        System.out.println("ElectricCar constructor");
    }
    void display() {
        super.display();
        System.out.println("ElectricCar");
    }
    public void charge() {
        System.out.println("Charging...");
    }
}

public class Program1 {
    public static void main(String[] args) {
        Vehicle v = new ElectricCar("Tata");
        v.display();
        Chargeable c = (ElectricCar) v;
        c.charge();
    }
}
