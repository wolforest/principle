package cn.coderule.principle.principle.document;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a type or method with no observable side effects.
 *
 * <p>Same input, same output, and nothing else in the system changes: no
 * hidden writes, no mutated arguments, no dependence on mutable global state.
 * Side-effect-free code can be reordered, cached, tested, and run in
 * parallel freely. Use {@link #reason()} to record subtle guarantees, such as
 * logging being the only observable effect.
 *
 * <p>Example:
 * <pre>{@code
 * @SideEffectFree
 * public Money taxOf(Order order) { ... }
 * }</pre>
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface SideEffectFree {

    /**
     * Records subtle guarantees about the absence of effects.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";
}
