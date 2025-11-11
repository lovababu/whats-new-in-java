package org.avol.jdk21.string;

public class StringEx {

    public static void main(String[] args) {

        String s = "Hello, World";
        System.out.println(s.indexOf('o', 5, s.length()-1));

    }
}
