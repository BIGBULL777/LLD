package com.LLD.LLDPractice.BrokerageCalculator;

import com.LLD.LLDPractice.BrokerageCalculator.Service.BrokerageService;
import com.LLD.LLDPractice.BrokerageCalculator.Util.ValidationUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BrokerageServiceTest {

    @Autowired
    private BrokerageService service;

    @ParameterizedTest
    @CsvSource({
            "REGULAR, EQUITY_DELIVERY, 500.00, 100.00, 90.00, 700.00, 600.00",
            "REGULAR, EQUITY_INTRADAY, 30.00, 25.00, 5.40, 70.40, 45.40",
            "REGULAR, FUTURE_OPTIONS, 50.00, 0.00, 9.00, 69.00, 69.00",
            "PRO, EQUITY_DELIVERY, 20.00, 100.00, 3.60, 133.60, 33.60",
            "PRO, EQUITY_INTRADAY, 10.00, 25.00, 1.80, 46.80, 21.80",
            "PRO, FUTURE_OPTIONS, 15.00, 0.00, 2.70, 27.70, 27.70",
            "ULTRA, EQUITY_DELIVERY, 10.00, 100.00, 1.80, 121.80, 21.80",
            "ULTRA, EQUITY_INTRADAY, 10.00, 25.00, 1.80, 46.80, 21.80",
            "ULTRA, FUTURE_OPTIONS, 10.00, 0.00, 1.80, 21.80, 21.80"
    })
    void calculatesAllPlansAndTradeTypesForBuyAndSell(
            BrokerPlans plan, TradeTypes type, String brokerage, String sellStt,
            String gst, String sellTotal, String buyTotal) {
        BrokerageBreakdown sell = service.calculateCharges(
                new Trade(type, plan, 1L, TradeOptions.SELL, 100000D));
        BrokerageBreakdown buy = service.calculateCharges(
                new Trade(type, plan, 2L, TradeOptions.BUY, 100000D));

        assertBreakdown(sell, 1L, brokerage, sellStt, gst, sellTotal);
        assertBreakdown(buy, 2L, brokerage, "0.00", gst, buyTotal);
    }

    @Test
    void calculatesSampleBatchInInputOrder() {
        List<Trade> trades = List.of(
                new Trade(TradeTypes.EQUITY_DELIVERY, BrokerPlans.REGULAR,
                        1L, TradeOptions.SELL, 100000D),
                new Trade(TradeTypes.FUTURE_OPTIONS, BrokerPlans.ULTRA,
                        2L, TradeOptions.BUY, 200000D));

        List<BrokerageBreakdown> results = service.calculateCharges(trades);

        assertEquals(2, results.size());
        assertBreakdown(results.get(0), 1L, "500.00", "100.00", "90.00", "700.00");
        assertBreakdown(results.get(1), 2L, "10.00", "0.00", "1.80", "21.80");
        assertTrue(service.calculateCharges(List.of()).isEmpty());

        service.printCharges(trades);
    }

    @Test
    void preservesFractionalRupeesAndRoundsToPaise() {
        BrokerageBreakdown result = service.calculateCharges(
                new Trade(TradeTypes.EQUITY_INTRADAY, BrokerPlans.REGULAR,
                        3L, TradeOptions.SELL, 1000D));
        assertBreakdown(result, 3L, "0.30", "0.25", "0.05", "10.60");

        result = service.calculateCharges(new Trade(TradeTypes.EQUITY_DELIVERY,
                BrokerPlans.REGULAR, 4L, TradeOptions.BUY, 1D));
        assertBreakdown(result, 4L, "0.01", "0.00", "0.00", "10.01");
    }

    @Test
    void rejectsInvalidTrades() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateCharges((Trade) null));
        assertThrows(IllegalArgumentException.class,
                () -> service.calculateCharges((List<Trade>) null));

        for (Double amount : new Double[]{-1D, null, Double.NaN, Double.POSITIVE_INFINITY}) {
            Trade trade = new Trade(TradeTypes.EQUITY_DELIVERY, BrokerPlans.REGULAR,
                    1L, TradeOptions.SELL, amount);
            assertThrows(IllegalArgumentException.class, () -> service.calculateCharges(trade));
        }

        for (Trade trade : List.of(
                new Trade(null, BrokerPlans.REGULAR, 1L, TradeOptions.SELL, 100D),
                new Trade(TradeTypes.EQUITY_DELIVERY, null, 1L, TradeOptions.SELL, 100D),
                new Trade(TradeTypes.EQUITY_DELIVERY, BrokerPlans.REGULAR, null, TradeOptions.SELL, 100D),
                new Trade(TradeTypes.EQUITY_DELIVERY, BrokerPlans.REGULAR, 1L, null, 100D))) {
            assertThrows(IllegalArgumentException.class, () -> service.calculateCharges(trade));
        }

        assertFalse(TradeTypes.isValid("INVALID"));
        assertFalse(TradeTypes.isValid(null));
        assertTrue(TradeTypes.isValid("EQUITY_DELIVERY"));
        assertTrue(new ValidationUtil().validateTradeBody(new Trade(
                TradeTypes.EQUITY_DELIVERY, BrokerPlans.REGULAR, 1L, TradeOptions.BUY, 0D)));
    }

    private void assertBreakdown(BrokerageBreakdown result, Long tradeId, String brokerage,
                                 String stt, String gst, String total) {
        assertEquals(tradeId, result.getTradeId());
        assertEquals(new BigDecimal(brokerage), result.getBaseBrokerage());
        assertEquals(new BigDecimal(stt), result.getStt());
        assertEquals(new BigDecimal("10.00"), result.getTransactionCharges());
        assertEquals(new BigDecimal(gst), result.getGst());
        assertEquals(new BigDecimal(total), result.getTotalCharges());
    }
}
