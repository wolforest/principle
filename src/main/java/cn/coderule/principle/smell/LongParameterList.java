package cn.coderule.principle.smell;

import cn.coderule.principle.core.Level;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Flags a signature with more parameters than a reader can track.
 *
 * <p>Long lists are hard to call correctly — booleans and nulls especially —
 * and the parameters usually travel together: a cluster of values that
 * belongs to one concept. Introduce a parameter object for the cluster, or a
 * builder at the boundary.
 *
 * <p>Example:
 * <pre>{@code
 * @LongParameterList(
 *     reason = "Eight parameters; userId, tenantId and locale always travel together",
 *     suggestions = {
 *         "Group them into a RequestContext parameter object"
 *     }
 * )
 * public Report build(String userId, String tenantId, Locale locale, ...) { ... }
 * }</pre>
 *
 * <p>See Martin Fowler, <em>Refactoring</em>, "Long Parameter List".
 */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.SOURCE)
@Documented
@BadSmell
public @interface LongParameterList {

    /**
     * Records what makes the parameter list hard to call correctly.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";

    /**
     * Suggests how to shorten the list, such as which parameters to group
     * into an object.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};

    /**
     * Indicates how urgent the cleanup is.
     *
     * @return the severity level, defaulting to {@link Level#MEDIUM}
     */
    Level severity() default Level.MEDIUM;
}
