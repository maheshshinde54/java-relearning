package StudentCRUD;

import java.time.LocalDate;
import java.util.logging.Logger;

public class RunnerClass
{
    private static final Logger Runnerloger = Logger.getLogger(RunnerClass.class.getName());

    public static void main(String[] args)
    {
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student("Alice", 20, LocalDate.now()));
        manager.addStudent(new Student("Bob", 22, LocalDate.now()));

        manager.getStudent("Bob");
        manager.updateStudent("Bob", 25, LocalDate.now());
        manager.deleteStudent("Aliaae"); // Not exists

        manager.saveToFile("students.dat");

        // Load again
        StudentManager manager2 = new StudentManager();
        manager2.loadFromFile("students.dat");
        manager2.getStudent("Alice");
    }

}
