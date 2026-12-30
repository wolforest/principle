package cn.coderule.principle.core;

/**
 * Category of a code smell.
 */
public enum SmellType {
    /** A name that misleads or hides what the element actually does. */
    NAMING,
    /** Code that is hard to follow because of size, nesting, or structure. */
    COMPLEXITY,
    /** A surprising mutation, especially hidden in a supposedly pure operation. */
    SIDE_EFFECT,
    /** Unsafe or confusing shared state, threading, or synchronization. */
    CONCURRENCY,
    /** An unexplained literal or flag whose meaning is not obvious. */
    MAGIC_VALUE,
    /** Anything that does not fit the categories above. */
    OTHER
}
