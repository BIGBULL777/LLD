package com.LLD.LLDPractice.BrokerageCalculator.Interface;

import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;

public interface BrokerageInterceptor {

    public Long calculateBrokerage(Double tradeAmount);
    public BrokerPlans getBrokeragePlan();
    public TradeTypes getTradeType(BrokerPlans brokeragePlan);

}
