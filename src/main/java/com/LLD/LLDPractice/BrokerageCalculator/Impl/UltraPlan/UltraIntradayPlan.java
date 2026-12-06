package com.LLD.LLDPractice.BrokerageCalculator.Impl.UltraPlan;

import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.BrokerageInterceptor;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class UltraIntradayPlan implements BrokerageInterceptor {
    @Override
    public BigDecimal calculateBrokerage(Double tradeAmount) {
        return BigDecimal.valueOf(10);
    }

    @Override
    public BrokerPlans getBrokeragePlan() {
        return BrokerPlans.ULTRA;
    }

    @Override
    public TradeTypes getTradeType(BrokerPlans brokeragePlan) {
        return TradeTypes.EQUITY_INTRADAY;
    }
}
