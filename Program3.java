abstract class Employee {
    static int count;
    double salary;
    Employee(double salary) {
        this.salary = salary;
        count++;
    }
    abstract double calculateSalary();
    void display() {
        System.out.println("Salary: " + calculateSalary());
    }
}
class Manager extends Employee {
    Manager(double s) {
        super(s);
    }
    double calculateSalary() {
        return salary * 1.20;
    }
}
class Developer extends Employee {
    Developer(double s) {
        super(s);
    }
    double calculateSalary() {
        return salary * 1.10;
    }
}

public class Program3 {
    public static void main(String[] args) {
        Employee[] list = {new Manager(50000), new Developer(40000)};
        for (Employee e : list) e.display();
        System.out.println("Employees: " + Employee.count);
    }
}
