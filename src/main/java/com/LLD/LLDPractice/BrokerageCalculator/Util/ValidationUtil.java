package com.LLD.LLDPractice.BrokerageCalculator.Util;

import com.LLD.LLDPractice.BrokerageCalculator.Trade;

import static com.LLD.LLDPractice.BrokerageCalculator.TradeTypes.isValid;

public class ValidationUtil {

    public boolean validateTradeBody(Trade trade) {
        return trade != null
                && trade.getTradeId() != null
                && trade.getTradeAmount() != null
                && Double.isFinite(trade.getTradeAmount())
                && trade.getTradeAmount() >= 0
                && trade.getTradeType() != null
                && isValid(trade.getTradeType().name())
                && trade.getTradeOption() != null
                && trade.getBrokerPlan() != null;
    }
}
