import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Faculty {
    private final String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название факультета обязательно.");
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public Employee getDean() {
        return dean;
    }

    public List<Institute> getInstitutes() {
        return Collections.unmodifiableList(institutes);
    }

    public void setDean(Employee dean) {
        if (dean == null) throw new IllegalArgumentException("Декан должен быть сотрудником.");
        this.dean = dean;
    }

    public void addInstitute(Institute institute) {
        if (institute == null) throw new IllegalArgumentException("Кафедра не задана.");
        if (!institutes.contains(institute)) institutes.add(institute);
    }
}
