package com.fact.models;

import java.util.HashMap;
import java.util.Map;

public class PaymentDataBuilder {

    private Map<String, Object> data = new HashMap<>();

    public PaymentDataBuilder withUserData(Map<String, Object> userData) {
        if (userData != null) {
            data.putAll(userData);
        }
        return this;
    }

    public PaymentDataBuilder withDefaults(String paymentId) {
        data.putIfAbsent("amount", 100);
        data.putIfAbsent("currency", "USD");
        data.putIfAbsent("paymentMethod", "CreditCard");
        return this;
    }

    public Map<String, Object> build() {
        return data;
    }
}
