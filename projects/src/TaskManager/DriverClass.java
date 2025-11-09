package TaskManager;

import java.util.Scanner;

public class DriverClass
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true)
        {
            System.out.println("\n=== Task Manager ===");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View All Tasks");
            System.out.println("4. Mark Task as Completed");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice)
            {
                case 1:
                    System.out.print("Enter task description: ");
                    String desc = scanner.nextLine();
                    manager.addTask(desc);
                    break;
                case 2:
                    System.out.print("Enter task id to remove: ");
                    int removeId = scanner.nextInt();
                    manager.removeTask(removeId);
                    break;
                case 3:
                    manager.viewAllTasks();
                    break;
                case 4:
                    System.out.print("Enter task id to mark completed: ");
                    int completeId = scanner.nextInt();
                    manager.markTaskCompleted(completeId);
                    break;
                case 5:
                    System.out.println("Exiting Task Manager. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
