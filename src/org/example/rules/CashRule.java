package org.example.rules;

import java.util.Optional;

import org.example.domain.PaymentContext;
import org.example.domain.PaymentMethod;

/** CASH is always available. */
public final class CashRule implements PaymentRule {
    @Override
    public Optional<PaymentMethod> evaluate(PaymentContext ctx) {
        return Optional.of(PaymentMethod.CASH);
    }
}
