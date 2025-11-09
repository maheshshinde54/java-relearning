package BankApp.main;

import BankApp.exceptions.AccountNotFoundException;
import BankApp.exceptions.BankingException;
import BankApp.exceptions.InsufficientFundsException;
import BankApp.exceptions.InvalidTransactionAmountException;
import BankApp.model.Account;
import BankApp.model.AccountType;
import BankApp.service.AccountService;

import java.math.BigDecimal;
import java.util.logging.Logger;

public class BankApp
{
    public static final Logger logger = Logger.getLogger(BankApp.class.getName());

    public static void main(String[] args)
    {
        AccountService accountService = new AccountService();

        // 1. CREATE ACCOUNT
        System.out.println("--- 1. Creating Accounts ---");
        Account alice = accountService.createAccount("A001", "Alice Smith", AccountType.SAVINGS);
        Account bob = accountService.createAccount("B002", "Bob Johnson", AccountType.CURRENT);

        System.out.println("Alice's initial state: " + alice);

        // 2. DEPOSIT SUCCESS
        System.out.println("\n--- 2. Deposit Success ---");
        try
        {
            accountService.deposit("A001", new BigDecimal("1000.50"));
            accountService.deposit("B002", new BigDecimal("500.00"));
        } catch (BankingException e)
        {
            System.err.println("Deposit Error: " + e.getMessage());
        }

        // 3. WITHDRAWAL SUCCESS
        System.out.println("\n--- 3. Withdrawal Success ---");
        try
        {
            accountService.withdraw("A001", new BigDecimal("250.00"));
            // Read account to verify
            Account updatedAlice = accountService.getAccount("A001");
            System.out.println("Alice's updated state: " + updatedAlice);
        } catch (BankingException e)
        {
            System.err.println("Withdrawal Error: " + e.getMessage());
        }

        // 4. DEMO: AccountNotFoundException
        System.out.println("\n--- 4. DEMO: AccountNotFoundException ---");
        try
        {
            accountService.withdraw("Z999", new BigDecimal("100.00"));
        } catch (AccountNotFoundException e)
        {
            System.err.println("CAUGHT ERROR (NOT FOUND): " + e.getMessage());
        } catch (BankingException e)
        {
            System.err.println("Another Banking Error: " + e.getMessage());
        }

        // 5. DEMO: InsufficientFundsException
        System.out.println("\n--- 5. DEMO: InsufficientFundsException ---");
        try
        {
            // Alice's balance is 750.50. Trying to withdraw 1000.
            accountService.withdraw("A001", new BigDecimal("1000.00"));
        } catch (InsufficientFundsException e)
        {
            System.err.println("CAUGHT ERROR (INSUFFICIENT FUNDS): " + e.getMessage());
        } catch (BankingException e)
        {
            System.err.println("Another Banking Error: " + e.getMessage());
        }

        // 6. DEMO: InvalidTransactionAmountException
        System.out.println("\n--- 6. DEMO: InvalidTransactionAmountException ---");
        try
        {
            accountService.deposit("B002", new BigDecimal("-50.00"));
        } catch (InvalidTransactionAmountException e)
        {
            System.err.println("CAUGHT ERROR (INVALID AMOUNT): " + e.getMessage());
        } catch (BankingException e)
        {
            System.err.println("Another Banking Error: " + e.getMessage());
        }

    }
}
