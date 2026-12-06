package com.LLD.LLDPractice.BrokerageCalculator.Impl.ProPlan;

import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.BrokerageInterceptor;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;

public class ProEquityDelivery implements BrokerageInterceptor {
    @Override
    public Long calculateBrokerage(Double tradeAmount) {
        return 0L;
    }

    @Override
    public BrokerPlans getBrokeragePlan() {
        return null;
    }

    @Override
    public TradeTypes getTradeType(BrokerPlans brokeragePlan) {
        return null;
    }
}
