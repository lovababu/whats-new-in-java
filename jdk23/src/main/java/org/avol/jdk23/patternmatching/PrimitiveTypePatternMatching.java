package org.avol.jdk23.patternmatching;

/**
 * Preview feature.
 */
public class PrimitiveTypePatternMatching {

    public static void main(String[] args) {
        switchWithPrimitiveTypes(0);
        switchWithPrimitiveTypes(1.1f);
        switchWithPrimitiveTypes(true);
    }

    //From Jdk 23, switch pattern matching supports for primitive types as well.
    static void switchWithPrimitiveTypes(Object i) {
        switch (i){
            case int in -> System.out.println(in);
            case float fl -> System.out.println(fl);
            case boolean bn -> System.out.println(bn);
            default -> throw new IllegalStateException("Unexpected value: " + i);
        }
    }
}
