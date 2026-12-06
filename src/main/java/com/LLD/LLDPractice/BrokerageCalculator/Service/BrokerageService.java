package com.LLD.LLDPractice.BrokerageCalculator.Service;

import com.LLD.LLDPractice.BrokerageCalculator.Trade;

import java.util.concurrent.ConcurrentHashMap;

public class BrokerageService {

    ConcurrentHashMap<String, Trade> trades = new ConcurrentHashMap<>();


}
