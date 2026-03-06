interface EmployeePrototype extends Cloneable {
    EmployeePrototype clone();
}

class Employee implements EmployeePrototype {
    private String name;
    private String role;
    private double salary;

    public Employee(String name, String role, double salary) {
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    @Override
    public EmployeePrototype clone() {
        return new Employee(this.name, this.role, this.salary);
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', role='" + role + "', salary=" + salary + "}";
    }
}

public class PrototypeDemo {
    public static void main(String[] args) {
        Employee base = new Employee("Jim", "Software Engineer", 70000);

        Employee e1 = (Employee) base.clone();
        e1 = new Employee("Abid", "Developer", 50000);

        Employee e2 = (Employee) base.clone();
        e2 = new Employee("Ifty", "Tester", 60000);

        System.out.println("Original: " + base);
        System.out.println("Employee 1: " + e1);
        System.out.println("Employee 2: " + e2);
    }
}
