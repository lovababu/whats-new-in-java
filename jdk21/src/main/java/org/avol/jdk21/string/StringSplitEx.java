package org.avol.jdk21.string;

import java.util.Arrays;

public class StringSplitEx {

    public static void main(String[] args) {
        String s = "hello: world: Welcome: to java: bangalore: avol";

        System.out.println(Arrays.toString(s.split(":")));
        System.out.println(Arrays.toString(s.split(":", 4)));

        String[] tokens = s.splitWithDelimiters(":", 3); //introduced in 21, read doc.
        //[hello, :,  world, :,  Welcome: to java: bangalore: avol] , returns strings and matching delimeter in array, after two times rest of the string returned as element.
        System.out.println(STR."Token Length: \{tokens.length}");
        System.out.println(Arrays.toString(tokens));
    }
}
