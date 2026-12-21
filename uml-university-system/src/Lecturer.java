import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Lecturer extends ResearchAssociate {
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(int socialSecurityNumber, String name, String email,
                    String fieldOfStudy, Institute primaryInstitute) {
        super(socialSecurityNumber, name, email, fieldOfStudy, primaryInstitute);
    }

    public void assignCourse(Course course) {
        if (course == null) throw new IllegalArgumentException("Курс не задан.");
        if (!courses.contains(course)) courses.add(course);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }
}
