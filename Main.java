public class Main {
    public static void main(String[] args) {
        //Create a TaskManager instance
        TaskManager taskManager = new TaskManager();

        //Create a CLI instance and pass the TaskManager
        CLI cli = new CLI(taskManager);

        //Start the Task Mangager Application
        cli.start();
    }
}