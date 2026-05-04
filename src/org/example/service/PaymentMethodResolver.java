package org.example.service;

import java.util.Set;

import org.example.domain.PaymentContext;
import org.example.domain.PaymentMethod;

/** Resolves the set of allowed payment methods for a given context. */
public interface PaymentMethodResolver {
    Set<PaymentMethod> resolve(PaymentContext ctx);
}
