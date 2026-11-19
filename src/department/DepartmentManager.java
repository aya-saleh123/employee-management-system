package src.department;

public class DepartmentManager {
private Department department;
private String departmentName;
private String departmentId;
    public DepartmentManager(Department department) {
        this.department = department;
    }

    
    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be null or empty");
        }
        this.departmentName = departmentName;
    }
    public void setDepartmentId(String departmentId) {
        if (departmentId == null || departmentId.isEmpty()) {
            throw new IllegalArgumentException("Department ID cannot be null or empty");
        }
        this.departmentId = departmentId;
    }
    public Department getDepartment() {
        return department;
    }
}
