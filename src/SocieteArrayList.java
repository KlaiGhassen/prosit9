import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employee> {
    List<Employee> employees;

    public SocieteArrayList() {
        employees = new ArrayList<>();
    }

    @Override
    public void ajouterEmploye(Employee employee) {
        employees.add(employee);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employee employee : employees) {
            if (employee.getFirstName().equals(nom)) return true;
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employee employee) {
        return employees.contains(employee);
    }

    @Override
    public void supprimerEmploye(Employee employee) {
        employees.remove(employee);
    }

    @Override
    public void displayEmploye() {
        System.out.println("Liste des employees:" + employees);
    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(employees);
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Comparator<Employee> NameCretieria = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.getNameDepartment().compareTo(o2.getNameDepartment());
            }
        };
        Comparator<Employee> GradeCreteria = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.getGrade() - o2.getGrade();
            }
        };


        Comparator<Employee> salaryCreteria = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return (int) (o1.getSalary() - o2.getSalary());
            }
        };
        Collections.sort(employees, NameCretieria.thenComparing(GradeCreteria));
    }

}


