package src.department;

public class DepartmentManager {
private Department department;
private String departmentId;
    public DepartmentManager(Department department, String departmentId) {
        this.department = department;
        setDepartmentId(departmentId);
    }

    public void setDepartmentId(String departmentId) {
        if (departmentId == null || departmentId.isEmpty()) {
            throw new IllegalArgumentException("Department ID cannot be null or empty");
        }
        else 
        {
        if(department==Department.IT)
        {
            
        }

        this.departmentId = departmentId;
        }
       
    }


    public Department getDepartment() {
        return department;
    }
}
