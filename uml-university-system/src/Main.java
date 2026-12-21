import java.time.LocalDate;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            University university = new University("Воронежский государственный университет");
            AdministrativeEmployee administrator = new AdministrativeEmployee(
                    1001, "Елена Смирнова", "smirnova@vsu.ru");
            Faculty faculty = administrator.establishFaculty("Факультет компьютерных наук");
            university.addFaculty(faculty);
            university.registerEmployee(administrator);

            Institute informationSystems = new Institute(
                    "Кафедра информационных систем", "Университетская пл., 1");
            Institute programming = new Institute(
                    "Кафедра программирования и ИТ", "Университетская пл., 1");
            faculty.addInstitute(informationSystems);
            faculty.addInstitute(programming);

            Lecturer lecturer = new Lecturer(3001, "Сергей Власов", "vlasov@vsu.ru",
                    "Проектирование информационных систем", informationSystems);
            university.registerEmployee(lecturer);
            administrator.appointDean(faculty, lecturer);

            System.out.println("=== УНИВЕРСИТЕТСКАЯ ИНФОРМАЦИОННАЯ СИСТЕМА ===");
            System.out.println("Университет: " + university.getName());
            System.out.println("Факультет: " + faculty.getName());
            System.out.println("Декан: " + faculty.getDean().getDetails());
            System.out.println("Кафедры:");
            for (Institute institute : faculty.getInstitutes()) System.out.println("  - " + institute.getSummary());

            System.out.print("\nВведите социальный код научного сотрудника: ");
            int code = readInt(scanner);
            System.out.print("Введите имя научного сотрудника: ");
            String researcherName = scanner.nextLine().trim();
            System.out.print("Введите e-mail научного сотрудника: ");
            String email = scanner.nextLine().trim();
            System.out.print("Введите область исследований: ");
            String field = scanner.nextLine().trim();

            ResearchAssociate researcher = new ResearchAssociate(
                    code, researcherName, email, field, programming);
            university.registerEmployee(researcher);
            System.out.println("Сотрудник добавлен: " + researcher.getDetails());
            System.out.println("Прикреплён к кафедре: " + programming.getName());

            System.out.print("\nВведите название проекта: ");
            String projectName = scanner.nextLine().trim();
            Project project = new Project(projectName,
                    LocalDate.of(2026, 1, 15), LocalDate.of(2026, 12, 20));
            System.out.print("Сколько часов сотрудник планирует участвовать в проекте? ");
            int hours = readInt(scanner);
            Participation participation = researcher.joinProject(project, hours);

            Course umlCourse = new Course(101, "Проектирование информационных систем (UML)", 4.0f);
            lecturer.assignCourse(umlCourse);

            System.out.println("\n--- РЕЗУЛЬТАТ ---");
            System.out.println("Проект: " + project.getName() + ", длительность: " + project.getDurationInDays() + " дн.");
            System.out.println("Участие: " + participation.getResearcher().getName()
                    + ", " + participation.getHours() + " ч.");
            System.out.println("Курс преподавателя: " + umlCourse.getCourseInfo());
            System.out.println("Общее число сотрудников университета: " + university.getNumberOfEmployees());
            System.out.println("Выполнение завершено.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Ошибка ввода: " + ex.getMessage());
        }
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                System.out.print("Введите целое число: ");
            }
        }
    }
}
