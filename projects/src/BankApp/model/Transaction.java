package BankApp.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction
{
    private String transactionId;
    private String accountId;

    private enum type
    {DEPOSIT, WITHDRAWAL}

    private enum status
    {SUCCESS, FAILED}

    private BigDecimal amount;
    private LocalDateTime timestamp;
}
