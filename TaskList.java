public class TaskList {
    private static class Node {
        Task task;
        Node next;

        Node(Task task) {
            this.task = task;
        }
    }

    private Node head;

    public void addTask(String description) {
        Task newTask = new Task(description);
        Node newNode = new Node(newTask);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public boolean markTaskCompleted(int index) {
        Node current = head;
        int position = 0;
        while (current != null) {
            if (position == index) {
                current.task.markCompleted();
                return true;
            }
            current = current.next;
            position++;
        }
        return false;
    }

    public void printTasks() {
        Node current = head;
        int position = 0;
        if (current == null) {
            System.out.println("  No tasks yet.");
            return;
        }
        while (current != null) {
            System.out.println("  " + position + ". " + current.task);
            current = current.next;
            position++;
        }
    }
}
