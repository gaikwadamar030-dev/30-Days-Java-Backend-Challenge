package com.amar.backend.day22;

public class SimulatedTransferException extends RuntimeException {
    public SimulatedTransferException() {
        super("Simulated failure after debit; transaction rolled back");
    }
}
