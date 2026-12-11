package registration;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/** Command-line interface. It only reads input, calls the system and prints results. */
public class Main {
    private final RegistrationSystem system = new RegistrationSystem();
    private final Scanner scanner;

    /**
     * Creates the CLI.
     *
     * @param scanner the input source
     */
    public Main(final Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(final String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new Main(input).run();
        }
    }

    /** Runs the menu loop until the user exits or input ends. */
    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            final String choice = prompt("Choose an option: ");
            if (choice == null) {
                break;
            }
            switch (choice.trim()) {
    case "1":
        addStudent();
        break;
    case "2":
        addCourse();
        break;
    case "3":
        showAvailableCourses();
        break;
    case "4":
        registerStudent();
        break;
    case "5":
        showStudentCourses();
        break;
    case "6":
        running = false;
        break;
    default:
        System.out.println("Invalid option. Please choose 1-6.");
        break;
}
            }
        
        System.out.println("Goodbye.");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Student Course Registration ===");
        System.out.println("1. Add a student");
        System.out.println("2. Add a course");
        System.out.println("3. Display available courses");
        System.out.println("4. Register a student in a course");
        System.out.println("5. Display a student's registered courses");
        System.out.println("6. Exit");
    }

    private void addStudent() {
        final String id = prompt("Student ID: ");
        final String name = prompt("Student name: ");
        printResult(system.addStudent(id, name));
    }

    private void addCourse() {
        final String code = prompt("Course code: ");
        final String title = prompt("Course title: ");
        final int capacity = parseCapacity(prompt("Capacity: "));
        printResult(system.addCourse(code, title, capacity));
    }

    private void showAvailableCourses() {
        final List<Course> available = system.getAvailableCourses();
        if (available.isEmpty()) {
            System.out.println("No available courses.");
            return;
        }
        for (Course course : available) {
            System.out.printf("%-8s %-30s enrolled: %d  seats left: %d%n",
                    course.getCourseCode(), course.getTitle(),
                    course.getEnrolledCount(), course.getAvailableSeats());
        }
    }

    private void registerStudent() {
        final String id = prompt("Student ID: ");
        final String code = prompt("Course code: ");
        printResult(system.registerStudent(id, code));
    }

    private void showStudentCourses() {
        final Optional<List<Course>> result = system.getStudentCourses(prompt("Student ID: "));
        if (result.isEmpty()) {
            System.out.println("Student not found.");
        } else if (result.get().isEmpty()) {
            System.out.println("This student is not registered in any course.");
        } else {
            for (Course course : result.get()) {
                System.out.println(course);
            }
        }
    }

    private void printResult(final ResultCode code) {
        System.out.println(code + ": " + code.getMessage());
    }

    private String prompt(final String label) {
        System.out.print(label);
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    private static int parseCapacity(final String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException | NullPointerException e) {
            return -1;
        }
    }
}
