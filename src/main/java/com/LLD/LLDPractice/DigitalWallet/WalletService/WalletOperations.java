package com.LLD.LLDPractice.DigitalWallet.WalletService;

import com.LLD.LLDPractice.DigitalWallet.Classes.WalletDetails;
import com.LLD.LLDPractice.DigitalWallet.WalletOperation;

public interface WalletOperations {

    public WalletOperation getOperation();
    public boolean performOperation(WalletDetails walletDetails, Long amount);
}
