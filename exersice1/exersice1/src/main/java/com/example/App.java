// Employee.java
abstract class Employee {
    protected String name;
    protected String id;

    // Constructor
    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // Concrete method
    public void displayInfo() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
    }

    // Abstract method
    public abstract double calculateSalary();
}

// FullTimeEmployee.java
class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, String id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

// HourlyEmployee.java
class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String id, double hourlyRate, double hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

// Main.java (کلاس اصلی برای اجرای برنامه)
public class exersice1{
    public static void main(String[] args) {
        // ایجاد نمونه‌هایی از کارمندان
        Employee fullTimeEmp = new FullTimeEmployee("علی احمدی", "FT001", 5000.0);
        Employee hourlyEmp = new HourlyEmployee("مریم کریمی", "HR001", 20.0, 160.0);

        // نمایش اطلاعات و حقوق کارمند تمام وقت
        System.out.println("--- Full-Time Employee ---");
        fullTimeEmp.displayInfo();
        System.out.println("Monthly Salary: $" + fullTimeEmp.calculateSalary());
        System.out.println();

        // نمایش اطلاعات و حقوق کارمند ساعتی
        System.out.println("--- Hourly Employee ---");
        hourlyEmp.displayInfo();
        System.out.println("Monthly Salary: $" + hourlyEmp.calculateSalary());
        System.out.println();

        // نمایش مجموع حقوق همه کارمندان (مثال استفاده از آرایه)
        Employee[] employees = {fullTimeEmp, hourlyEmp};
        double totalSalary = 0;
        for (Employee emp : employees) {
            totalSalary += emp.calculateSalary();
        }
        System.out.println("Total Salary of all employees: $" + totalSalary);
    }
}