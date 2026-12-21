import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ResearchAssociate extends Employee {
    private final String fieldOfStudy;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int socialSecurityNumber, String name, String email,
                             String fieldOfStudy, Institute primaryInstitute) {
        super(socialSecurityNumber, name, email);
        if (fieldOfStudy == null || fieldOfStudy.isBlank()) throw new IllegalArgumentException("Область исследований обязательна.");
        this.fieldOfStudy = fieldOfStudy.trim();
        attachToInstitute(primaryInstitute);
    }

    public String getFieldOfStudy() { return fieldOfStudy; }
    public List<Institute> getInstitutes() { return Collections.unmodifiableList(institutes); }
    public List<Participation> getParticipations() { return Collections.unmodifiableList(participations); }

    public void attachToInstitute(Institute institute) {
        if (institute == null) throw new IllegalArgumentException("Кафедра не задана.");
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.registerResearcher(this);
        }
    }

    public Participation joinProject(Project project, int hours) {
        if (project == null) throw new IllegalArgumentException("Проект не задан.");
        if (hours <= 0) throw new IllegalArgumentException("Количество часов должно быть положительным.");
        Participation participation = new Participation(this, project, hours);
        participations.add(participation);
        project.addParticipation(participation);
        return participation;
    }
}
