package com.LLD.LLDPractice.DigitalWallet.Classes;

import lombok.Data;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Data
public class WalletDetails {
    private String walletId;
    private String userId;
//    (handling for Paise)
    private Long balance;
    private ConcurrentHashMap<String, Transactions> walletTransactions;



    public WalletDetails(String id) {
        this.walletId = UUID.randomUUID().toString();
        this.userId = id;
    }

    public synchronized void recordTransaction(String idempotencyKey, Transactions transaction) {
        walletTransactions.put(idempotencyKey, transaction);
    }
}
