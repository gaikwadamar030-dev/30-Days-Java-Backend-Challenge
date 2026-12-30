package com.amar.backend.day22;

import com.amar.backend.day23.ResourceNotFoundException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransferService {
    private final AccountRepository repository;

    public TransferService(AccountRepository repository) {
        this.repository = repository;
    }

    public record TransferResult(String status, Long fromId, Long toId, BigDecimal amount,
                                 BigDecimal fromBalance, BigDecimal toBalance) {}

    public List<Account> accounts() {
        return repository.findAll(Sort.by("id"));
    }

    @Transactional
    public TransferResult transfer(Long fromId, Long toId, BigDecimal amount, boolean simulateFailure) {
        if (fromId == null || toId == null || fromId.equals(toId)) {
            throw new IllegalArgumentException("Two different account IDs are required");
        }
        if (amount == null || amount.signum() <= 0 || amount.scale() > 2
                || amount.compareTo(new BigDecimal("99999999999999999.99")) > 0) {
            throw new IllegalArgumentException("Amount must be positive with at most two decimal places");
        }

        // Lock by increasing ID to avoid competing transfers locking in opposite order.
        Account first = lock(Math.min(fromId, toId));
        Account second = lock(Math.max(fromId, toId));
        Account from = first.getId().equals(fromId) ? first : second;
        Account to = first.getId().equals(toId) ? first : second;
        if (from.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        from.debit(amount);
        repository.saveAndFlush(from);
        // Educational failure injection: an unchecked exception rolls back the debit.
        if (simulateFailure) {
            throw new SimulatedTransferException();
        }
        to.credit(amount);
        repository.save(to);
        return new TransferResult("SUCCESS", fromId, toId, amount,
                from.getBalance(), to.getBalance());
    }

    private Account lock(Long id) {
        return repository.lockById(id).orElseThrow(
                () -> new ResourceNotFoundException("Account with ID " + id + " not found"));
    }
}
