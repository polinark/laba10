import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class University {
    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();

    public University(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название университета обязательно.");
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public List<Faculty> getFaculties() {
        return Collections.unmodifiableList(faculties);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public void registerEmployee(Employee employee) {
        if (employee == null) throw new IllegalArgumentException("Сотрудник не задан.");
        if (!employees.contains(employee)) employees.add(employee);
    }

    public void addFaculty(Faculty faculty) {
        if (faculty == null) throw new IllegalArgumentException("Факультет не задан.");
        if (!faculties.contains(faculty)) faculties.add(faculty);
    }

    public int getNumberOfEmployees() {
        return employees.size();
    }
}
