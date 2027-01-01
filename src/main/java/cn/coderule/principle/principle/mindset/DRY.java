package cn.coderule.principle.principle.mindset;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a single point of knowledge in the system (Don't Repeat Yourself).
 *
 * <p>Every piece of knowledge must have a single, unambiguous, authoritative
 * representation. Use the annotation in two ways: mark the one element that
 * is the source of truth, or mark seemingly duplicated code that is
 * intentionally kept separate, recording in {@link #reason()} why merging it
 * would be wrong — some duplication is cheaper than the wrong abstraction.
 *
 * <p>Example:
 * <pre>{@code
 * @DRY(reason = "Single source of truth for the VAT rate; do not hard-code it elsewhere")
 * public static final BigDecimal VAT_RATE = new BigDecimal("0.19");
 * }</pre>
 *
 * <p>See Andrew Hunt and David Thomas, <em>The Pragmatic Programmer</em>.
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface DRY {

    /**
     * Records why this element is the single point of knowledge, or why the
     * apparent duplication is kept deliberately.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";
}
