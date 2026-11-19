package src.Backend.Employee;

public class Part_TimeEmployee extends Employee{
private double hourlyPayRate;
private double hours;

public Part_TimeEmployee(String name, int age, String position, double hourlyPayRate, double hours) {
    super(name, age, position);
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
