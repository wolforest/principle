package cn.coderule.principle.principle.document;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a term of the ubiquitous language and pins down its agreed meaning.
 *
 * <p>The ubiquitous language is the shared vocabulary of domain experts,
 * developers, and code: when the code says {@code Shipment} and the business
 * says "shipment", both must mean exactly the same thing. Use
 * {@link #definition()} to record the agreed meaning, so the next reader does
 * not have to guess.
 *
 * <p>Example:
 * <pre>{@code
 * @UbiquitousLanguage(definition = "A payment attempt; may fail without affecting the order")
 * public record Payment(PaymentId id, OrderId orderId, Money amount) { }
 * }</pre>
 *
 * <p>See Eric Evans, <em>Domain-Driven Design</em>.
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.RECORD_COMPONENT})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface UbiquitousLanguage {

    /**
     * The agreed meaning of the term in the domain.
     *
     * @return the definition, or an empty string if none was provided
     */
    String definition() default "";
}
