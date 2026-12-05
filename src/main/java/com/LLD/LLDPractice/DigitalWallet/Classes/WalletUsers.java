package com.LLD.LLDPractice.DigitalWallet.Classes;

public class WalletUsers {
    public String id;
    public String name;
    public WalletDetails walletDetails;

    public WalletUsers(String id, String name) {
        this.id = id;
        this.name = name;
        this.walletDetails = new WalletDetails(id);

    }
}
