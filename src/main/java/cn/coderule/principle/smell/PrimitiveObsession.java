package cn.coderule.principle.smell;

import cn.coderule.principle.core.Level;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Flags domain concepts modeled as raw primitives.
 *
 * <p>A {@code String} for an email, an {@code int} for money, a bare map for
 * a whole request: validation logic scatters to every use site, and the type
 * system can no longer tell the concepts apart. Introduce small value types
 * that carry their own validation.
 *
 * <p>Example:
 * <pre>{@code
 * @PrimitiveObsession(
 *     reason = "Money travels as raw BigDecimal; scale and currency rules are repeated at every call site",
 *     suggestions = {
 *         "Introduce a Money value type carrying its currency"
 *     }
 * )
 * public void settle(BigDecimal amount, String currency) { ... }
 * }</pre>
 *
 * <p>See Martin Fowler, <em>Refactoring</em>, "Primitive Obsession".
 */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.SOURCE)
@Documented
@BadSmell
public @interface PrimitiveObsession {

    /**
     * Records which domain concept is hiding inside a primitive.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";

    /**
     * Suggests the value type to introduce.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};

    /**
     * Indicates how urgent the introduction is.
     *
     * @return the severity level, defaulting to {@link Level#MEDIUM}
     */
    Level severity() default Level.MEDIUM;
}
