package cn.coderule.principle.principle.module;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a package or module that is being checked against the Stable
 * Abstractions Principle.
 *
 * <p>The more stable a component is, the more abstract it should be:
 * stability must not prevent change, so stable components should consist of
 * interfaces and abstract classes that volatile implementations plug into.
 *
 * <p>Use {@link #compliant()} to record whether the stability and abstraction
 * of the annotated package match. It defaults to {@code true}, so a bare
 * {@code @SAP} records a pass; set it to {@code false} to flag a violation,
 * and describe the judgment in {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @SAP(
 *     compliant = false,
 *     explanation = "Every consumer depends on this package, yet it is all concrete classes",
 *     suggestions = {
 *         "Publish interfaces here and move concrete classes out"
 *     }
 * )
 * package com.example.core;
 * }</pre>
 *
 * <p>See Robert C. Martin, <em>Clean Architecture</em>, ch. 13-14.
 */
@Target({ElementType.PACKAGE, ElementType.MODULE})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface SAP {

    /**
     * Whether the annotated package is as abstract as its stability demands.
     * Defaults to {@code true}, so a bare {@code @SAP} records a pass; set it
     * to {@code false} to flag a violation.
     *
     * @return {@code true} if stable parts of the package are abstract,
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
     * Suggests how the package could be improved, such as extracting
     * interfaces from heavily depended-on classes.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
