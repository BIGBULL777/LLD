package com.LLD.LLDPractice.DigitalWallet.WalletService;

import com.LLD.LLDPractice.DigitalWallet.WalletOperation;

public interface WalletOperations {

    public WalletOperation getOperation();
    public Long performOperation(String walletId, String userId, Long amount);
}
