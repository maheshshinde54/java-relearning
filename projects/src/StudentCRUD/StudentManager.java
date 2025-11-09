package StudentCRUD;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class StudentManager
{
    private static final Logger logger = Logger.getLogger(StudentManager.class.getName());
    private Map<String, Student> stdMap = new HashMap<>();


    public void addStudent(Student student)
    {
        stdMap.put(student.getName(), student);
        logger.info("new Student added " + student.getName());

    }

    public Student getStudent(String name)
    {
        Student returnStd = stdMap.get(name);
        logger.info("Return Student detail " + returnStd);
        return returnStd;
    }

    public void updateStudent(String name,
                              int age,
                              LocalDate date)
    {
        Student updateStd = new Student(name, age, date);
        stdMap.replace(name, updateStd);
        logger.warning("Student details updated as : " + updateStd);
    }

    public boolean deleteStudent(String name)
    {
        if (stdMap.get(name) == null)
        {
            logger.severe("Error student details not found for name : " + name);
            return false;
        }
        Student check = stdMap.remove(name);
        if (check.getName() == name)
        {
            logger.severe("Student details removed for name : " + name);
            return true;
        } else
            return false;
    }


    public Map<String, Student> getAllStd()
    {
        return stdMap;
    }

    @SuppressWarnings("unchecked")
    public void saveToFile(String fileName)
    {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName)))
        {
            {
                stdMap = (Map<String, Student>) ois.readObject();
                logger.info("Loaded student data from file: {}" + fileName);

            }
        } catch (IOException | ClassNotFoundException e)
        {
            logger.severe("Error loading from file");
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile(String filename)
    {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename)))
        {
            stdMap = (Map<String, Student>) ois.readObject();
            logger.info("Loaded student data from file: {}" + filename);
        } catch (IOException | ClassNotFoundException e)
        {
            logger.severe("Error loading from file" + e);
        }
    }

}
