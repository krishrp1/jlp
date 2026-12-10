class Complex {
    double real, imag;
    final int FIXED = 100;
    Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }
    void display() {
        System.out.println(real + " + " + imag + "i");
    }
    Complex add(Complex c) {
        return add(c.real, c.imag);
    }
    Complex add(double r, double i) {
        return new Complex(real + r, imag + i);
    }
    void swap(Complex a,
            Complex b) { // objects: changes are seen by caller
        double r = a.real, i = a.imag;
        a.real = b.real;
        a.imag = b.imag;
        b.real = r;
        b.imag = i;
    }
    void swap(int x, int y) { // primitives: only copies change
        int t = x;
        x = y;
        y = t;
    }
    int factorial(int n) {
        return n <= 1 ? 1 : n * factorial(n - 1);
    }
}

public class Program2 {
    public static void main(String[] args) {
        Complex a = new Complex(1, 2), b = new Complex(3, 4);
        a.add(b).display();
        a.add(5, 5).display();
        a.swap(a, b);
        a.display();
        b.display();
        int x = 10, y = 20;
        a.swap(x, y);
        System.out.println(x + " " + y);
        System.out.println(a.factorial(5) + " " + a.FIXED);
    }
}
