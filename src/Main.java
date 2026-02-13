public class Main {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        try {

            manager.addTask("Do homework");
            manager.addTask("Clean room");
            manager.addTask("Buy groceries");

            manager.addTask("");

        } catch (InvalidTaskException e) {
            System.out.println(e.getMessage());
        }

        manager.displayTasks();

        manager.sortTasks();

        manager.searchTask("Clean room");
        manager.searchTask("Play football");

        manager.getTaskByIndex(1);
        manager.getTaskByIndex(10);

        manager.findLongestTask();

        manager.removeTask("Buy groceries");
        manager.removeTask("Travel");

        manager.displayTasks();

        try {
            TaskManager emptyManager = new TaskManager();
            emptyManager.findLongestTask();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Program finished.");
        }
    }
}
