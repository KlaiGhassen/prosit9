import java.util.Objects;

public class Department implements Comparable<Department> {
    private int id, nbrEmployees;
    private String name;

    public Department(int id, int nbrEmployees, String name) {
        this.id = id;
        this.nbrEmployees = nbrEmployees;
        this.name = name;
    }

    public Department() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNbrEmployees() {
        return nbrEmployees;
    }

    public void setNbrEmployees(int nbrEmployees) {
        this.nbrEmployees = nbrEmployees;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Department that)) return false;
        return id == that.id && nbrEmployees == that.nbrEmployees && Objects.equals(name, that.name);
    }


    @Override
    public int compareTo(Department o) {
        return this.id - o.id;
    }
}
