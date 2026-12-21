import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Institute {
    private final String name;
    private final String address;
    private final List<ResearchAssociate> researchers = new ArrayList<>();

    public Institute(String name, String address) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название кафедры обязательно.");
        if (address == null || address.isBlank()) throw new IllegalArgumentException("Адрес кафедры обязателен.");
        this.name = name.trim();
        this.address = address.trim();
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<ResearchAssociate> getResearchers() {
        return Collections.unmodifiableList(researchers);
    }

    public void registerResearcher(ResearchAssociate researcher) {
        if (researcher != null && !researchers.contains(researcher)) researchers.add(researcher);
    }

    public String getSummary() {
        return name + " | адрес: " + address + " | научных сотрудников: " + researchers.size();
    }
}
