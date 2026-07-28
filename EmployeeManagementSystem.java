import java.util.Scanner;

class Employee {
    private String empId;
    private String empName;
    private String department;
    private double salary;

    public Employee(String empId, String empName, String department, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public String getEmpId() { return empId; }
    public String getEmpName() { return empName; }
    public double getSalary() { return salary; }

    // Setters
    public void setSalary(double salary) { this.salary = salary; }
    public void setDepartment(String department) { this.department = department; }

    public void display() {
        System.out.println("ID: " + empId + " | Name: " + empName +
                           " | Dept: " + department + " | Salary: " + salary);
    }
}

class EmployeeManagement {
    private Employee[] employees;
    private int count;

    public EmployeeManagement(int size) {
        employees = new Employee[size];
        count = 0;
    }

    public void addEmployee(String id, String name, String dept, double salary) {
        employees[count] = new Employee(id, name, dept, salary); // Object
        count++;
        System.out.println("Employee Added!");
    }

    public void viewAll() {
        for (int i = 0; i < count; i++) employees[i].display();
    }

    public void updateSalary(String id, double newSalary) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getEmpId().equals(id)) {
                employees[i].setSalary(newSalary);
                System.out.println("Salary Updated!");
                return;
            }
        }
        System.out.println("Employee Not Found!");
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeManagement em = new EmployeeManagement(50);
        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Salary");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Dept: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();
                    em.addEmployee(id, name, dept, sal);
                    break;
                case 2: em.viewAll(); break;
                case 3:
                    System.out.print("Enter ID: ");
                    String uid = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    em.updateSalary(uid, sc.nextDouble());
                    break;
                case 4: System.out.println("Thank You! 👨‍💼"); break;
                default: System.out.println("Invalid Choice!");
            }
        } while (choice!= 4);
        sc.close();
    }
}