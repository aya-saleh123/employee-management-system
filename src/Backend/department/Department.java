package src.Backend.department;

import java.io.Serializable;

public class Department implements Serializable {
        private static final long serialVersionUID = 1L;
        private DepartmentName department;
        private String departmentId;

        public Department(DepartmentName department) {
                setDepartment(department);
        }

        public void setDepartment(DepartmentName department) {
                if (department == null)
                        return;
                if (department == DepartmentName.IT) {
                        this.departmentId = "#01-IT";
                        this.department = DepartmentName.IT;
                } else if (department == DepartmentName.HumanResources) {
                        this.departmentId = "#02-HR";
                        this.department = DepartmentName.HumanResources;
                } else if (department == DepartmentName.Finance) {
                        this.departmentId = "#03-FIN";
                        this.department = DepartmentName.Finance;
                } else if (department == DepartmentName.Marketing) {
                        this.departmentId = "#04-MKT";
                        this.department = DepartmentName.Marketing;
                } else if (department == DepartmentName.Sales) {
                        this.departmentId = "#05-SAL";
                        this.department = DepartmentName.Sales;

                }

        }

        public DepartmentName getDepartmentName() {
                return department;
        }
}
