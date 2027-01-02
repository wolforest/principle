package cn.coderule.principle.smell;

import cn.coderule.principle.core.Level;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Flags an unexplained literal or flag.
 *
 * <p>What does {@code 0.19} mean, what does status {@code "S"} mean? The
 * reader has to reconstruct the meaning from context that will not always be
 * there. Name the value where it lives, or move it beside the concept it
 * encodes.
 *
 * <p>Example:
 * <pre>{@code
 * @MagicValue(
 *     reason = "0.19 appears twice with no name; the tax rate lives in configuration",
 *     suggestions = {
 *         "Load the rate from configuration and name the fallback constant DEFAULT_VAT_RATE"
 *     }
 * )
 * public Money vatOf(Money net) { ... }
 * }</pre>
 *
 * <p>See Martin Fowler, <em>Refactoring</em>, and the "magic numbers" rule
 * of thumb.
 */
@Target({
    ElementType.FIELD,
    ElementType.PARAMETER,
    ElementType.LOCAL_VARIABLE,
    ElementType.METHOD
})
@Retention(RetentionPolicy.SOURCE)
@Documented
@BadSmell
public @interface MagicValue {

    /**
     * Records which literals are unexplained and what they encode.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";

    /**
     * Suggests where the value should be named.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};

    /**
     * Indicates how urgent the naming is.
     *
     * @return the severity level, defaulting to {@link Level#MEDIUM}
     */
    Level severity() default Level.MEDIUM;
}
