package registration;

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
                case "6" -> running = false;
                default -> System.out.println("Invalid option. Please choose 1-6.");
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

    private String prompt(final String label) {
        System.out.print(label);
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }
}