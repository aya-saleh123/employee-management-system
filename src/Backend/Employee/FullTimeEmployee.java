
package src.Backend.employee;

import src.Backend.department.DepartmentName;

public class FullTimeEmployee extends Employee {

    private double bonus;
    private double basicSalary;

    public FullTimeEmployee(
            String name,
            int age,
            String position,
            DepartmentName departmentName,
            double basicSalary,
            double bonus) {

        super(name, age, position, departmentName);

        setBasicSalary(basicSalary);
        setBonus(bonus);

        EmployeeManager.addEmployee(this);
    }

    @Override
    public double calculateSalary() {
        return basicSalary + bonus;
    }

    @Override
    public EmployeeType getType() {
        return EmployeeType.Full_time;
    }

    public double getBonus() {
        return bonus;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBonus(double bonus) {
        validateBonus(bonus);
        this.bonus = bonus;
    }

    public static void validateBonus(double bonus) {
        if (!Double.isFinite(bonus)
                || bonus < 0
                || bonus > 1_000_000) {

            throw new IllegalArgumentException(
                    "Bonus must be between 0 and 1,000,000."
            );
        }
    }

    public void setBasicSalary(double basicSalary) {
        validateBasicSalary(basicSalary);
        this.basicSalary = basicSalary;
    }

    public static void validateBasicSalary(double basicSalary) {
        if (!Double.isFinite(basicSalary)
                || basicSalary <= 0
                || basicSalary > 1_000_000) {

            throw new IllegalArgumentException(
                    "Basic salary must be greater than 0 "
                    + "and at most 1,000,000."
            );
        }
    }
}
