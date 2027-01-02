package cn.coderule.principle.principle.module;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a package or module that is being checked against the Common Closure
 * Principle.
 *
 * <p>Classes that change for the same reasons, at the same times, belong
 * together in the same component; classes that change at different times for
 * different reasons belong apart. It is the Single Responsibility Principle
 * applied to a whole component.
 *
 * <p>Use {@link #compliant()} to record whether the annotated package closes
 * against one kind of change. It defaults to {@code true}, so a bare
 * {@code @CCP} records a pass; set it to {@code false} to flag a violation,
 * and describe the judgment in {@link #explanation()}.
 *
 * <p>Example:
 * <pre>{@code
 * @CCP(
 *     compliant = false,
 *     explanation = "A tax rule change and a schema migration both touch this package",
 *     suggestions = {
 *         "Separate tax calculation from persistence"
 *     }
 * )
 * package com.example.billing;
 * }</pre>
 *
 * <p>See Robert C. Martin, <em>Clean Architecture</em>, ch. 13-14.
 */
@Target({ElementType.PACKAGE, ElementType.MODULE})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface CCP {

    /**
     * Whether the annotated package changes for one set of reasons at one
     * time. Defaults to {@code true}, so a bare {@code @CCP} records a pass;
     * set it to {@code false} to flag a violation.
     *
     * @return {@code true} if the package is closed against unrelated kinds
     *         of change, {@code false} otherwise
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
     * by reason for change.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};
}
