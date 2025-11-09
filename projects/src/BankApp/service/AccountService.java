package BankApp.service;

import BankApp.exceptions.AccountNotFoundException;
import BankApp.exceptions.InsufficientFundsException;
import BankApp.exceptions.InvalidTransactionAmountException;
import BankApp.model.Account;
import BankApp.model.AccountType;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/**
 * Handles all business logic, including CRUD and financial operations.
 * Uses an in-memory map as a simple data store (DAO layer simulation).
 */
public class AccountService
{
    private static final BigDecimal openingBalance = BigDecimal.valueOf(0);
    public static final Logger logger = Logger.getLogger(AccountService.class.getName());
    private final Map<String, Account> accountStore = new ConcurrentHashMap<>();

    private Account getExtingAccount(String accountId)
    {
        if (accountId == null)
        {
            throw new AccountNotFoundException("Invalid account number");
        }
        return accountStore.get(accountId);
    }

    public Account createAccount(String accountId,
                                 String holderName,
                                 AccountType accountType)
    {
        if (accountStore.containsKey(accountId))
        {
            logger.warning("Attempted to create account with existing ID: " + accountId);
            return null;
        }
        Account account = new Account(accountId, holderName, accountType, openingBalance);
        accountStore.put(accountId, account);
        logger.info("SUCCESS: Account created: " + account);
        return account;
    }

    public Account getAccount(String accountId) throws AccountNotFoundException
    {
        logger.info("INFO: Reading account with ID: " + accountId);
        return getExtingAccount(accountId);
    }

    public void deleteAccount(String accountId) throws AccountNotFoundException
    {
        accountStore.remove(accountId);
        logger.info("SUCCESS: Account deleted for ID: " + accountId);
    }

    // --- Deposit/Withdraw Operations ---
    public void deposit(String accountId,
                        BigDecimal amount) throws AccountNotFoundException, InvalidTransactionAmountException
    {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new InvalidTransactionAmountException("Deposit amount must be positive.");
        }
        Account account = accountStore.get(accountId);
        account.deposit(amount);
        accountStore.replace(accountId, account);
        logger.info(String.format("SUCCESS: DEPOSIT on ID %s. Amount: %s. New Balance: %s", accountId, amount, account.getBalance()));

    }

    public void withdraw(String accountId,
                         BigDecimal amount) throws AccountNotFoundException, InvalidTransactionAmountException
    {
        Account account = accountStore.get(accountId);
        if (account == null)
        {
            throw new AccountNotFoundException("Invalid account number");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new InvalidTransactionAmountException("Withdraw amount must be positive.");
        }
        if (account.getBalance()
                   .compareTo(amount) < 0)
        {
            throw new InsufficientFundsException("Unable to withdraw amount due to low balance " + account.getBalance());
        }
        account.withdraw(amount);
        accountStore.replace(accountId, account);
        logger.info(String.format("SUCCESS: WITHDRAWAL on ID %s. Amount: %s. New Balance: %s", accountId, amount, account.getBalance()));

    }
}
