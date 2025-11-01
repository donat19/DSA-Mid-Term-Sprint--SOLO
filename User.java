public class User {
    private final String name;
    private final TaskList tasks;

    public User(String name) {
        this.name = name;
        this.tasks = new TaskList();
    }

    public String getName() {
        return name;
    }

    public void addTask(String description) {
        tasks.addTask(description);
    }

    public boolean markTaskCompleted(int index) {
        return tasks.markTaskCompleted(index);
    }

    public void printTasks() {
        System.out.println(name + "'s tasks:");
        tasks.printTasks();
    }
}
