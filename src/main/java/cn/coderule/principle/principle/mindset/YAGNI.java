package cn.coderule.principle.principle.mindset;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a capability deliberately left out (You Aren't Gonna Need It).
 *
 * <p>Build what is required now, not what might be required later:
 * speculative generality costs more than the change it prepares for.
 * Use {@link #reason()} to record what was left out and what would trigger
 * adding it, so the next reader knows the gap is a decision, not an oversight.
 *
 * <p>Example:
 * <pre>{@code
 * @YAGNI(reason = "No persistence layer yet; add one when a second consumer appears")
 * public final class InMemoryOrderStore implements OrderStore { ... }
 * }</pre>
 *
 * <p>See Extreme Programming, Kent Beck and Ron Jeffries.
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface YAGNI {

    /**
     * Records what was left out and what would trigger adding it.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";
}
