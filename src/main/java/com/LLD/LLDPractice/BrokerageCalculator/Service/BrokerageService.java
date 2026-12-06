package com.LLD.LLDPractice.BrokerageCalculator.Service;

import com.LLD.LLDPractice.BrokerageCalculator.AdditionalCharges;
import com.LLD.LLDPractice.BrokerageCalculator.BrokerPlans;
import com.LLD.LLDPractice.BrokerageCalculator.BrokerageBreakdown;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.BrokerageInterceptor;
import com.LLD.LLDPractice.BrokerageCalculator.Trade;
import com.LLD.LLDPractice.BrokerageCalculator.TradeTypes;
import com.LLD.LLDPractice.BrokerageCalculator.Util.ValidationUtil;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BrokerageService {

    private final ConcurrentHashMap<String, Trade> trades = new ConcurrentHashMap<>();
    private final Map<BrokerPlans, Map<TradeTypes, BrokerageInterceptor>> strategies =
            new EnumMap<>(BrokerPlans.class);
    private final AdditionalChargesChainInitializer additionalChargesChain;
    private final ValidationUtil validationUtil = new ValidationUtil();

    public BrokerageService(List<BrokerageInterceptor> interceptors,
                            AdditionalChargesChainInitializer additionalChargesChain) {
        this.additionalChargesChain = additionalChargesChain;

        for (BrokerageInterceptor interceptor : interceptors) {
            BrokerPlans plan = interceptor.getBrokeragePlan();
            TradeTypes type = interceptor.getTradeType(plan);
            Map<TradeTypes, BrokerageInterceptor> byType =
                    strategies.computeIfAbsent(plan, key -> new EnumMap<>(TradeTypes.class));
            if (byType.putIfAbsent(type, interceptor) != null) {
                throw new IllegalStateException("Duplicate brokerage strategy: " + plan + "/" + type);
            }
        }
    }

    public BrokerageBreakdown calculateCharges(Trade trade) {
        if (!validationUtil.validateTradeBody(trade)) {
            throw new IllegalArgumentException("Invalid trade");
        }

        Map<TradeTypes, BrokerageInterceptor> byType = strategies.get(trade.getBrokerPlan());
        BrokerageInterceptor interceptor = byType == null ? null : byType.get(trade.getTradeType());
        if (interceptor == null) {
            throw new IllegalArgumentException("Unsupported broker plan/trade type");
        }

        BigDecimal brokerage = interceptor.calculateBrokerage(trade.getTradeAmount())
                .setScale(2, RoundingMode.HALF_UP);
        Map<AdditionalCharges, BigDecimal> charges =
                additionalChargesChain.applyCharges(trade, brokerage);

        BigDecimal stt = charges.get(AdditionalCharges.STT);
        BigDecimal transactionCharges = charges.get(AdditionalCharges.TRANSACTION_CHARGES);
        BigDecimal gst = charges.get(AdditionalCharges.GST);
        BigDecimal total = brokerage.add(stt).add(transactionCharges).add(gst);

        trades.put(String.valueOf(trade.getTradeId()), trade);
        return new BrokerageBreakdown(trade.getTradeId(), brokerage, stt,
                transactionCharges, gst, total);
    }

    public List<BrokerageBreakdown> calculateCharges(List<Trade> tradeList) {
        if (tradeList == null) {
            throw new IllegalArgumentException("Trade list is required");
        }
        List<BrokerageBreakdown> results = new ArrayList<>();
        for (Trade trade : tradeList) {
            results.add(calculateCharges(trade));
        }
        return results;
    }

    public void printCharges(List<Trade> tradeList) {
        List<BrokerageBreakdown> results = calculateCharges(tradeList);
        System.out.println("Trade Id | Base Brokerage | STT | Transaction Charges | GST | Total Charges");
        for (BrokerageBreakdown result : results) {
            System.out.printf("%d | %s | %s | %s | %s | %s%n",
                    result.getTradeId(), result.getBaseBrokerage().toPlainString(),
                    result.getStt().toPlainString(), result.getTransactionCharges().toPlainString(),
                    result.getGst().toPlainString(), result.getTotalCharges().toPlainString());
        }
    }
}
