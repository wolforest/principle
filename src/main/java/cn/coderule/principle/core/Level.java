package cn.coderule.principle.core;

/**
 * Severity of an issue.
 */
public enum Level {
    /** Readability issue with little functional risk. */
    LOW,
    /** Confusing code that is likely to cause misunderstandings. */
    MEDIUM,
    /** High-risk or error-prone code that should be addressed soon. */
    HIGH
}
