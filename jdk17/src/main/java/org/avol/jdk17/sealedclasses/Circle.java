package org.avol.jdk17.sealedclasses;


public final class Circle implements Shape /*extends Polygon*/ {  //uncomment this will cause compilation issue since Circle is not allowed to implement Polygon.
    public void draw() {

    }
}
