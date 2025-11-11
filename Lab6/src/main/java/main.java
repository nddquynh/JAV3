import com.poly.dao.DepartmentDAO;
import com.poly.dao.EmployeeDAO;

public class main {
    public static void main(String[] args) {
        System.out.println("===== CHECK DEPARTMENTS =====");
        new DepartmentDAO().findAll().forEach(d -> 
            System.out.println(d.getId() + " | " + d.getName() + " | " + d.getDescription())
        );

        System.out.println("\n===== CHECK EMPLOYEES =====");
        new EmployeeDAO().findAll().forEach(e -> 
            System.out.println(e.getId() + " | " + e.getFullname() + " | " + e.getSalary())
        );
    }
}
