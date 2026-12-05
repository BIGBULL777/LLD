package com.LLD.LLDPractice.DigitalWallet.Classes;

import java.util.UUID;

public class WalletDetails {
    private String walletId;
    private String userId;
//    (handling for Paise)
    private Long balance;



    public WalletDetails(String id) {
        this.walletId = UUID.randomUUID().toString();
        this.userId = id;
    }
}
