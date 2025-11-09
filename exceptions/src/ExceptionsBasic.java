public class ExceptionsBasic
{
    public static void main(String[] args)
    {
        try
        {
            int num = 10;
            int result = num / 0;
        } catch (Exception e)
        {
            System.out.println("⚠ Cannot divide by zero, returning 0 instead.");
        }
    }
}
