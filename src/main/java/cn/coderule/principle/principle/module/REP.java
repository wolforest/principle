package cn.coderule.principle.principle.module;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a package or module that is being checked against the Reuse/Release
 * Equivalence Principle.
 *
 * <p>The granule of reuse is the granule of release: classes that are reused
 * together should be released together, under one name and one version, so a
 * reuser can track and upgrade what it depends on.
 *
 * <p>Use {@link #compliant()} to record whether the annotated package is a
 * sensible release unit. It defaults to {@code true}, so a bare {@code @REP}
 * records a pass; set it to {@code false} to flag a violation, and describe
 * the judgment in {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @REP(
 *     compliant = false,
 *     explanation = "Shared domain entities and unrelated date helpers are released as one jar",
 *     suggestions = {
 *         "Move the helpers into their own package",
 *         "Version and release the domain entities on their own"
 *     }
 * )
 * package com.example.shared;
 * }</pre>
 *
 * <p>See Robert C. Martin, <em>Clean Architecture</em>, ch. 13-14.
 */
@Target({ElementType.PACKAGE, ElementType.MODULE})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface REP {

    /**
     * Whether the annotated package is a coherent release unit. Defaults to
     * {@code true}, so a bare {@code @REP} records a pass; set it to
     * {@code false} to flag a violation.
     *
     * @return {@code true} if the classes in the package are released and
     *         reused together, {@code false} otherwise
     */
    boolean compliant() default true;

    /**
     * Explains why the package does or does not follow the principle.
     *
     * @return the explanation, or an empty string if none was provided
     */
    String explanation() default "";

    /**
     * Suggests how the package could be improved, such as regrouping classes
     * so each release serves one audience.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
