package BankApp.exceptions;

public class InvalidTransactionAmountException extends RuntimeException
{
    public InvalidTransactionAmountException(String message)
    {
        super(message);
    }
}
