package org.avol.jdk17.sealedclasses;

/**
 * Rectangle Implements Polygon, and it can be marked as final or non-sealed to provide extension.
 */
public non-sealed class Rectangle extends Polygon implements Shape {
    @Override
    public void draw() {
        String r = """
                ----------
                |        |
                ----------
                """;
        System.out.println("Drawing rectangle :");
        System.out.println(r);
    }
}

class WierdShape extends Rectangle {


    @Override
    public void draw() {
        String r = """
                /-------\\
                |        |
                \\------//
                """;
        System.out.println("Drawing Wierd Shape :");
        System.out.println(r);
    }
}
