package cn.coderule.principle.principle.module;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a package or module that is being checked against the Common Reuse
 * Principle.
 *
 * <p>Classes that are not reused together should not be grouped together:
 * do not force users of a component to depend on more than they actually use.
 * It is the Interface Segregation Principle applied to a whole component.
 *
 * <p>Use {@link #compliant()} to record whether everything in the annotated
 * package is used by the same set of reusers. It defaults to {@code true}, so
 * a bare {@code @CRP} records a pass; set it to {@code false} to flag a
 * violation, and describe the judgment in {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @CRP(
 *     compliant = false,
 *     explanation = "Pulling in one queue helper drags in the whole math toolkit",
 *     suggestions = {
 *         "Split the toolkit along reuser boundaries"
 *     }
 * )
 * package com.example.util;
 * }</pre>
 *
 * <p>See Robert C. Martin, <em>Clean Architecture</em>, ch. 13-14.
 */
@Target({ElementType.PACKAGE, ElementType.MODULE})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface CRP {

    /**
     * Whether the annotated package is used as a whole by its reusers.
     * Defaults to {@code true}, so a bare {@code @CRP} records a pass; set it
     * to {@code false} to flag a violation.
     *
     * @return {@code true} if classes in the package are reused together,
     *         {@code false} otherwise
     */
    boolean compliant() default true;

    /**
     * Explains why the package does or does not follow the principle.
     *
     * @return the explanation, or an empty string if none was provided
     */
    String explanation() default "";

    /**
     * Suggests how the package could be improved, such as splitting it so
     * reusers depend only on what they need.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
