package cn.coderule.principle.smell;

import cn.coderule.principle.core.Level;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Flags a class that does the work of several.
 *
 * <p>The classic signs: many responsibilities, many fields, many
 * collaborators, and a name too vague to cover them. Every new requirement
 * touches the class because everything lives there. Split it by
 * responsibility, and use {@link #suggestions()} to record where the seams
 * are.
 *
 * <p>Example:
 * <pre>{@code
 * @GodClass(
 *     reason = "Owns pricing, persistence, and email notification",
 *     suggestions = {
 *         "Extract PricingService",
 *         "Extract OrderRepository"
 *     }
 * )
 * public class OrderService { ... }
 * }</pre>
 *
 * <p>See Martin Fowler, <em>Refactoring</em>, "Large Class".
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.SOURCE)
@Documented
@BadSmell
public @interface GodClass {

    /**
     * Records why this class is doing too much.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";

    /**
     * Suggests how to split the class, such as which responsibilities to
     * extract first.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};

    /**
     * Indicates how urgent the split is.
     *
     * @return the severity level, defaulting to {@link Level#MEDIUM}
     */
    Level severity() default Level.MEDIUM;
}
