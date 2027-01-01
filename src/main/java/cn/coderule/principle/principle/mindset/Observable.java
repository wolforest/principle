package cn.coderule.principle.principle.mindset;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks code whose behavior can be understood from its observable output.
 *
 * <p>Observable code answers "what is it doing right now?" from logs, metrics,
 * and traces, without attaching a debugger or reading the source. Use
 * {@link #reason()} to record how the element is observed, so the next reader
 * knows which signal to look at.
 *
 * <p>Example:
 * <pre>{@code
 * @Observable(reason = "Emits an order_latency timer and logs the order id on every failure")
 * public void settle(Order order) { ... }
 * }</pre>
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface Observable {

    /**
     * Records how the element is observed: which logs, metrics, or traces
     * to look at.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";
}
