import java.util.ArrayList;
import java.util.Scanner;

public class EmployeePayrollSystem {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n Employee Payroll System ");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Payroll Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    payrollReport();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    static void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        employees.add(new Employee(id, name, dept, salary));

        System.out.println("Employee Added Successfully!");
    }

    static void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No Employee Found.");
            return;
        }

        for (Employee e : employees) {
            System.out.println("");
            System.out.println(e);
        }
    }

    static void searchEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Employee e : employees) {

            if (e.getId() == id) {

                System.out.println(e);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Employee Not Found.");
    }

    static void payrollReport() {

        if (employees.isEmpty()) {
            System.out.println("No Employee Data.");
            return;
        }
 
        double totalSalary = 0;

        System.out.println("\n Payroll Report ");

        for (Employee e : employees) {

            System.out.println(" ");
            System.out.println(e.getName());
            System.out.println("Net Salary : ₹" + e.calculateNetSalary());

            totalSalary += e.calculateNetSalary();
        }

        System.out.println(" ");
        System.out.println("Total Employees : " + employees.size());
        System.out.println("Total Payroll : ₹" + totalSalary);
    }
}