import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Project {
    private final String name;
    private final LocalDate startingDate;
    private final LocalDate endDate;
    private final List<Participation> participations = new ArrayList<>();

    public Project(String name, LocalDate startingDate, LocalDate endDate) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название проекта обязательно.");
        if (startingDate == null || endDate == null || endDate.isBefore(startingDate))
            throw new IllegalArgumentException("Проверьте даты проекта.");
        this.name = name.trim();
        this.startingDate = startingDate;
        this.endDate = endDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getStartingDate() {
        return startingDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public List<Participation> getParticipations() {
        return Collections.unmodifiableList(participations);
    }

    void addParticipation(Participation participation) {
        if (!participations.contains(participation)) participations.add(participation);
    }

    public long getDurationInDays() {
        return ChronoUnit.DAYS.between(startingDate, endDate);
    }
}
