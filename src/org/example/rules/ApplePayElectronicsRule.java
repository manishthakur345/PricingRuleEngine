package org.example.rules;

import java.math.BigDecimal;
import java.util.Optional;

import org.example.domain.Category;
import org.example.domain.PaymentContext;
import org.example.domain.PaymentMethod;

/** APPLE_PAY is allowed only for ELECTRONICS priced strictly above 1000. */
public final class ApplePayElectronicsRule implements PaymentRule {
    private static final BigDecimal MIN_PRICE_EXCLUSIVE = BigDecimal.valueOf(1000);

    @Override
    public Optional<PaymentMethod> evaluate(PaymentContext ctx) {
        if (ctx.category() != Category.ELECTRONICS) {
            return Optional.empty();
        }
        return ctx.price().compareTo(MIN_PRICE_EXCLUSIVE) > 0
                ? Optional.of(PaymentMethod.APPLE_PAY)
                : Optional.empty();
    }
}
