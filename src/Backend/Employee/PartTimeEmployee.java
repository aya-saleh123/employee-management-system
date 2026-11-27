
package src.Backend.employee;

import src.Backend.department.DepartmentName;

public class PartTimeEmployee extends Employee {

    private double hourlyPayRate;
    private double hours;

    public PartTimeEmployee(
            String name,
            int age,
            String position,
            DepartmentName departmentName,
            double hourlyPayRate,
            double hours) {

        super(name, age, position, departmentName);

        setHourlyPayRate(hourlyPayRate);
        setHours(hours);

        EmployeeManager.addEmployee(this);
    }

    @Override
    public double calculateSalary() {
        return hourlyPayRate * hours;
    }

    @Override
    public EmployeeType getType() {
        return EmployeeType.Part_time;
    }

    public double getHourlyPayRate() {
        return hourlyPayRate;
    }

    public double getHours() {
        return hours;
    }

    public void setHourlyPayRate(double hourlyPayRate) {
        validateHourlyPayRate(hourlyPayRate);
        this.hourlyPayRate = hourlyPayRate;
    }

    public static void validateHourlyPayRate(double hourlyPayRate) {
        if (!Double.isFinite(hourlyPayRate)
                || hourlyPayRate <= 0
                || hourlyPayRate > 1_000_000) {

            throw new IllegalArgumentException(
                    "Hourly rate must be greater than 0 "
                    + "and at most 1,000,000."
            );
        }
    }

    public void setHours(double hours) {
        validateHours(hours);
        this.hours = hours;
    }

    public static void validateHours(double hours) {
        if (!Double.isFinite(hours)
                || hours <= 0
                || hours > 24) {

            throw new IllegalArgumentException(
                    "Working hours must be greater than 0 "
                    + "and at most 24."
            );
        }
    }
}
