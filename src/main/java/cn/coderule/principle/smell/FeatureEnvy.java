package cn.coderule.principle.smell;

import cn.coderule.principle.core.Level;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Flags a method that lives with the wrong class.
 *
 * <p>The method reads another class's state more than its own — chains of
 * getters on a foreign object — so it envies that class and belongs there.
 * Move it next to the data it works on.
 *
 * <p>Example:
 * <pre>{@code
 * @FeatureEnvy(
 *     reason = "Touches six Invoice getters and none of BillingService's own state",
 *     suggestions = {
 *         "Move the method into Invoice as invoice.totalDue()"
 *     }
 * )
 * public Money totalDue(Invoice invoice) { ... }
 * }</pre>
 *
 * <p>See Martin Fowler, <em>Refactoring</em>, "Feature Envy".
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.SOURCE)
@Documented
@BadSmell
public @interface FeatureEnvy {

    /**
     * Records which foreign data the method envies.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";

    /**
     * Suggests where the method should live instead.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};

    /**
     * Indicates how urgent the move is.
     *
     * @return the severity level, defaulting to {@link Level#MEDIUM}
     */
    Level severity() default Level.MEDIUM;
}
