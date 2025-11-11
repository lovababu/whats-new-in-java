package org.avol.jdk23.flexibleconstructorbody;

/**
 *   Preview feature from JDK22.
 */
public class FlexibleConstructorBody extends Exception {

    public FlexibleConstructorBody(String error, int code) {
        if (error == null) {
            throw new RuntimeException("Empty error description.");
        }
        super(error); //This is not possible prior to JDK23, super()/this() statement must be the first statement in a constructor.
    }
}
