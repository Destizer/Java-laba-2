import java.io.Console;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

public class Lab2Task2 {
    public static void main(String[] args) {
        University university = new University();
        university.addStudent(new Lab2Student("Анна Иванова", 19, "ИВТ-21"));
        university.addStudent(new Lab2Student("Максим Петров", 20, "ИВТ-22"));
        university.printStudents();

        // В терминале используем его кодировку, а при перенаправлении ввода ожидаем UTF-8.
        Console console = System.console();
        try (Scanner scanner = console == null
                ? new Scanner(System.in, StandardCharsets.UTF_8)
                : new Scanner(console.reader())) {
            runMenu(scanner, university);
        }
    }

    private static void runMenu(Scanner scanner, University university) {
        while (true) {
            System.out.println();
            System.out.println("1 - добавить студента, 2 - вывести список, 0 - выход");
            System.out.print("Выберите пункт: ");
            if (!scanner.hasNextLine()) {
                return;
            }

            switch (scanner.nextLine().strip()) {
                case "1" -> {
                    Lab2Student student = readStudent(scanner);
                    if (student == null) {
                        return;
                    }
                    university.addStudent(student);
                    System.out.println("Студент добавлен.");
                }
                case "2" -> university.printStudents();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Введите 1, 2 или 0.");
            }
        }
    }

    private static Lab2Student readStudent(Scanner scanner) {
        String name = readNonBlankLine(scanner, "ФИО: ");
        if (name == null) {
            return null;
        }

        Integer age = readAge(scanner);
        if (age == null) {
            return null;
        }

        String group = readNonBlankLine(scanner, "Группа: ");
        if (group == null) {
            return null;
        }

        return new Lab2Student(name, age, group);
    }

    // Читаем поля целыми строками, чтобы поддерживать ФИО с пробелами.
    // При завершении ввода возвращаем null, чтобы выйти из меню.
    private static String readNonBlankLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return null;
            }
            String value = scanner.nextLine().strip();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Поле не должно быть пустым.");
        }
    }

    private static Integer readAge(Scanner scanner) {
        while (true) {
            System.out.print("Возраст: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            try {
                int age = Integer.parseInt(scanner.nextLine().strip());
                if (age > 0) {
                    return age;
                }
            } catch (NumberFormatException ignored) {
                // После ошибочного ввода цикл повторно запрашивает возраст.
            }
            System.out.println("Введите возраст целым положительным числом.");
        }
    }
}

class Lab2Student {
    private final String name;
    private final int age;
    private final String group;

    public Lab2Student(String name, int age, String group) {
        this.name = name;
        this.age = age;
        this.group = group;
    }

    @Override
    public String toString() {
        return "%s, возраст: %d, группа: %s".formatted(name, age, group);
    }
}

class University {
    private Lab2Student[] students = new Lab2Student[2];
    private int count;

    public void addStudent(Lab2Student student) {
        // При заполнении массива удваиваем его размер, сохраняя добавленных студентов.
        if (count == students.length) {
            students = Arrays.copyOf(students, students.length * 2);
        }
        students[count] = student;
        count++;
    }

    public void printStudents() {
        if (count == 0) {
            System.out.println("Список студентов пуст.");
            return;
        }

        System.out.println("Список студентов:");
        for (int i = 0; i < count; i++) {
            System.out.printf("%d. %s%n", i + 1, students[i]);
        }
    }
}
