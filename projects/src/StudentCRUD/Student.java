package StudentCRUD;

import java.io.Serializable;
import java.time.LocalDate;

public class Student implements Serializable
{
    private String name;
    private int age;
    private LocalDate DOB;

    public Student(String name,
                   int age,
                   LocalDate DOB)
    {
        this.name = name;
        this.age = age;
        this.DOB = DOB;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age = age;
    }

    public LocalDate getDOB()
    {
        return DOB;
    }

    public void setDOB(LocalDate DOB)
    {
        this.DOB = DOB;
    }

    @Override
    public String toString()
    {
        return "Student{" + "name='" + name + '\'' + ", age=" + age + ", DOB=" + DOB + '}';
    }
}
