package com.LLD.LLDPractice.BrokerageCalculator.Impl.RegularPlan;

import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.BrokerageInterceptor;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;
import org.springframework.stereotype.Component;

@Component
public class RegularEquityDeliveryPlan implements BrokerageInterceptor {
    @Override
    public Long calculateBrokerage(Double tradeAmount) {
        return 0L;
    }

    @Override
    public BrokerPlans getBrokeragePlan() {
        return BrokerPlans.REGULAR;
    }

    @Override
    public TradeTypes getTradeType(BrokerPlans brokeragePlan) {
        return TradeTypes.EQUITY_DELIVERY;
    }
}
