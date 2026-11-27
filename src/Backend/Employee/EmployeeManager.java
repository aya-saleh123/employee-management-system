package src.Backend.employee;

import java.util.ArrayList;
import java.io.IOException;

import src.Backend.FileDatabase.*;
import src.Backend.department.*;

public class EmployeeManager {

    private static ArrayList<Employee> employees =
            new ArrayList<>();

    public static boolean addEmployee(Employee employee) {

        if (employee == null)
            return false;

        employees.add(employee);
        saveToFile();

        return true;
    }

    public static boolean updateEmployee(
            int id,
            String newName,
            int newAge,
            String newPosition,
            DepartmentName newDepartment,
            double value1,
            double value2) {

        Employee employee = searchById(id);

        if (employee == null || newDepartment == null)
            return false;

        String normalizedName;
        String normalizedPosition;

        try {

            normalizedName =
                    validateText(newName, "Name");

            normalizedPosition =
                    validateText(newPosition, "Position");

        } catch (IllegalArgumentException e) {
            return false;
        }

        if (newAge < 16 || newAge > 60
                || !Double.isFinite(value1)
                || !Double.isFinite(value2)) {

            return false;
        }

        if (employee instanceof FullTimeEmployee) {

            if (value1 <= 0
                    || value1 > 1_000_000
                    || value2 < 0
                    || value2 > 1_000_000) {

                return false;
            }

        } else if (employee instanceof PartTimeEmployee) {

            if (value1 <= 0
                    || value1 > 1_000_000
                    || value2 <= 0
                    || value2 > 24) {

                return false;
            }
        }

        // Validate all values before changing the employee.

        employee.setName(normalizedName);
        employee.setAge(newAge);
        employee.setPosition(normalizedPosition);

        employee.getDepartment()
                .setDepartment(newDepartment);

        if (employee instanceof FullTimeEmployee) {

            FullTimeEmployee fullTime =
                    (FullTimeEmployee) employee;

            fullTime.setBasicSalary(value1);
            fullTime.setBonus(value2);

        } else if (employee instanceof PartTimeEmployee) {

            PartTimeEmployee partTime =
                    (PartTimeEmployee) employee;

            partTime.setHourlyPayRate(value1);
            partTime.setHours(value2);
        }

        saveToFile();

        return true;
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

        if (text.isEmpty() || text.length() > 50) {
            throw new IllegalArgumentException(
                    fieldName
                    + " must contain 1 to 50 characters."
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

    public static Employee searchById(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id)
                return employee;
        }

        return null;
    }

    public static boolean deleteEmployee(int id) {

        Employee employee = searchById(id);

        if (employee == null)
            return false;

        employees.remove(employee);

        saveToFile();

        return true;
    }

    public static ArrayList<Employee> searchByName(
            String name) {

        ArrayList<Employee> employeesByName =
                new ArrayList<>();

        for (Employee employee : employees) {

            if (employee.getName().equalsIgnoreCase(name)
                    || employee.getName()
                            .toLowerCase()
                            .contains(name.toLowerCase())) {

                employeesByName.add(employee);
            }
        }

        return employeesByName;
    }

    public static ArrayList<Employee> filterByDepartement(
            DepartmentName department) {

        ArrayList<Employee> employeesByDepartment =
                new ArrayList<>();

        for (Employee employee : employees) {

            if (employee.getDepartment()
                    .getDepartmentName()
                    .equals(department)) {

                employeesByDepartment.add(employee);
            }
        }

        return employeesByDepartment;
    }

    public static ArrayList<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    public static boolean saveToFile() {

        try {

            FileHandling.saveEmployees(employees);

            return true;

        } catch (IOException e) {

            System.err.println(
                    "Could not save employees: "
                    + e.getMessage()
            );

            return false;
        }
    }

    public static boolean loadFromFile() {

        try {

            employees = FileHandling.loadEmployees();

        } catch (IOException e) {

            System.err.println(
                    "Could not load employees: "
                    + e.getMessage()
            );

            employees = new ArrayList<>();

            return false;
        }

        // Continue ID numbering after the highest saved ID.

        int maxId = 0;

        for (Employee employee : employees) {
            maxId = Math.max(maxId, employee.getId());
        }

        Employee.count = maxId + 1;

        return true;
    }
}
