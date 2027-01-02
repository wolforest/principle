package cn.coderule.principle.smell;

import cn.coderule.principle.core.Level;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Flags a method too long to hold in your head.
 *
 * <p>The signs: multiple levels of abstraction in one body, comments acting
 * as section headers, loops nested three deep, a name that cannot cover what
 * the body really does. Extract the pieces into methods named after what they
 * do.
 *
 * <p>Example:
 * <pre>{@code
 * @LongMethod(
 *     reason = "Parses, validates, prices, and persists in one body",
 *     suggestions = {
 *         "Extract validate(order) before the pricing block",
 *         "Let the caller decide where to persist"
 *     }
 * )
 * public void process(Order order) { ... }
 * }</pre>
 *
 * <p>See Martin Fowler, <em>Refactoring</em>, "Long Method".
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.SOURCE)
@Documented
@BadSmell
public @interface LongMethod {

    /**
     * Records what makes the method hard to hold in one's head.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";

    /**
     * Suggests which pieces to extract into their own methods.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};

    /**
     * Indicates how urgent the extraction is.
     *
     * @return the severity level, defaulting to {@link Level#MEDIUM}
     */
    Level severity() default Level.MEDIUM;
}
