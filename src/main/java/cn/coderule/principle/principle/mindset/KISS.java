package cn.coderule.principle.principle.mindset;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a deliberately simple design (Keep It Simple, Stupid).
 *
 * <p>Prefer the simplest design that works: complexity is a cost paid by
 * every future reader, not by the author. Use {@link #reason()} to record
 * why the simple variant was chosen, or which flexibility was consciously
 * given up to stay simple.
 *
 * <p>Example:
 * <pre>{@code
 * @KISS(reason = "A plain loop is clearer than a parallel stream for 20 items")
 * public Amount sum(List<Amount> amounts) { ... }
 * }</pre>
 *
 * <p>See Kelly Johnson's design rule at Lockheed's Skunk Works.
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface KISS {

    /**
     * Records why the simple design was chosen and what was given up for it.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";
}
