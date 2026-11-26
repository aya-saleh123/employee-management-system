package src.Backend.employee;
import src.Backend.department.*;
import src.Backend.employee.Employee;
import src.Backend.employee.EmployeeManager;
import src.Backend.employee.EmployeeType;

public class PartTimeEmployee extends Employee{
private double hourlyPayRate;
private double hours;

public PartTimeEmployee(String name, int age, String position, DepartmentName departmentName, double hourlyPayRate, double hours) {
    super(name, age, position, departmentName);
    this.hourlyPayRate = hourlyPayRate;
    this.hours = hours;
    EmployeeManager.addEmployee(this);
}

public double calculateSalary(){
    return hourlyPayRate*hours;
}

public EmployeeType getType(){
    return EmployeeType.PART_TIME;
}

public double getHourlyPayRate() {
    return hourlyPayRate;
}

public double getHours() {
    return hours;
}

public void setHourlyPayRate(double hourlyPayRate) {
     if (hourlyPayRate<0)
        throw new IllegalArgumentException("Hourly payment rate cannot be negative number");
    this.hourlyPayRate = hourlyPayRate;
}

public void setHours(double hours) {
     if (hours<0)
        throw new IllegalArgumentException("Hours worked cannot be negative number");
    this.hours = hours;
}

}
