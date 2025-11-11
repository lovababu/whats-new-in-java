package org.avol.jdk17.sealedclasses;

/**
 *
 * <a href="https://openjdk.org/jeps/409">JEP-409</a>
 */
public class SealedClassesDemo {

    public static void main(String[] args) {

        Polygon sq = new Square();
        sq.draw();

        Polygon r = new Rectangle();
        r.draw();
    }
}
