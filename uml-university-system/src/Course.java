
import java.util.HashSet;
import java.util.Set;

public class Course {
    private static final Set<Integer> usedIds = new HashSet<>();
    private final int id;
    private final String name;
    private final float weeklyDuration;

    public Course(int id, String name, float weeklyDuration) {
        if (id <= 0) throw new IllegalArgumentException("ID курса должен быть положительным.");
        if (usedIds.contains(id)) throw new IllegalArgumentException("ID курса должен быть уникальным.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название курса обязательно.");
        if (weeklyDuration <= 0)
            throw new IllegalArgumentException("Недельная длительность должна быть положительной.");
        this.id = id;
        usedIds.add(id);
        this.name = name.trim();
        this.weeklyDuration = weeklyDuration;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getWeeklyDuration() {
        return weeklyDuration;
    }

    public String getCourseInfo() {
        return String.format("%d — %s (%.1f ч/нед.)", id, name, weeklyDuration);
    }
}
