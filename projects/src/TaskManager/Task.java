package TaskManager;

public class Task
{
    int id;
    String message;
    Boolean status;

    public Task(int id,
                String message,
                Boolean status)
    {
        this.id = id;
        this.message = message;
        this.status = status;
    }

    public int getId()
    {
        return this.id;
    }

    public String getMessage()
    {
        return this.message;
    }

    public Boolean getStatus()
    {
        return this.status;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public void setMessage(String message)
    {
        this.message = message;
    }

    public void setStatus(Boolean status)
    {
        this.status = status;
    }

    public Boolean markCompleted(int id)
    {
        return true;
    }

    @Override
    public String toString()
    {
        return "Task{ " + "id=" + id + ", message='" + message + '\'' + ", status=" + status + '}';
    }
}
