import java.util.Objects;

public class Employee implements Comparable<Employee> {
    private int id;
    private String firstName, lastName, nameDepartment;
    private int grade;
    private float salary;

    public Employee(int id, String firstName, String lastName, String nameDepartment, int grade, float salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.nameDepartment = nameDepartment;
        this.grade = grade;
        this.salary = salary;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Employee(int id, String firstName, String lastName, String nameDepartment, int grade) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.nameDepartment = nameDepartment;
        this.grade = grade;
    }

    public Employee() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNameDepartment() {
        return nameDepartment;
    }

    public void setNameDepartment(String nameDepartment) {
        this.nameDepartment = nameDepartment;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employee employee)) return false;
        return id == employee.id && Objects.equals(firstName, employee.firstName) && Objects.equals(lastName, employee.lastName) && Objects.equals(nameDepartment, employee.nameDepartment);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", nameDepartment='" + nameDepartment + '\'' +
                ", grade=" + grade +
                '}';
    }

    @Override
    public int compareTo(Employee o) {
        return this.id - o.id;
    }
}
