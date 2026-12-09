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