package cn.coderule.principle.principle.guideline;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a type or method that is being checked against the Open-Closed Principle.
 *
 * <p>Software entities should be open for extension but closed for modification:
 * new behavior should be added by writing new code that plugs into an abstraction,
 * not by editing tried-and-tested code.
 *
 * <p>Use {@link #compliant()} to record whether the annotated element follows the
 * principle. It defaults to {@code true}, so a bare {@code @OCP} records a pass;
 * set it to {@code false} to flag a violation, and describe the judgment in
 * {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @OCP(
 *     compliant = false,
 *     explanation = "Every new discount type requires editing the switch in calculate()",
 *     suggestions = {
 *         "Introduce a DiscountStrategy interface",
 *         "Register strategies instead of branching on a type code"
 *     }
 * )
 * public Money calculate(Order order) { ... }
 * }</pre>
 *
 * <p>See Bertrand Meyer, <em>Object-Oriented Software Construction</em> (1988),
 * and Robert C. Martin's formulation of the principle.
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface OCP {

    /**
     * Whether the annotated element follows the Open-Closed Principle.
     * Defaults to {@code true}, so a bare {@code @OCP} records a pass; set it
     * to {@code false} to flag a violation.
     *
     * @return {@code true} if the element is open for extension but closed for
     *         modification, {@code false} otherwise
     */
    boolean compliant() default true;

    /**
     * Explains why the element does or does not follow the principle.
     *
     * @return the explanation, or an empty string if none was provided
     */
    String explanation() default "";

    /**
     * Suggests how the element could be improved, such as introducing an
     * abstraction that new behavior can extend.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
