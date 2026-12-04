import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ToDoList toDoList = new ToDoList();

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                Integer choice = readInteger(scanner, "Enter your choice: ");
                if (choice == null) {
                    System.out.println("\nGoodbye!");
                    return;
                }

                switch (choice) {
                    case 1:
                        String title = readText(scanner, "Enter title: ");
                        if (title == null) return;
                        String description = readText(scanner, "Enter description: ");
                        if (description == null) return;
                        toDoList.addTask(title, description);
                        System.out.println("Task added.");
                        break;
                    case 2:
                        toDoList.showTasks();
                        if (toDoList.isEmpty()) break;
                        Integer removeIndex = readInteger(scanner, "Enter task number to remove: ");
                        if (removeIndex == null) return;
                        toDoList.removeTask(removeIndex - 1);
                        break;
                    case 3:
                        toDoList.showTasks();
                        if (toDoList.isEmpty()) break;
                        Integer doneIndex = readInteger(scanner, "Enter task number to mark as done: ");
                        if (doneIndex == null) return;
                        toDoList.markTaskDone(doneIndex - 1);
                        break;
                    case 4:
                        toDoList.showTasks();
                        break;
                    case 5:
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice. Enter a number from 1 to 5.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- TO DO LIST ---");
        System.out.println("1. Add Task");
        System.out.println("2. Remove Task");
        System.out.println("3. Mark Task as Done");
        System.out.println("4. View Tasks");
        System.out.println("5. Exit");
    }

    private static Integer readInteger(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) return null;

            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static String readText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) return null;

            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("This field cannot be empty.");
        }
    }
}
