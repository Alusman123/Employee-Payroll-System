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

for (int i = 0; i < total; i++) {
input.nextLine();
System.out.println("\nEmployee " + (i + 1));
System.out.print("Enter Employee Name: ");
String name = input.nextLine();
System.out.print("Enter Rate Per Hour: ");
double rate = input.nextDouble();
System.out.print("Enter Total Hours: ");
double hours = input.nextDouble();
System.out.print("Enter Days Worked: ");
int days = input.nextInt();
System.out.println("\nSelect Employee Type:");
System.out.println("1. Full-Time Employee");
System.out.println("2. Part-Time Employee");
System.out.print("Enter Choice: ");
int choice = input.nextInt();
if (choice == 1) {
employees[i] = new FullTimeEmployee(
name, rate, hours, days
);
} else if (choice == 2) {
employees[i] = new PartTimeEmployee(
name, rate, hours, days
);
} else {
System.out.println("Invalid Choice!");
i--;
continue;
}
}
double totalGrossIncome = 0;
System.out.println(" PAYROLL REPORT");
System.out.println("Company Name: " + companyName);
System.out.println("Pay Period: " + payPeriod);
for (int i = 0; i < total; i++) {
System.out.println("\nEmployee No. " + (i + 1));
System.out.println("----------------------------------");
employees[i].displayInfo();

double grossIncome =
employees[i].calculateGrossIncome();
System.out.printf("Gross Income: %.2f%n",
grossIncome);
totalGrossIncome += grossIncome;
}

System.out.println(" PAYROLL SUMMARY");
System.out.println("Company Name: " + companyName);
System.out.println("Pay Period: " + payPeriod);
System.out.println("Total Employees: "
+ Employee.employeeCount);
System.out.printf("Total Gross Income: %.2f%n",
totalGrossIncome);
System.out.println(" END OF PAYROLL REPORT");
input.close();
}
}


