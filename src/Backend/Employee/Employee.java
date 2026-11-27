
package src.Backend.employee;

import java.io.Serializable;
import src.Backend.department.*;

public abstract class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    static int count = 1;

    private int id;
    private String name;
    private int age;
    private String position;
    private Department department;

    public Employee(
            String name,
            int age,
            String position,
            DepartmentName departmentName) {

        setName(name);
        setAge(age);
        setPosition(position);

        this.id = count;
        count++;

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
        this.name = validateName(name);
    }

    public void setAge(int age) {
        validateAge(age);
        this.age = age;
    }

    public void setPosition(String position) {
        this.position = validatePosition(position);
    }

    public static String validateName(String name) {
        return validateText(name, "Name");
    }

    public static void validateAge(int age) {
        if (age < 16 || age > 60) {
            throw new IllegalArgumentException(
                    "Age must be between 16 and 60."
            );
        }
    }

    public static String validatePosition(String position) {
        return validateText(position, "Position");
    }

    private static String validateText(
            String text,
            String fieldName) {

        if (text == null) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be empty."
            );
        }

        text = text.trim().replaceAll("\\s+", " ");

        if (text.isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be empty."
            );
        }

        if (text.length() > 50) {
            throw new IllegalArgumentException(
                    fieldName + " must not exceed 50 characters."
            );
        }

        for (char c : text.toCharArray()) {

            if (!Character.isLetter(c) && c != ' ') {
                throw new IllegalArgumentException(
                        fieldName
                        + " must contain only letters and spaces."
                );
            }
        }

        return text;
    }
}
