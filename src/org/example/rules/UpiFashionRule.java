package org.example.rules;

import java.math.BigDecimal;
import java.util.Optional;

import org.example.domain.Category;
import org.example.domain.PaymentContext;
import org.example.domain.PaymentMethod;

/** UPI is allowed only for FASHION items priced between 50 and 100, inclusive. */
public final class UpiFashionRule implements PaymentRule {
    private static final BigDecimal MIN_PRICE = BigDecimal.valueOf(50);
    private static final BigDecimal MAX_PRICE = BigDecimal.valueOf(100);

    @Override
    public Optional<PaymentMethod> evaluate(PaymentContext ctx) {
        if (ctx.category() != Category.FASHION) {
            return Optional.empty();
        }
        BigDecimal price = ctx.price();
        boolean inBand = price.compareTo(MIN_PRICE) >= 0 && price.compareTo(MAX_PRICE) <= 0;
        return inBand ? Optional.of(PaymentMethod.UPI) : Optional.empty();
    }
}
