package cn.coderule.principle.principle.document;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a class that is designed and documented for inheritance.
 *
 * <p>An inheritable class must document how its self-use of methods works:
 * which methods overridable subclasses may call, in what order, and under
 * what invariants. A class that cannot make that commitment must be declared
 * final instead. Use {@link #reason()} to record where the inheritance
 * contract is documented.
 *
 * <p>Example:
 * <pre>{@code
 * @CommentForInheritance(reason = "Self-use of render() is documented in render()'s javadoc")
 * public abstract class ReportTemplate { ... }
 * }</pre>
 *
 * <p>See Joshua Bloch, <em>Effective Java</em>, Item 19: "Design and document
 * for inheritance or else prohibit it".
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface CommentForInheritance {

    /**
     * Records where and how the inheritance contract is documented.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";
}
