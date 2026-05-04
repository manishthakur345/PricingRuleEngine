package org.example.rules;

import java.math.BigDecimal;
import java.util.Optional;

import org.example.domain.PaymentContext;
import org.example.domain.PaymentMethod;

/** CARD is allowed when price is strictly greater than 50. */
public final class CardRule implements PaymentRule {
    private static final BigDecimal MIN_PRICE_EXCLUSIVE = BigDecimal.valueOf(50);

    @Override
    public Optional<PaymentMethod> evaluate(PaymentContext ctx) {
        return ctx.price().compareTo(MIN_PRICE_EXCLUSIVE) > 0
                ? Optional.of(PaymentMethod.CARD)
                : Optional.empty();
    }
}
