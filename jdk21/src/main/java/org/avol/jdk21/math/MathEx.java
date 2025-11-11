package org.avol.jdk21.math;

public class MathEx {

    public static void main(String[] args) {

        System.out.println(Math.clamp(6, 8, 18)); //returns 8, as 6 is less than 8
        System.out.println(StrictMath.clamp(0.5, 0, 1)); //returns 0.5, as it is within the range of 0 and 1
    }
}
