package org.avol.jdk9;

public class Main {

    public static void main(String[] args) {
        Integer i = 1;
        Integer j = 1;
        System.out.println(i == j);

        Integer x = 1000;
        Integer y = 1000;

        System.out.println(x.getClass());
        System.out.println(y.getClass());
        System.out.println(x == y);
    }
}
