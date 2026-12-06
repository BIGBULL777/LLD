package com.LLD.LLDPractice.BrokerageCalculator;

public enum TradeTypes {
    EQUITY_DELIVERY,
    EQUITY_INTRADAY,
    FUTURE_OPTIONS;

    public static boolean isValid(String tradeType) {

        if (tradeType == null) {
            return false;
        }

        for (TradeTypes type : TradeTypes.values()) {
            if (type.name().equals(tradeType)) {
                return true;
            }
        }

        return false;
    }
}
