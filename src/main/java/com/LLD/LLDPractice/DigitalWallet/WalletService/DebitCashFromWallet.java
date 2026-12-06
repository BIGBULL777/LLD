package com.LLD.LLDPractice.DigitalWallet.WalletService;

import com.LLD.LLDPractice.DigitalWallet.Classes.WalletDetails;
import com.LLD.LLDPractice.DigitalWallet.WalletOperation;

public class DebitCashFromWallet implements  WalletOperations{
    public WalletOperation getOperation() {
        return WalletOperation.DEBIT;
    }

    public boolean performOperation(WalletDetails walletDetails, Long amount) {
        if (walletDetails.getBalance() - amount <= 0) {
            return false;
        }
        Long currentBalance =  walletDetails.getBalance();
        walletDetails.setBalance(currentBalance - amount);
        return true;
    }
}
