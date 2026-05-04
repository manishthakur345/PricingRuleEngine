package org.example.service;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.example.domain.PaymentContext;
import org.example.domain.PaymentMethod;
import org.example.rules.ApplePayElectronicsRule;
import org.example.rules.CardRule;
import org.example.rules.CashRule;
import org.example.rules.PaymentRule;
import org.example.rules.UpiFashionRule;

/**
 * Default {@link PaymentMethodResolver} that delegates to a list of
 * {@link PaymentRule}s. Open for extension (add new rules) and closed for
 * modification (existing rules and the resolver itself stay untouched).
 */
public final class RuleBasedPaymentMethodResolver implements PaymentMethodResolver {

    private final List<PaymentRule> rules;

    public RuleBasedPaymentMethodResolver(List<PaymentRule> rules) {
        Objects.requireNonNull(rules, "rules must not be null");
        if (rules.isEmpty()) {
            throw new IllegalArgumentException("rules must not be empty");
        }
        // Defensive copy keeps the resolver immutable from the caller's side.
        this.rules = List.copyOf(rules);
    }

    /** Wires the four standard rules defined by current business policy. */
    public static RuleBasedPaymentMethodResolver defaultResolver() {
        return new RuleBasedPaymentMethodResolver(List.of(
                new CashRule(),
                new CardRule(),
                new UpiFashionRule(),
                new ApplePayElectronicsRule()
        ));
    }

    @Override
    public Set<PaymentMethod> resolve(PaymentContext ctx) {
        Objects.requireNonNull(ctx, "ctx must not be null");
        EnumSet<PaymentMethod> result = EnumSet.noneOf(PaymentMethod.class);
        for (PaymentRule rule : rules) {
            rule.evaluate(ctx).ifPresent(result::add);
        }
        return Collections.unmodifiableSet(result);
    }
}
