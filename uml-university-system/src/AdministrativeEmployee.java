public class AdministrativeEmployee extends Employee {
    public AdministrativeEmployee(int socialSecurityNumber, String name, String email) {
        super(socialSecurityNumber, name, email);
    }

    public Faculty establishFaculty(String facultyName) {
        return new Faculty(facultyName);
    }

    public void appointDean(Faculty faculty, Employee dean) {
        faculty.setDean(dean);
    }
}
