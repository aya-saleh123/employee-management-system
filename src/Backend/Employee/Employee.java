package src.Backend.employee;

import java.io.Serializable;

import src.Backend.department.*;
import src.Backend.employee.EmployeeType;

public abstract class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    static int count = 1;
    private int id;
    private String name;
    private int age;
    private String position; // job title of the employee
    private Department department; // l7d ma department class yt3ml

    public Employee(String name, int age, String position, DepartmentName departmentName) {
        this.name = name;
        this.age = age;
        this.position = position;
        this.id = count; // automatic id
        count = count + 1;
        this.department = new Department(departmentName);
    }

    public abstract double calculateSalary();

    public abstract EmployeeType getType();

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Department getDepartment() {
        return department;
    }

    public String getPosition() {
        return position;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        for (char c : name.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ')
                throw new IllegalArgumentException("Name must contain only letters");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age <= 0 || age>=60 || age<16)
            throw new IllegalArgumentException("Age must be positive number and below 60");
        this.age = age;
    }

    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty())
            throw new IllegalArgumentException("Position cannot be empty");

        for (char c : position.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ')
                throw new IllegalArgumentException("Position must contain only letters");
        }
        this.position = position; // toka: shokrn yaryoura
    }
}
