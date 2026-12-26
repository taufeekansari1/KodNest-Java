package HomeworkQuestions;

class Employee {
    int employeeId;
    String name;
    double salary;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = 20000;
    }

    Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    double calculateAnnualSalary() {
        return salary * 12;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Monthly Salary: " + salary);
        System.out.println("Annual Salary: " + calculateAnnualSalary());
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Taufeek");
        Employee e2 = new Employee(102, "Rahul", 30000);
        Employee e3 = new Employee(103, "Aman", 40000);

        e1.displayDetails();
        System.out.println("----------------");
        e2.displayDetails();
        System.out.println("----------------");
        e3.displayDetails();
    }
}