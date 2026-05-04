package org.example.domain;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable input to the payment-method rules engine.
 *
 * <p>Validation happens in the canonical constructor so that no rule
 * implementation has to defend against null or negative values.</p>
 */
public record PaymentContext(BigDecimal price, Category category) {

    public PaymentContext {
        Objects.requireNonNull(price, "price must not be null");
        Objects.requireNonNull(category, "category must not be null");
        if (price.signum() < 0) {
            throw new IllegalArgumentException("price must be non-negative, got " + price);
        }
    }

    public static PaymentContext of(double price, Category category) {
        return new PaymentContext(BigDecimal.valueOf(price), category);
    }
}
