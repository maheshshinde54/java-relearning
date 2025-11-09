package TaskManager;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class TaskManager
{
    private static final Logger log = Logger.getLogger(TaskManager.class.getName());
    List<Object> taskList = new ArrayList<>();
    int count = 0;

    public void addTask(String description)
    {
        Task task = new Task(count++, "This first task", false);
        taskList.add(task);
        log.info("New task added" + task);
    }

    public void removeTask(int id)
    {
        taskList.remove(id);
    }

    public void viewAllTasks()
    {
        taskList.stream()
                .forEach(System.out::println);
    }

    public void markTaskCompleted(int id)
    {
        Task t = (Task) taskList.get(id);
        t.setStatus(true);
    }
}
