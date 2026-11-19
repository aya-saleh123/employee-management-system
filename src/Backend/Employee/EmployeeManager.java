package src.Backend.Employee;

import java.util.ArrayList;

public class EmployeeManager {
    // list of employees
    private static ArrayList<Employee> employees = new ArrayList<>();
    // function that adds an employee
    public static boolean addEmployee(Employee employee)
    {
        if(employee == null)
            return false;
        employees.add(employee);
        return true;
    }
    //update an employee (departement will be added later)
    public boolean updateEmployee(int id,String newName,int newAge,String newPosition,double value1,double value2) 
    {
        Employee employee = searchById(id);
        if(employee == null)
            return false;
        employee.setAge(newAge);
        employee.setName(newName);
        employee.setPosition(newPosition);
        if (employee instanceof Full_TimeEmployee) 
        {
            Full_TimeEmployee fullTime = (Full_TimeEmployee) employee;
            fullTime.setBasicSalary(value1);
            fullTime.setBonus(value2);
        }   
        else if (employee instanceof Part_TimeEmployee) 
        {
            Part_TimeEmployee partTime = (Part_TimeEmployee) employee;
            partTime.setHourlyPayRate(value1);
            partTime.setHours(value2);
        }

        return true;
    }

    //search by ID
    public Employee searchById(int id)
    {
        for(Employee employee : employees)
        {
            if(employee.getId() == id)
                return employee;
        }
        return null;
    }

    //Delete Employee
    public boolean deleteEmployee(int id)
    {
        Employee employee = searchById(id);
        if(employee == null)
            return false;
        int index = employees.indexOf(employee);
        employees.remove(index);
        return true;
    }
    // search by name
    public ArrayList<Employee> searchByName(String name)
    {
        ArrayList<Employee> employeesByName = new ArrayList<>();
        for(Employee employee : employees)
        {
            if (employee.getName().equalsIgnoreCase(name))
            {
                employeesByName.add(employee);
            }
        }
        return employeesByName;
    }

    //////////////////////////////////// Filter by departement ////////////////////////////////
    /// coming soon...............................................//

    //get employees
    public ArrayList<Employee> getAllEmployees()
    {
        return employees;
    }
    // get employees count 
    public int getEmployeeCount()
    {
        return employees.size();
    }
    
    

}
