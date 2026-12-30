package cn.coderule.principle.principle.mindset;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface SingleResponsibility {
    /** 1. Whether the principle is followed. Required, to avoid misjudgment caused by a default value. */
    boolean compliant();

    /** 2. Explanation */
    String explanation() default "";
}
