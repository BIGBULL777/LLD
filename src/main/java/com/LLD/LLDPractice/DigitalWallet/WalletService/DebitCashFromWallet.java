package com.LLD.LLDPractice.DigitalWallet.WalletService;

import com.LLD.LLDPractice.DigitalWallet.WalletOperation;

public class DebitCashFromWallet implements  WalletOperations{
    public WalletOperation getOperation() {
        return WalletOperation.DEBIT;
    }

    public synchronized Long performOperation(String walletId, String userId, Long amount) {
        return 0L;
    }
}
