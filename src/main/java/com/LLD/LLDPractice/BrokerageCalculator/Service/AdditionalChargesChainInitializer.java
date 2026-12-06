package com.LLD.LLDPractice.BrokerageCalculator.Service;

import com.LLD.LLDPractice.BrokerageCalculator.AdditionalCharges;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.AdditionalChargesInterface;
import com.LLD.LLDPractice.BrokerageCalculator.Trade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class AdditionalChargesChainInitializer {

    @Autowired
    List<AdditionalChargesInterface> chain;

    public void init(List<AdditionalChargesInterface> handlers) {
        this.chain = List.copyOf(handlers);
    }

    public Map<AdditionalCharges, Double> applyCharges(
            Trade trade) {

        Map<AdditionalCharges, Double> charges =
                new EnumMap<>(AdditionalCharges.class);

        for (AdditionalChargesInterface handler : chain) {

            Double amount = handler.calculateAdditionalCharges(trade.getTradeAmount());

            charges.put(handler.getAdditionalChargesType(), amount);
        }

        return charges;
    }

}
