package cn.coderule.principle.principle.mindset;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Records the contract an element promises to its callers (Design by Contract).
 *
 * <p>A contract has three parts: preconditions the caller must satisfy,
 * postconditions the implementation guarantees, and invariants that hold
 * before and after every call. Writing them down turns implicit assumptions
 * into an explicit agreement between caller and callee.
 *
 * <p>Example:
 * <pre>{@code
 * @DesignByContract(
 *     precondition = {"amount is positive", "account is open"},
 *     postcondition = {"balance decreased by exactly amount"}
 * )
 * public void withdraw(Money amount) { ... }
 * }</pre>
 *
 * <p>See Bertrand Meyer, <em>Object-Oriented Software Construction</em>,
 * and the Eiffel language where the contract is executable.
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface DesignByContract {

    /**
     * What the caller must make true before the call.
     *
     * @return the preconditions, or an empty array if none were provided
     */
    String[] precondition() default {};

    /**
     * What the implementation guarantees after the call returns.
     *
     * @return the postconditions, or an empty array if none were provided
     */
    String[] postcondition() default {};

    /**
     * What must hold before and after every call of the annotated type.
     *
     * @return the invariants, or an empty array if none were provided
     */
    String[] invariant() default {};
}
