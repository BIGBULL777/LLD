package com.LLD.LLDPractice.DigitalWallet.WalletService;

import com.LLD.LLDPractice.DigitalWallet.WalletOperation;

public  class DepositCashIntoWallet implements WalletOperations{
    public WalletOperation getOperation() {
        return WalletOperation.CREDIT;
    }

    public synchronized Long performOperation(String walletId, String userId, Long amount) {
        return 0L;
    }
}
