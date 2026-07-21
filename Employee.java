public class Employee {

    private int id;
    private String name;
    private String department;
    private double basicSalary;

    public Employee(int id, String name, String department, double basicSalary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double calculateHRA() {
        return basicSalary * 0.20;
    }

    public double calculateDA() {
        return basicSalary * 0.10;
    }

    public double calculateTax() {
        return basicSalary * 0.05;
    }

    public double calculateNetSalary() {
        return basicSalary + calculateHRA() + calculateDA() - calculateTax();
    }

    @Override
    public String toString() {
        return "Employee ID : " + id +
               "\nName : " + name +
               "\nDepartment : " + department +
               "\nBasic Salary : ₹" + basicSalary +
               "\nHRA : ₹" + calculateHRA() +
               "\nDA : ₹" + calculateDA() +
               "\nTax : ₹" + calculateTax() +
               "\nNet Salary : ₹" + calculateNetSalary();
    }
}