package BankApp.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Account
{
    private String accountId;
    private String accountHolderName;
    private BigDecimal balance;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private AccountType accountType;


    public Account(String accountId,
                   String accountHolderName,
                   AccountType accountType,
                   BigDecimal openingBalance)
    {
        this.accountId = accountId;
        this.accountType = accountType;
        this.accountHolderName = accountHolderName;
        this.balance = openingBalance;
    }

    public Account(String accountId,
                   String accountHolderName,
                   BigDecimal balance,
                   LocalDateTime createdAt,
                   LocalDateTime updatedAt,
                   AccountType accountType)
    {
        this.accountId = accountId;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.accountType = Objects.requireNonNull(accountType);
    }

    // --- Core Operations (Synchornized for Thread Safety) ---
    public synchronized void deposit(BigDecimal amount)
    {
        this.balance = this.balance.add(amount);
        this.updatedAt = LocalDateTime.now();
    }

    public synchronized void withdraw(BigDecimal amount)
    {
        this.balance = this.balance.subtract(amount);
        this.updatedAt = LocalDateTime.now();

    }
    // --- Getters/Setters ---

    public String getAccountId()
    {
        return accountId;
    }

    public void setAccountId(String accountId)
    {
        this.accountId = accountId;
    }

    public String getAccountHolderName()
    {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName)
    {
        this.accountHolderName = accountHolderName;
    }

    public BigDecimal getBalance()
    {
        return balance;
    }

    public void setBalance(BigDecimal balance)
    {
        this.balance = balance;
    }

    public LocalDateTime getCreatedAt()
    {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt)
    {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt()
    {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt)
    {
        this.updatedAt = updatedAt;
    }

    // --- toString for easy printing ---

    @Override
    public String toString()
    {
        return "Account{" + "ID='" + accountId + '\'' + ", Name='" + accountHolderName + '\'' + ", Type=" + accountType + ", Balance=" + balance + '}';
    }
}
