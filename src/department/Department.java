package src.department;

public class Department {
private DepartmentName department;
private String departmentId;
    public Department(DepartmentName department, String departmentId) {
        this.department = department;
        setDepartmentId(departmentId);
    }

    public void setDepartmentId(String departmentId) {
        if (departmentId == null || departmentId.isEmpty()) {
            throw new IllegalArgumentException("Department ID cannot be null or empty");
        }
        else 
        {
        if(department==DepartmentName.IT)
        {
                this.departmentId = "#01-IT";
        }
        else if(department==DepartmentName.HumanResources)
        {
                this.departmentId = "#02-HR";
        }
        else if(department==DepartmentName.Finance)
        {
                this.departmentId = "#03-FIN";
        }
        else if(department==DepartmentName.Marketing)
        {
                this.departmentId = "#04-MKT";
        }
        else if(department==DepartmentName.Sales)
        {
                this.departmentId = "#05-SAL";

  
        }
    }
       
    }

    public DepartmentName getDepartment() {
        return department;
    }
}
