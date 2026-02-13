import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class TaskManager {

    private List<String> arrayTasks;
    private List<String> linkedTasks;

    public TaskManager() {
        arrayTasks = new ArrayList<>();
        linkedTasks = new LinkedList<>();
    }

    public void addTask(String task) throws InvalidTaskException {

        if (task == null || task.trim().isEmpty()) {
            throw new InvalidTaskException("Error: Invalid task!");
        }

        arrayTasks.add(task);
        linkedTasks.add(task);

        System.out.println("Task added: " + task);
    }

    public void sortTasks() {
        Collections.sort(arrayTasks);
        System.out.println("Tasks sorted alphabetically:");
        for (String task : arrayTasks) {
            System.out.println(task);
        }
    }

    public void searchTask(String task) {

        if (arrayTasks.contains(task)) {
            int index = arrayTasks.indexOf(task);
            System.out.println("Task found at index: " + index);
        } else {
            System.out.println("Task not found.");
        }
    }

    public void removeTask(String task) {

        if (arrayTasks.contains(task)) {
            arrayTasks.remove(task);
            linkedTasks.remove(task);
            System.out.println("Task removed: " + task);
        } else {
            System.out.println("Task not found for removal.");
        }
    }

    public void findLongestTask() {

        if (arrayTasks.isEmpty()) {
            throw new IllegalArgumentException("Error: Task list is empty!");
        }

        String longest = arrayTasks.get(0);

        for (String task : arrayTasks) {
            if (task.length() > longest.length()) {
                longest = task;
            }
        }

        System.out.println("Longest task: " + longest);
    }

    public void getTaskByIndex(int index) {

        try {
            String task = arrayTasks.get(index);
            System.out.println("Task at index " + index + ": " + task);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid index!");
        }
    }

    public void displayTasks() {
        System.out.println("Current Tasks:");
        for (String task : arrayTasks) {
            System.out.println(task);
        }
    }
}
