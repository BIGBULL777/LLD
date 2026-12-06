package com.LLD.LLDPractice.DigitalWallet.Classes;

import com.LLD.LLDPractice.DigitalWallet.WalletOperation;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Transactions {
    public String walletId;
    public String userId;
    public Long amount;
    public WalletOperation transactionType;
    public String transactionStatus;
    public String idempotencyKey;
}
