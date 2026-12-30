package cn.coderule.principle;

import cn.coderule.principle.core.Level;
import cn.coderule.principle.core.SmellType;
import cn.coderule.principle.principle.guideline.SRP;
import cn.coderule.principle.smell.WTF;
import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Locks the contract of finished annotations. Extend with one test per
 * annotation as it gets filled in.
 */
class AnnotationContractTest {

    @Test
    void srpIsRuntimeDocumentedAndTyped() {
        assertMetaAnnotations(SRP.class, ElementType.TYPE);
    }

    @Test
    void srpMembersFollowTheCompliantForm() {
        assertEquals(Boolean.TRUE, defaultValue(SRP.class, "compliant"), "compliant must default to true");
        assertEquals("", defaultValue(SRP.class, "explanation"));
        assertArrayEquals(new String[0], (String[]) defaultValue(SRP.class, "suggestions"));
    }

    @Test
    void wtfIsRuntimeDocumentedAndTyped() {
        assertMetaAnnotations(WTF.class,
                ElementType.TYPE,
                ElementType.METHOD,
                ElementType.FIELD,
                ElementType.CONSTRUCTOR,
                ElementType.PARAMETER,
                ElementType.LOCAL_VARIABLE);
    }

    @Test
    void wtfMembersFollowTheSmellForm() {
        assertEquals("", defaultValue(WTF.class, "question"), "question must be optional");
        assertEquals("", defaultValue(WTF.class, "reason"));
        assertArrayEquals(new String[0], (String[]) defaultValue(WTF.class, "suggestions"));
        assertEquals(Level.MEDIUM, defaultValue(WTF.class, "severity"));
        assertEquals(SmellType.OTHER, defaultValue(WTF.class, "category"));
    }

    private static void assertMetaAnnotations(Class<? extends Annotation> annotation, ElementType... targets) {
        Retention retention = annotation.getAnnotation(Retention.class);
        assertNotNull(retention, annotation.getSimpleName() + " must declare @Retention");
        assertEquals(RetentionPolicy.RUNTIME, retention.value(),
                annotation.getSimpleName() + " must be visible via reflection at runtime");
        assertNotNull(annotation.getAnnotation(Documented.class),
                annotation.getSimpleName() + " must be @Documented");
        Target target = annotation.getAnnotation(Target.class);
        assertNotNull(target, annotation.getSimpleName() + " must declare @Target");
        assertArrayEquals(targets, target.value());
    }

    @SuppressWarnings("unchecked")
    private static <T> T defaultValue(Class<? extends Annotation> annotation, String member) {
        try {
            return (T) annotation.getMethod(member).getDefaultValue();
        } catch (NoSuchMethodException e) {
            throw new AssertionError(annotation.getSimpleName() + " is missing member " + member, e);
        }
    }
}
