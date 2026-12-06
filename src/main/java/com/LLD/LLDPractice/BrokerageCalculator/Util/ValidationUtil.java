package com.LLD.LLDPractice.BrokerageCalculator.Util;

import com.LLD.LLDPractice.BrokerageCalculator.Trade;

import static com.LLD.LLDPractice.BrokerageCalculator.TradeTypes.isValid;

public class ValidationUtil {

    public boolean validateTradeBody(Trade trade){
        if (trade.getTradeAmount() < 0){
            return false;
        }
        return trade.getTradeType() == null || !isValid(trade.getTradeType().name());
    }
}
