package com.LLD.LLDPractice.BrokerageCalculator.Impl.AdditionalChargesImpl;

import com.LLD.LLDPractice.BrokerageCalculator.AdditionalCharges;
import com.LLD.LLDPractice.BrokerageCalculator.Interface.AdditionalChargesInterface;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
public class TransactionChargesImpl implements AdditionalChargesInterface {
    @Override
    public Double calculateAdditionalCharges(Double amount) {
        return 0D;
    }

    @Override
    public AdditionalCharges getAdditionalChargesType() {
        return null;
    }
}
