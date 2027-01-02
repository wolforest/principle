package cn.coderule.principle.principle.module;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a package or module that is being checked against the Acyclic
 * Dependencies Principle.
 *
 * <p>There must be no cycles in the component dependency graph: when package
 * A depends on B and B depends back on A, neither can be built, tested, or
 * released independently, and changes ripple around the loop forever.
 *
 * <p>Use {@link #compliant()} to record whether the annotated package sits in
 * a dependency cycle. It defaults to {@code true}, so a bare {@code @ADP}
 * records a pass; set it to {@code false} to flag a violation, and describe
 * the judgment in {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @ADP(
 *     compliant = false,
 *     explanation = "web -> domain -> dto -> web forms a cycle",
 *     suggestions = {
 *         "Move the shared types into a lower package both can depend on",
 *         "Break the cycle with an interface owned by the upper package"
 *     }
 * )
 * package com.example.web;
 * }</pre>
 *
 * <p>See Robert C. Martin, <em>Clean Architecture</em>, ch. 13-14.
 */
@Target({ElementType.PACKAGE, ElementType.MODULE})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface ADP {

    /**
     * Whether the annotated package is free of dependency cycles. Defaults to
     * {@code true}, so a bare {@code @ADP} records a pass; set it to
     * {@code false} to flag a violation.
     *
     * @return {@code true} if the package is not part of a dependency cycle,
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
     * Suggests how the cycle could be broken, such as extracting shared
     * types downward or inverting a dependency.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
