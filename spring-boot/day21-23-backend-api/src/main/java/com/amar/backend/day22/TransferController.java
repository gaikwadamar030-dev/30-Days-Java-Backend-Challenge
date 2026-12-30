package com.amar.backend.day22;

import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
public class TransferController {
    private final TransferService service;

    public TransferController(TransferService service) {
        this.service = service;
    }

    public record TransferRequest(Long fromId, Long toId, BigDecimal amount, boolean simulateFailure) {}

    @GetMapping("/accounts")
    public List<Account> accounts() {
        return service.accounts();
    }

    @PostMapping("/transfers")
    public TransferService.TransferResult transfer(@RequestBody TransferRequest request) {
        return service.transfer(request.fromId(), request.toId(), request.amount(),
                request.simulateFailure());
    }
}
