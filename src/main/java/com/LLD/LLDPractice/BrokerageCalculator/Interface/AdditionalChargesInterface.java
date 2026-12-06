package com.LLD.LLDPractice.BrokerageCalculator.Interface;

import com.LLD.LLDPractice.BrokerageCalculator.AdditionalCharges;

public interface AdditionalChargesInterface {

    public Double calculateAdditionalCharges(Double amount);
    public AdditionalCharges getAdditionalChargesType();
}
