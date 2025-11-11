package org.avol.jdk21.recordpattern;

/**
 * As of JDK 21, the record pattern with switch/if statements not only test whether a value is an instance of record type P,
 * But also extract the components x & y from the value directly, by invoking accessor methods on behalf our behalf.
 */
public class RecordPatternEx {


    public static void main(String[] args) {
        printSum_J16(new Point(3, 4));
        printSum_J16(new Point(3, 4));
    }
    record Point(int x, int y) {

    }


    //Till Jdk16, The pattern variable p. it only checks whether p is instance of Point. (Note: Prior to 16 we need to explicitly type cast to check instance of)
    static void printSum_J16(Object obj) {
        if (obj instanceof Point p) {
            int x = p.x();
            int y = p.y();
            System.out.println(x+y);
        }
    }

    //In Jdk19 it is preview, in JDK21 GAed, now not only checking type of object also jdk extract the components (x, y) by invoking accessor methods and assign to variables.
    static void printSum_J21(Object obj) {
        if (obj instanceof Point(int x, int y)) {   //x and y having actual values.
            System.out.println(x+y);
        }
    }

}
