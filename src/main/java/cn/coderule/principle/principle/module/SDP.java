package cn.coderule.principle.principle.module;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a package or module that is being checked against the Stable
 * Dependencies Principle.
 *
 * <p>Dependencies between components should point in the direction of overall
 * stability: depend on things that are at least as stable as you are. A
 * volatile component that is depended on forces its dependents to churn.
 *
 * <p>Use {@link #compliant()} to record whether the annotated package only
 * depends on more stable packages. It defaults to {@code true}, so a bare
 * {@code @SDP} records a pass; set it to {@code false} to flag a violation,
 * and describe the judgment in {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @SDP(
 *     compliant = false,
 *     explanation = "The stable domain package depends on a frequently changing transport package",
 *     suggestions = {
 *         "Invert the dependency: transport should know domain, not the other way around"
 *     }
 * )
 * package com.example.domain;
 * }</pre>
 *
 * <p>See Robert C. Martin, <em>Clean Architecture</em>, ch. 13-14.
 */
@Target({ElementType.PACKAGE, ElementType.MODULE})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface SDP {

    /**
     * Whether the annotated package depends only on packages at least as
     * stable as itself. Defaults to {@code true}, so a bare {@code @SDP}
     * records a pass; set it to {@code false} to flag a violation.
     *
     * @return {@code true} if dependencies point toward stability,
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
     * Suggests how the package could be improved, such as removing or
     * inverting a dependency on a volatile package.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
