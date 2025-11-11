package org.avol.jdk21.string;

public class StringBuilderBufferEx {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello");
        sb.repeat("-", 5);
        System.out.println(sb); //Hello-----

        StringBuffer sf = new StringBuffer("World");
        sf.repeat("*", 5);
        System.out.println(sf);
    }
}
