
public class Participation {
    private final ResearchAssociate researcher;
    private final Project project;
    private int hours;

    public Participation(ResearchAssociate researcher, Project project, int hours) {
        if (researcher == null || project == null)
            throw new IllegalArgumentException("Сотрудник и проект обязательны.");
        if (hours <= 0) throw new IllegalArgumentException("Количество часов должно быть положительным.");
        this.researcher = researcher;
        this.project = project;
        this.hours = hours;
    }

    public ResearchAssociate getResearcher() {
        return researcher;
    }

    public Project getProject() {
        return project;
    }

    public int getHours() {
        return hours;
    }

    public void addHours(int additionalHours) {
        if (additionalHours <= 0) throw new IllegalArgumentException("Добавляемые часы должны быть положительными.");
        hours += additionalHours;
    }
}
