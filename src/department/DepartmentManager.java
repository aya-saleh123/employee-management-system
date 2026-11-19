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
                this.departmentId = "#01-IT";
        }
        else if(department==Department.HumanResources)
        {
                this.departmentId = "#02-HR";
        }
        else if(department==Department.Finance)
        {
                this.departmentId = "#03-FIN";
        }
        else if(department==Department.Marketing)
        {
                this.departmentId = "#04-MKT";
        }
        else if(department==Department.Sales)
        {
                this.departmentId = "#05-SAL";

  
        }
    }
       
    }

    public Department getDepartment() {
        return department;
    }
}
