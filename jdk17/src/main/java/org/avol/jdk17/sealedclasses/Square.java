package org.avol.jdk17.sealedclasses;

/**
 * Square implements Polygon, and it restricts other classes to extending with final.
 * */
public final class Square extends Polygon implements Shape {

    @Override
    public void draw() {

        String r = """
                ------
                |    |
                ------
                """;
        System.out.println("Drawing Square :");
        System.out.println(r);
    }
}
