package com.LLD.LLDPractice.BrokerageCalculator;

import lombok.Value;

import java.math.BigDecimal;

@Value
public class BrokerageBreakdown {
    Long tradeId;
    BigDecimal baseBrokerage;
    BigDecimal stt;
    BigDecimal transactionCharges;
    BigDecimal gst;
    BigDecimal totalCharges;
}
