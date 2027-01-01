package cn.coderule.principle.principle.guideline;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a type that is being checked against the Interface Segregation Principle.
 *
 * <p>Clients should not be forced to depend on methods they do not use. Fat
 * interfaces couple every client to behavior it never calls, so a change made
 * for one client breaks the others.
 *
 * <p>Use {@link #compliant()} to record whether the annotated interface or
 * class serves a cohesive set of clients. It defaults to {@code true}, so a
 * bare {@code @ISP} records a pass; set it to {@code false} to flag a
 * violation, and describe the judgment in {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @ISP(
 *     compliant = false,
 *     explanation = "ReadOnlyReport implements save() and delete() just to throw UnsupportedOperationException",
 *     suggestions = {
 *         "Split into ReadOperations and WriteOperations",
 *         "Let clients depend on the narrow interface they actually use"
 *     }
 * )
 * public interface UserRepository { ... }
 * }</pre>
 *
 * <p>See Robert C. Martin, <em>Agile Software Development: Principles,
 * Patterns, and Practices</em>.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface ISP {

    /**
     * Whether the annotated type forces clients to depend on methods they do
     * not use. Defaults to {@code true}, so a bare {@code @ISP} records a
     * pass; set it to {@code false} to flag a violation.
     *
     * @return {@code true} if the interface serves a cohesive set of clients,
     *         {@code false} otherwise
     */
    boolean compliant() default true;

    /**
     * Explains why the type does or does not follow the principle.
     *
     * @return the explanation, or an empty string if none was provided
     */
    String explanation() default "";

    /**
     * Suggests how the type could be improved, such as splitting it into
     * narrower interfaces.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
