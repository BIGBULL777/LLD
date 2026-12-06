package com.LLD.LLDPractice.BrokerageCalculator.Impl.RegularPlan;

import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.BrokerageInterceptor;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class RegularFO implements BrokerageInterceptor {
    @Override
    public BigDecimal calculateBrokerage(Double tradeAmount) {
        return BigDecimal.valueOf(tradeAmount).multiply(new BigDecimal("0.0005"));
    }

    @Override
    public BrokerPlans getBrokeragePlan() {
        return BrokerPlans.REGULAR;
    }

    @Override
    public TradeTypes getTradeType(BrokerPlans brokeragePlan) {
        return TradeTypes.FUTURE_OPTIONS;
    }
}
