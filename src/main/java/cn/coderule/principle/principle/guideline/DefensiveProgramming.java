package cn.coderule.principle.principle.guideline;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a method or constructor that is being checked against defensive
 * programming.
 *
 * <p>Reject invalid state early and loudly instead of propagating it: guard
 * clauses at public boundaries turn caller bugs into immediate, obvious
 * errors rather than corrupted state discovered far away.
 *
 * <p>Use {@link #compliant()} to record whether the annotated boundary
 * validates what it accepts. It defaults to {@code true}, so a bare
 * {@code @DefensiveProgramming} records a pass; set it to {@code false} to
 * flag a boundary that lets bad input through, and describe the judgment in
 * {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @DefensiveProgramming(
 *     compliant = false,
 *     explanation = "accepts a null order and fails three layers deeper with an NPE",
 *     suggestions = {
 *         "Reject a null order with an IllegalArgumentException at the top"
 *     }
 * )
 * public Refund issueRefund(Order order) { ... }
 * }</pre>
 *
 * <p>See Andrew Hunt and David Thomas, <em>The Pragmatic Programmer</em>
 * ("Dead Programs Tell No Lies").
 */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface DefensiveProgramming {

    /**
     * Whether the annotated boundary validates what it accepts. Defaults to
     * {@code true}, so a bare {@code @DefensiveProgramming} records a pass;
     * set it to {@code false} to flag a violation.
     *
     * @return {@code true} if invalid input is rejected early,
     *         {@code false} otherwise
     */
    boolean compliant() default true;

    /**
     * Explains why the boundary does or does not reject invalid input early.
     *
     * @return the explanation, or an empty string if none was provided
     */
    String explanation() default "";

    /**
     * Suggests how the boundary could be hardened, such as which guard to
     * add.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
