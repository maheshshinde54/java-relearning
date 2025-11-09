public class BankApplication
{
    int balance;

    public BankApplication(int balance)
    {
        this.balance = balance;
    }

    public void withdraw(int amount) throws InsufficientBalanceException
    {
        if (amount > balance)
            throw new InsufficientBalanceException("Withdrawal of Rs. " + amount + " failed. Available balance: Rs. " + this.balance);
    }

    public static void main(String[] args)
    {
        try
        {
            BankApplication bk = new BankApplication(100);
            bk.withdraw(101);
        } catch (InsufficientBalanceException e)
        {
            throw new RuntimeException(e);
        }
    }
}
