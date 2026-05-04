package org.example;

import java.util.Set;

import org.example.domain.Category;
import org.example.domain.PaymentContext;
import org.example.domain.PaymentMethod;
import org.example.service.PaymentMethodResolver;
import org.example.service.RuleBasedPaymentMethodResolver;

/**
 * Demo client. Holds no business logic — it just composes a resolver and
 * prints the result for a few representative inputs.
 */
public final class App {

    private final PaymentMethodResolver resolver;

    public App(PaymentMethodResolver resolver) {
        this.resolver = resolver;
    }

    public static void main(String[] args) {
        App app = new App(RuleBasedPaymentMethodResolver.defaultResolver());

        app.print(PaymentContext.of(45,   Category.SWEETS));
        app.print(PaymentContext.of(75,   Category.FASHION));
        app.print(PaymentContext.of(120,  Category.FASHION));
        app.print(PaymentContext.of(1500, Category.ELECTRONICS));
    }

    private void print(PaymentContext ctx) {
        Set<PaymentMethod> allowed = resolver.resolve(ctx);
        System.out.printf("price=%s, category=%s -> %s%n",
                ctx.price().toPlainString(), ctx.category(), allowed);
    }
}
