class Student {
    static int count;
    static {
        System.out.println("Static block");
    }
    {
        System.out.println("Instance block");
    }
    Student() {
        System.out.println("Constructor " + ++count);
    }
    static void showInfo(int id) {
        System.out.println(id);
    }
    static void showInfo(String n, int age) {
        System.out.println(n + " " + age);
    }
    void print(String s) {
        System.out.println(s);
    }
    void print(String s, int m) {
        System.out.println(s + " " + m);
    }
}

public class Program5 {
    public static void main(String[] args) {
        // Static block runs only once.
        // Instance block, then constructor, run for each of the 3
        // objects.
        Student s = new Student();
        new Student();
        new Student();
        // Overloaded methods are chosen by the arguments passed.
        Student.showInfo(1);
        Student.showInfo("Anu", 20);
        s.print("Java");
        s.print("Java", 90);
    }
}
