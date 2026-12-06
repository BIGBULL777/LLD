package com.LLD.LLDPractice.BrokerageCalculator.Impl.ProPlan;

import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.BrokerageInterceptor;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ProEquityDelivery implements BrokerageInterceptor {
    @Override
    public BigDecimal calculateBrokerage(Double tradeAmount) {
        return BigDecimal.valueOf(20);
    }

    @Override
    public BrokerPlans getBrokeragePlan() {
        return BrokerPlans.PRO;
    }

    @Override
    public TradeTypes getTradeType(BrokerPlans brokeragePlan) {
        return TradeTypes.EQUITY_DELIVERY;
    }
}
