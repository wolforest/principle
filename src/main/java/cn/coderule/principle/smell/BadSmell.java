package cn.coderule.principle.smell;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Umbrella marker for annotations that denote a code smell.
 *
 * <p>Annotation types carrying this marker, such as {@link WTF}, flag code a
 * reader stumbled over. Tools can discover all smell annotations in a
 * codebase by looking for {@code @BadSmell} on the annotation type, without
 * hard-coding the list.
 */
@Target(ElementType.ANNOTATION_TYPE)
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface BadSmell {
}
