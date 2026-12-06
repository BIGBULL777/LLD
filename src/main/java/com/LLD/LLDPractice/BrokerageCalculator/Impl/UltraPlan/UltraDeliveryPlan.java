package com.LLD.LLDPractice.BrokerageCalculator.Impl.UltraPlan;

import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.BrokerageInterceptor;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;
import org.springframework.stereotype.Component;

@Component
public class UltraDeliveryPlan  implements BrokerageInterceptor {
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
