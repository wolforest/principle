package cn.coderule.principle.principle.mindset;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks exceptions that carry what a reader needs to act.
 *
 * <p>A useful exception says what failed, in what context (identifiers,
 * states, values), and what to do about it. "Save failed" forces the reader
 * to debug; "Order 42 is in state SHIPPED, expected PENDING" can be acted on
 * directly. Use {@link #reason()} to record what context is included.
 *
 * <p>Example:
 * <pre>{@code
 * @UsefulException(reason = "Includes the order id, its current state, and the allowed transitions")
 * public final class InvalidOrderTransitionException extends RuntimeException { ... }
 * }</pre>
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface UsefulException {

    /**
     * Records what context the exception carries and what action its message
     * suggests.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";
}
