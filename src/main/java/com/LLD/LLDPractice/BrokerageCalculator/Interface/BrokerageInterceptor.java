package com.LLD.LLDPractice.BrokerageCalculator.Interface;

import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;

import java.math.BigDecimal;

public interface BrokerageInterceptor {

    BigDecimal calculateBrokerage(Double tradeAmount);
    BrokerPlans getBrokeragePlan();
    TradeTypes getTradeType(BrokerPlans brokeragePlan);

}
