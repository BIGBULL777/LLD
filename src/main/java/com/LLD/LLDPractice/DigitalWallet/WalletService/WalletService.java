package com.LLD.LLDPractice.DigitalWallet.WalletService;

import com.LLD.LLDPractice.DigitalWallet.Classes.Transactions;
import com.LLD.LLDPractice.DigitalWallet.Classes.WalletDetails;
import com.LLD.LLDPractice.DigitalWallet.Classes.WalletUsers;
import com.LLD.LLDPractice.DigitalWallet.TransactionType;
import com.LLD.LLDPractice.DigitalWallet.WalletOperation;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class WalletService {

    private final Map<String, WalletUsers> users =
            new ConcurrentHashMap<>();

    private final Map<WalletOperation, WalletOperations>
            operations = new EnumMap<>(WalletOperation.class);

    public static WalletOperation resolveOperation(TransactionType type) {
        if (Objects.equals(type, TransactionType.DEPOSIT)) {
            return WalletOperation.CREDIT;
        } else if (Objects.equals(type, TransactionType.WITHDRAW)) {
            return WalletOperation.DEBIT;
        } else {
            return null;
        }

    }

    public WalletService() {

        operations.put(
                WalletOperation.CREDIT,
                new DepositCashIntoWallet()
        );

        operations.put(
                WalletOperation.DEBIT,
                new DebitCashFromWallet()
        );
    }

    public WalletUsers registerUser(
            String userId, String name) {

        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("Invalid userId");
        }

        return users.computeIfAbsent(
                userId,
                id -> new WalletUsers(id, name)
        );
    }

    public Transactions executeTransaction(
            String userId,
            TransactionType type,
            long amount,
            String idempotencyKey) {

        WalletUsers user = users.get(userId);

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        if (idempotencyKey == null ||
                idempotencyKey.isBlank()) {

            throw new IllegalArgumentException(
                    "Invalid idempotency key"
            );
        }

        WalletDetails wallet = user.walletDetails;

        synchronized (wallet) {

            // 1. Check for duplicate transaction
            ConcurrentHashMap<String, Transactions> allWalletTransactions =
                    wallet.getWalletTransactions();

            if (allWalletTransactions.containsKey(idempotencyKey)) {
                Transactions existingTransaction = allWalletTransactions.get(idempotencyKey);
                if (Objects.equals(existingTransaction.transactionStatus, "PENDING"))
                    return allWalletTransactions.get(idempotencyKey);
            }

            // 2. Identify the strategy
            WalletOperations operation = operations.get(resolveOperation(type));


            Transactions transaction = new Transactions(
                    wallet.getWalletId(),
                    userId,
                    amount,
                    operation.getOperation(),
                    "PENDING",
                    idempotencyKey
            );
            wallet.recordTransaction(
                    idempotencyKey, transaction
            );

            // 4. Execute credit or debit
            boolean isOperationSuccess = operation.performOperation(wallet, amount);

            if (!isOperationSuccess) {
                wallet.getWalletTransactions().get(idempotencyKey).transactionStatus = "FAILED";
                wallet.recordTransaction(
                        idempotencyKey, transaction
                );
            }
            // 5. Record successful transaction
            wallet.getWalletTransactions().get(idempotencyKey).transactionStatus = "SUCCESS";
            wallet.recordTransaction(
                    idempotencyKey, transaction
            );

            return transaction;
        }
    }

    public long getBalance(String userId) {

        WalletUsers user = users.get(userId);

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        return user.walletDetails.getBalance();
    }
}
