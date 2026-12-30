package cn.coderule.principle.principle.guideline;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a type that is being checked against the Single Responsibility Principle.
 *
 * <p>A type should have one, and only one, reason to change. In practice this means
 * it should focus on a single responsibility and not mix unrelated concerns such as
 * business logic, persistence, and presentation.
 *
 * <p>Use {@link #compliant()} to record whether the annotated type follows the
 * principle. It defaults to {@code true}, so a bare {@code @SRP} records a pass;
 * set it to {@code false} to flag a violation, and describe the judgment in
 * {@link #explanation()}. The goal is to make design decisions visible during code
 * review, not to enforce them at runtime.
 *
 * <p>Example:
 * <pre>{@code
 * @SRP(
 *     compliant = false,
 *     explanation = "OrderService both calculates prices and sends notification emails",
 *     suggestions = {
 *         "Extract price calculation into PricingService",
 *         "Move email notification into NotificationService"
 *     }
 * )
 * public class OrderService { ... }
 * }</pre>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SRP {

    /**
     * Whether the annotated type follows the Single Responsibility Principle.
     * Defaults to {@code true}, so a bare {@code @SRP} records a pass; set it
     * to {@code false} to flag a violation.
     *
     * @return {@code true} if the type has a single responsibility, {@code false} otherwise
     */
    boolean compliant() default true;

    /**
     * Explains why the type does or does not follow the principle.
     *
     * @return the explanation, or an empty string if none was provided
     */
    String explanation() default "";

    /**
     * Suggests how the type could be improved, such as splitting or renaming responsibilities.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
