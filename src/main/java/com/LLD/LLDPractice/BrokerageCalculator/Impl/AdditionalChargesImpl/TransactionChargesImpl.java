package com.LLD.LLDPractice.BrokerageCalculator.Impl.AdditionalChargesImpl;

import com.LLD.LLDPractice.BrokerageCalculator.AdditionalCharges;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.AdditionalChargesInterface;
import com.LLD.LLDPractice.BrokerageCalculator.Trade;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Order(3)
public class TransactionChargesImpl implements AdditionalChargesInterface {
    @Override
    public BigDecimal calculateAdditionalCharges(Trade trade, BigDecimal brokerage) {
        return BigDecimal.TEN;
    }

    @Override
    public AdditionalCharges getAdditionalChargesType() {
        return AdditionalCharges.TRANSACTION_CHARGES;
    }
}
