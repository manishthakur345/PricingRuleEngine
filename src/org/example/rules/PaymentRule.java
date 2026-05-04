package org.example.rules;

import java.util.Optional;

import org.example.domain.PaymentContext;
import org.example.domain.PaymentMethod;

/**
 * A single payment-method business rule.
 *
 * <p>Implementations must be pure: no side effects, no mutation of the
 * context, and no shared state between calls. A rule either contributes
 * exactly one {@link PaymentMethod} or contributes nothing.</p>
 */
@FunctionalInterface
public interface PaymentRule {
    Optional<PaymentMethod> evaluate(PaymentContext ctx);
}
