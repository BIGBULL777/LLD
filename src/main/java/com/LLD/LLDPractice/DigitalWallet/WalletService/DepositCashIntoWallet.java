package com.LLD.LLDPractice.DigitalWallet.WalletService;

import com.LLD.LLDPractice.DigitalWallet.Classes.WalletDetails;
import com.LLD.LLDPractice.DigitalWallet.WalletOperation;

public  class DepositCashIntoWallet implements WalletOperations{
    public WalletOperation getOperation() {
        return WalletOperation.CREDIT;
    }

    public boolean performOperation(WalletDetails walletDetails, Long amount) {
        Long currentBalance =  walletDetails.getBalance();
        walletDetails.setBalance(currentBalance + amount);
        return true;
    }
}
