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