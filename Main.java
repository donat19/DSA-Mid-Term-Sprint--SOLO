import java.util.Scanner;

public class Main {
    private static final int MAX_USERS = 10;
    private final User[] users = new User[MAX_USERS];
    private int userCount = 0;

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    private void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine();
                switch (choice) {
                    case "1" -> {
                        System.out.print("Enter new user name: ");
                        String name = scanner.nextLine();
                        if (addUser(name)) {
                            System.out.println("User added.");
                        } else {
                            System.out.println("Could not add user. Name may exist or list is full.");
                        }
                    }
                    case "2" -> {
                        System.out.print("Enter user name: ");
                        String userForTask = scanner.nextLine();
                        User user = findUser(userForTask);
                        if (user == null) {
                            System.out.println("User not found.");
                        } else {
                            System.out.print("Enter task description: ");
                            String description = scanner.nextLine();
                            user.addTask(description);
                            System.out.println("Task added.");
                        }
                    }
                    case "3" -> {
                        System.out.print("Enter user name: ");
                        String userForCompletion = scanner.nextLine();
                        User userToComplete = findUser(userForCompletion);
                        if (userToComplete == null) {
                            System.out.println("User not found.");
                        } else {
                            System.out.print("Enter task index to mark completed: ");
                            try {
                                int index = Integer.parseInt(scanner.nextLine());
                                if (userToComplete.markTaskCompleted(index)) {
                                    System.out.println("Task marked completed.");
                                } else {
                                    System.out.println("Task not found.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid number.");
                            }
                        }
                    }
                    case "4" -> {
                        System.out.print("Enter user name: ");
                        String userToView = scanner.nextLine();
                        User targetUser = findUser(userToView);
                        if (targetUser == null) {
                            System.out.println("User not found.");
                        } else {
                            targetUser.printTasks();
                        }
                    }
                    case "5" -> printAllUsers();
                    case "0" -> running = false;
                    default -> System.out.println("Unknown option.");
                }
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("To-Do List Manager");
        System.out.println("1. Add user");
        System.out.println("2. Add task");
        System.out.println("3. Mark task completed");
        System.out.println("4. View user tasks");
        System.out.println("5. View all users");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private boolean addUser(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (findUser(name) != null || userCount >= MAX_USERS) {
            return false;
        }
        users[userCount] = new User(name);
        userCount++;
        return true;
    }

    private User findUser(String name) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getName().equals(name)) {
                return users[i];
            }
        }
        return null;
    }

    private void printAllUsers() {
        if (userCount == 0) {
            System.out.println("No users available.");
            return;
        }
        for (int i = 0; i < userCount; i++) {
            users[i].printTasks();
        }
    }
}
