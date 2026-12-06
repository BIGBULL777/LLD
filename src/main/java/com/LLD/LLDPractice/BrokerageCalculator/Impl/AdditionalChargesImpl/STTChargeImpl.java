package com.LLD.LLDPractice.BrokerageCalculator.Impl.AdditionalChargesImpl;

import com.LLD.LLDPractice.BrokerageCalculator.AdditionalCharges;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.AdditionalChargesInterface;
import com.LLD.LLDPractice.BrokerageCalculator.Trade;
import com.LLD.LLDPractice.BrokerageCalculator.TradeOptions;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Order(1)
public class STTChargeImpl implements AdditionalChargesInterface {
    @Override
    public BigDecimal calculateAdditionalCharges(Trade trade, BigDecimal brokerage) {
        if (trade.getTradeOption() != TradeOptions.SELL) {
            return BigDecimal.ZERO;
        }

        BigDecimal amount = BigDecimal.valueOf(trade.getTradeAmount());
        switch (trade.getTradeType()) {
            case EQUITY_DELIVERY:
                return amount.multiply(new BigDecimal("0.001"));
            case EQUITY_INTRADAY:
                return amount.multiply(new BigDecimal("0.00025"));
            default:
                // No STT rate is specified for F&O in this exercise.
                return BigDecimal.ZERO;
        }
    }

    @Override
    public AdditionalCharges getAdditionalChargesType() {
        return AdditionalCharges.STT;
    }
}
