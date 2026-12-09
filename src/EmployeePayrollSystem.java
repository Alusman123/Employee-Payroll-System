import java.util.Scanner;

interface Payable {
double calculateGrossIncome();
}

abstract class Employee implements Payable {
private String employeeName;
private double ratePerHour;
private double totalHours;
private int daysWorked;
static int employeeCount = 0; 
}

public Employee(String name, double rate,
double hours, int days) {
this.employeeName = name;
this.ratePerHour = rate;
this.totalHours = hours;
this.daysWorked = days;
employeeCount++;

}

public String getEmployeeName() {
return employeeName;
}
public double getRatePerHour() {
return ratePerHour;
}
public double getTotalHours() {
return totalHours;
}
public int getDaysWorked() {
return daysWorked;
}

public abstract double calculateGrossIncome();

public void displayInfo() {
System.out.println("Employee Name: " + employeeName);
System.out.println("Rate Per Hour: " + ratePerHour);
System.out.println("Total Hours: " + totalHours);
System.out.println("Days Worked: " + daysWorked);
}
}

class FullTimeEmployee extends Employee {
public FullTimeEmployee(String name, double rate,
double hours, int days) {
super(name, rate, hours, days);
}

@Override
public double calculateGrossIncome() {
return getRatePerHour() * getTotalHours();
}
}

class PartTimeEmployee extends Employee {
public PartTimeEmployee(String name, double rate,
double hours, int days) {
super(name, rate, hours, days);
}

@Override
public double calculateGrossIncome() {
return getRatePerHour() * getTotalHours();
}
}

public class EmployeePayrollSystem {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.println(" EMPLOYEE PAYROLL SYSTEM");
// Company Information

System.out.print("Enter Company Name: ");
String companyName = input.nextLine();
System.out.print("Enter Pay Period: ");
String payPeriod = input.nextLine();

System.out.print("Enter Total Employees: ");
int total = input.nextInt();

Employee[] employees = new Employee[total];
