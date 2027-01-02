package cn.coderule.principle.smell;

import cn.coderule.principle.core.Level;
import cn.coderule.principle.core.SmellType;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks code that is confusing or surprising enough to make a reader ask "WTF?".
 *
 * <p>Use it to flag the exact place that needs clarification and record the reader's
 * question in {@link #question()}. The purpose is not to blame the author, but to
 * surface ambiguities that should be renamed, simplified, or documented. All members
 * are optional, so a bare {@code @WTF} can simply mark the spot.
 *
 * <p>When the smell has a name, prefer the dedicated annotations in this
 * package: {@link GodClass}, {@link LongMethod}, {@link LongParameterList},
 * {@link FeatureEnvy}, {@link PrimitiveObsession}, and {@link MagicValue}.
 * Keep {@code @WTF} for the smells you cannot name yet.
 *
 * <p>Example:
 * <pre>{@code
 * @WTF(
 *     question = "Why does this loop also mutate the input list?",
 *     reason = "The side effect is not obvious from the method name",
 *     suggestions = {
 *         "Return a new list",
 *         "Rename the method to make the mutation explicit"
 *     },
 *     severity = Level.HIGH,
 *     category = SmellType.SIDE_EFFECT
 * )
 * public void process(List<Item> items) { ... }
 * }</pre>
 *
 * @see BadSmell
 */
@Target({
    ElementType.TYPE,
    ElementType.METHOD,
    ElementType.FIELD,
    ElementType.CONSTRUCTOR,
    ElementType.PARAMETER,
    ElementType.LOCAL_VARIABLE
})
@Retention(RetentionPolicy.SOURCE)
@Documented
@BadSmell
public @interface WTF {
    /**
     * The question a reader would ask about this code. Optional; when left
     * empty, {@link #reason()} can carry the explanation instead.
     *
     * @return the question a reader would ask, or an empty string if none was provided
     */
    String question() default "";

    /**
     * Explains why this code is confusing.
     *
     * @return the reason, or an empty string if none was provided
     */
    String reason() default "";

    /**
     * Suggests how the code could be improved, such as renaming, splitting, or documenting it.
     *
     * @return the suggestions, or an empty array if none were provided
     */
    String[] suggestions() default {};

    /**
     * Indicates how severe the issue is.
     *
     * @return the severity level, defaulting to {@link Level#MEDIUM}
     */
    Level severity() default Level.MEDIUM;

    /**
     * Categorizes the kind of code smell.
     *
     * @return the smell category, defaulting to {@link SmellType#OTHER}
     */
    SmellType category() default SmellType.OTHER;
}
