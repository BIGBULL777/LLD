package com.LLD.LLDPractice.DigitalWallet;

public enum TransactionType {

    DEPOSIT(WalletOperation.CREDIT),
    RECEIPT(WalletOperation.CREDIT),
    WITHDRAW(WalletOperation.DEBIT),
    EXPENSE(WalletOperation.DEBIT);

    private final WalletOperation operation;

    TransactionType(WalletOperation operation) {
        this.operation = operation;
    }

    public WalletOperation getOperation() {
        return operation;
    }
}
