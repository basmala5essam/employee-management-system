package DepartmentManager;
import Department.Department;
import enums.DepartmentType;
import java.util.ArrayList;

public class DepartmentManager {
    private static DepartmentManager instance;
    private final ArrayList<Department> departments = new ArrayList<>();

    private DepartmentManager() {}

    public static DepartmentManager getInstance() {
        if (instance == null) instance = new DepartmentManager();
        return instance;
    }

     public void addDepartment(Department d) {
        if (d != null && !departments.contains(d)) {
            departments.add(d);
        }
    }

    public Department findByName(String name) {
        for (Department d : departments) {
            if (d.getDepartmentName().name().equalsIgnoreCase(name.trim())) {
                return d;
            }
        }
        return null;
    }
}