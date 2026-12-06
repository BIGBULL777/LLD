package com.LLD.LLDPractice.BrokerageCalculator.Service;

import com.LLD.LLDPractice.BrokerageCalculator.AdditionalCharges;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.AdditionalChargesInterface;
import com.LLD.LLDPractice.BrokerageCalculator.Trade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class AdditionalChargesChainInitializer {

    private List<AdditionalChargesInterface> chain;

    @Autowired
    public void init(List<AdditionalChargesInterface> handlers) {
        this.chain = List.copyOf(handlers);
    }

    public Map<AdditionalCharges, BigDecimal> applyCharges(
            Trade trade, BigDecimal brokerage) {

        Map<AdditionalCharges, BigDecimal> charges =
                new EnumMap<>(AdditionalCharges.class);

        for (AdditionalChargesInterface handler : chain) {
            BigDecimal amount = handler.calculateAdditionalCharges(trade, brokerage);
            charges.put(handler.getAdditionalChargesType(),
                    amount.setScale(2, RoundingMode.HALF_UP));
        }

        return charges;
    }
}
