
public abstract class Employee {
    private final int socialSecurityNumber;
    private final String name;
    private final String email;

    protected Employee(int socialSecurityNumber, String name, String email) {
        if (socialSecurityNumber <= 0) throw new IllegalArgumentException("Социальный код должен быть положительным.");
        this.socialSecurityNumber = socialSecurityNumber;
        this.name = requireText(name, "Имя");
        this.email = requireText(email, "Электронная почта");
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " не может быть пустым.");
        return value.trim();
    }

    public int getSocialSecurityNumber() {
        return socialSecurityNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDetails() {
        return String.format("Соц. код: %d | %s | %s", socialSecurityNumber, name, email);
    }
}
