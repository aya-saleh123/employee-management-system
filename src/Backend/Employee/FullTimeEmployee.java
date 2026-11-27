package src.Backend.employee;
import src.Backend.department.*;
import src.Backend.employee.Employee;
import src.Backend.employee.EmployeeManager;
import src.Backend.employee.EmployeeType;
public class FullTimeEmployee extends Employee{
private double bonus ;
private double basicSalary;
public FullTimeEmployee(String name, int age, String position,DepartmentName departmentName, double basicSalary, double bonus) {
    super(name, age, position, departmentName);
    this.basicSalary = basicSalary;
    this.bonus = bonus;
    EmployeeManager.addEmployee(this);
}
 public double calculateSalary(){
    return basicSalary+bonus;
 }
  
 public EmployeeType getType(){
    return EmployeeType.Full_time;
 }
 
 public double getBonus() {
    return bonus;
 }
 public double getBasicSalary() {
    return basicSalary;
 }
 public void setBonus(double bonus) {
    if (bonus<0)
        throw new IllegalArgumentException("Bonus cannot be negative number");
    this.bonus = bonus;
 }
 public void setBasicSalary(double basicSalary) {
     if (basicSalary<=0)
        throw new IllegalArgumentException("Basic salary cannot be negative number");
    this.basicSalary = basicSalary;
 }

 

}
