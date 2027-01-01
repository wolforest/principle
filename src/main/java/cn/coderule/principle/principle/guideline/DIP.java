package cn.coderule.principle.principle.guideline;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a type or package that is being checked against the Dependency
 * Inversion Principle.
 *
 * <p>High-level policy should not depend on low-level detail; both should
 * depend on abstractions. Ownership of the interface belongs to the calling,
 * high-level side.
 *
 * <p>Use {@link #compliant()} to record whether the annotated element depends
 * on abstractions rather than concrete infrastructure. It defaults to
 * {@code true}, so a bare {@code @DIP} records a pass; set it to
 * {@code false} to flag a violation, and describe the judgment in
 * {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @DIP(
 *     compliant = false,
 *     explanation = "OrderService constructs MySQLRepository directly",
 *     suggestions = {
 *         "Define a Repository interface owned by OrderService",
 *         "Inject the implementation instead of instantiating it"
 *     }
 * )
 * public class OrderService { ... }
 * }</pre>
 *
 * <p>See Robert C. Martin, <em>Agile Software Development: Principles,
 * Patterns, and Practices</em>.
 */
@Target({ElementType.TYPE, ElementType.PACKAGE})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface DIP {

    /**
     * Whether the annotated element depends on abstractions rather than on
     * concrete detail. Defaults to {@code true}, so a bare {@code @DIP}
     * records a pass; set it to {@code false} to flag a violation.
     *
     * @return {@code true} if dependencies point toward abstractions,
     *         {@code false} otherwise
     */
    boolean compliant() default true;

    /**
     * Explains why the element does or does not follow the principle.
     *
     * @return the explanation, or an empty string if none was provided
     */
    String explanation() default "";

    /**
     * Suggests how the element could be improved, such as defining an
     * abstraction owned by the high-level side.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
