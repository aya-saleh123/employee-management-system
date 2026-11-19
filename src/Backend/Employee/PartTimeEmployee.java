package src.backend.employee;
import src.department.*;

public class PartTimeEmployee extends Employee{
private double hourlyPayRate;
private double hours;

public PartTimeEmployee(String name, int age, String position, Department department, double hourlyPayRate, double hours) {
    super(name, age, position, department);
    this.hourlyPayRate = hourlyPayRate;
    this.hours = hours;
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
