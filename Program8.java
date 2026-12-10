import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String m) {
        super(m);
    }
}
class InvalidEmailException extends RuntimeException {
    InvalidEmailException(String m) {
        super(m);
    }
}
class ServiceException extends Exception {
    ServiceException(Throwable cause) {
        super(cause);
    }
}

public class Program8 {
    static void low() {
        int x = 1 / 0;
    }
    static void service() throws ServiceException {
        try {
            low();
        } catch (ArithmeticException e) {
            throw new ServiceException(e);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name, age, email:");
        String name = sc.nextLine();
        int age = Integer.parseInt(sc.nextLine());
        String email = sc.nextLine();
        try {
            if (age < 18 || age > 60)
                throw new InvalidAgeException("Invalid age");
            int at = email.indexOf('@');
            if (at < 0 || email.indexOf('.', at) < 0)
                throw new InvalidEmailException("Invalid email");
            System.out.println("Welcome " + name);
        } catch (InvalidAgeException | InvalidEmailException e) {
            System.out.println(e.getMessage());
        }
        try {
            service();
        } catch (ServiceException e) {
            System.out.println("Cause: " + e.getCause());
        }
    }
}
