package com.amar.challenge.day04;
import java.math.BigDecimal;
import java.util.*;
public class BankAccount {
    private BigDecimal balance = new BigDecimal("10000.00");
    private final List<String> history = new ArrayList<>();
    public BigDecimal getBalance() { return balance; }
    public List<String> getHistory() { return List.copyOf(history); }
    private void validate(BigDecimal amount) throws InvalidAmountException {
        if (amount == null || amount.signum() <= 0 || amount.stripTrailingZeros().scale() > 2)
            throw new InvalidAmountException("Enter a positive amount with at most two decimal places!");
    }
    public void deposit(BigDecimal amount) throws InvalidAmountException {
        validate(amount); balance = balance.add(amount.setScale(2));
        history.add("Deposit: INR " + amount.setScale(2));
    }
    public void withdraw(BigDecimal amount) throws InvalidAmountException, InsufficientBalanceException {
        validate(amount);
        if (amount.compareTo(balance) > 0) throw new InsufficientBalanceException("Insufficient balance!");
        balance = balance.subtract(amount.setScale(2));
        history.add("Withdrawal: INR " + amount.setScale(2));
    }
}
