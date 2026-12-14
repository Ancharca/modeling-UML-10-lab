import java.util.Date;

public class Main {

    public static void main(String[] args) {
        System.out.println(" Университетская информационная система\n");

        // Факультет и кафедры
        Faculty fkn = new Faculty("ФКН");
        Institute toizi = new Institute("ТОиЗИ", "297");
        Institute is = new Institute("ИС", "387");
        Institute tst = new Institute("ЦТ", "311п");
        Institute itu = new Institute("ИТУ", "312п");
        Institute piit = new Institute("ПиИТ", "380");
        Institute cis = new Institute("ЦИС", "291");

        fkn.setInstitutes(new Institute[]{toizi, is, tst, itu, piit, cis});

        // Декан
        Dean dean = new Dean(1001, "Крыловецкий А. А.", "akryl@cs.vsu.ru");
        fkn.setDean(dean);

        // Научные сотрудники
        ResearchAssociate emp1 = new ResearchAssociate(1234, "Борисов Дмитрий Николаевич",
                "разработка БПЛА");
        ResearchAssociate emp2 = new ResearchAssociate(1235, "Максимов Алексей Владимирович",
                "технологии интернет вещей");
        ResearchAssociate emp3 = new ResearchAssociate(1236, "Толстобров Александр Павлович",
                "разработка расширений Moodle");

        is.setEmployees(new ResearchAssociate[]{emp1, emp2, emp3});

        // Преподаватель и курс
        Lecturer lecturer = new Lecturer(2001, "Малыхин А. Ю.", "malylkin@cs.vsu.ru", "информационные системы и технологии");
        Course course = new Course(101, "Методы и средства проектирования информационных систем и технологий", 2.0f);

        // Проект и участие
        Project project = new Project("Разработка ИС", new Date(), new Date());
        Participation participation = new Participation(20);

        // Студент
        Student student = new Student("Дубовицкая Е. И.");

        Institute[] fkn_institutes = fkn.getInstitutes();
        System.out.println("Кафедры на факультете " + fkn.getName() + ":\n");
        for (int i = 0; i < fkn_institutes.length; i++) {
            System.out.println(fkn_institutes[i].getName());
        }

        System.out.println("\n");
        ResearchAssociate[] isEmployees = is.getEmployees();
        System.out.println("Сотрудники кафедры " + is.getName() + ":\n");
        for (int i = 0; i < isEmployees.length; i++) {
            System.out.println(isEmployees[i].getName());
        }

        System.out.println("\n Дополнительная информация");
        System.out.println("Декан факультета: " + fkn.getDean().getName());
        System.out.println("Преподаватель: " + lecturer.getName() + " (" + lecturer.getFieldOfStudy() + ")");
        System.out.println("Курс: " + course.getName() + " (ID=" + course.getId() + ", " + course.getHours() + " ч/нед)");
        System.out.println("Проект: " + project.getName());
        System.out.println("Участие в проекте: " + participation.getHours() + " часов");
        System.out.println("Студент: " + student.getName());
        System.out.println("Всего сотрудников (counter): " + Employee.getCounter());

        System.out.println("\nProcess finished with exit code 0");
    }
}
