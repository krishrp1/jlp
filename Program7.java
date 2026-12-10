class A {
    A(int x) {
        System.out.println("A constructor, x = " + x);
    }
    void show() {
        System.out.println("A.show()");
    }
}
class B extends A {
    // Without super(x), compile-time error: Java calls super(), but A()
    // does not exist.
    B(int x) {
        super(x);
        System.out.println("B constructor");
    }
}
class C extends B {
    C(int x) {
        super(x);
        System.out.println("C constructor");
    }
    void show() {
        super.show();
        System.out.println("C.show()");
    }
}

public class Program7 {
    public static void main(String[] args) {
        new C(7).show();
    }
}
