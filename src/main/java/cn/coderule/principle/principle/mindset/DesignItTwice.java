package cn.coderule.principle.principle.mindset;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Records the designs considered before choosing one (Design It Twice).
 *
 * <p>A major design decision deserves at least two significantly different
 * candidate designs; comparing them is cheap while the decision is young and
 * expensive once the code has grown around the first idea. Use
 * {@link #alternatives()} to record what was considered and rejected, and
 * {@link #reason()} to record why the chosen design won.
 *
 * <p>Example:
 * <pre>{@code
 * @DesignItTwice(
 *     alternatives = {
 *         "Enum-driven state machine: rejected, the enum grows with every feature",
 *         "Actor per connection: rejected, too much concurrency machinery"
 *     },
 *     reason = "Explicit transition table keeps concurrency out of the state logic"
 * )
 * public final class SessionStateMachine { ... }
 * }</pre>
 *
 * <p>See John Ousterhout, <em>A Philosophy of Software Design</em>.
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.PACKAGE})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface DesignItTwice {

    /**
     * The alternative designs that were considered and rejected.
     *
     * @return the alternatives, or an empty array if none were provided
     */
    String[] alternatives() default {};

    /**
     * Records why the chosen design won over the alternatives.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";
}
