import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartment<Department> {
    Set<Department> departments;

    public DepartementHashSet() {
        departments = new HashSet<>();

    }

    @Override
    public void ajouterDepartement(Department department) {
        this.departments.add(department);
    }

    @Override
    public boolean rechercherDepartement(String nom) {
        Iterator<Department> iterator = departments.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getName().equals(nom)) return true;

        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Department department) {
        return departments.contains(department);
    }

    @Override
    public void supprimerDepartement(Department department) {
        departments.remove(department);
    }

    @Override
    public void displayDepartement() {
        System.out.println("Departements:" + this.departments);
    }

    @Override
    public TreeSet<Department> trierDepartementById() {
        TreeSet<Department> departmentTreeSet = new TreeSet<>(this.departments);
        return departmentTreeSet;
    }
}
