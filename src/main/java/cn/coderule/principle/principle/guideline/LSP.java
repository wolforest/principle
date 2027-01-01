package cn.coderule.principle.principle.guideline;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a subtype or overriding method that is being checked against the
 * Liskov Substitution Principle.
 *
 * <p>Subtypes must be substitutable for their base types: code that depends on
 * the base type must keep working, without surprises, when it is given a
 * subtype instead.
 *
 * <p>Use {@link #compliant()} to record whether the annotated element preserves
 * the base type's behavioral contract. It defaults to {@code true}, so a bare
 * {@code @LSP} records a pass; set it to {@code false} to flag a violation, and
 * describe the judgment in {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @LSP(
 *     compliant = false,
 *     explanation = "Square.setSize throws when width and height differ",
 *     suggestions = {
 *         "Do not model Square as a subtype of Rectangle"
 *     }
 * )
 * public class Square extends Rectangle { ... }
 * }</pre>
 *
 * <p>See Barbara Liskov, "Data Abstraction and Hierarchy" (1987).
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface LSP {

    /**
     * Whether the annotated element can be substituted for its base type
     * without breaking the caller's expectations. Defaults to {@code true},
     * so a bare {@code @LSP} records a pass; set it to {@code false} to flag
     * a violation.
     *
     * @return {@code true} if the behavioral contract of the base type is
     *         preserved, {@code false} otherwise
     */
    boolean compliant() default true;

    /**
     * Explains why the element does or does not preserve the contract.
     *
     * @return the explanation, or an empty string if none was provided
     */
    String explanation() default "";

    /**
     * Suggests how the element could be improved, such as reshaping the
     * hierarchy so the substitution actually holds.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
