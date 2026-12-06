package com.LLD.LLDPractice.BrokerageCalculator;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Trade {
    TradeTypes tradeType;
    BrokerPlans brokerPlan;
    Long tradeId;
    TradeOptions tradeOption;
    Double tradeAmount;

}
