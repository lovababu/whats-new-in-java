package org.avol.jdk17.sealedclasses;

/**
 * Polygon is a Sealed Interface, only Rectangle and Square classes allowed to implement.
 *
 * Classes specified by permits must have a canonical name, otherwise a compile-time error is reported.
 * This means that anonymous classes and local classes cannot be permitted subtypes of a sealed class
 *
 * Constraints on its permitted classes.
 * 1. Sealed and its permitted classes must be on the same module, and, if declared in an unnamed module to the same package.
 * 2. Every Permitted class must implement/extend sealed interface/class
 * 3. Every Permitted class must be declared as final or use Record class which is final implicitly.
 * 4. A Permitted class could be a sealed class as well.
 * 5.
 */
public abstract sealed class Polygon permits Rectangle, Square {

    public abstract void draw();
}
