package com.LLD.LLDPractice.BrokerageCalculator.Interface;

import com.LLD.LLDPractice.BrokerageCalculator.AdditionalCharges;
import com.LLD.LLDPractice.BrokerageCalculator.Trade;

import java.math.BigDecimal;

public interface AdditionalChargesInterface {

    BigDecimal calculateAdditionalCharges(Trade trade, BigDecimal brokerage);
    AdditionalCharges getAdditionalChargesType();
}
