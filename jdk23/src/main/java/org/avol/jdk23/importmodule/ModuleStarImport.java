package org.avol.jdk23.importmodule;

import module java.base; //module import supported from jdk 23.
import java.util.function.Function;
import java.util.stream.*;  //traditional import package.

/**
 * Preview Feature.
 */
public class ModuleStarImport {
    public static void main(String[] args) {
        Map<String, String> smap = new HashMap<>();
        String[] sset = new String[] {"One", "Two", "Three"};

        Map<String, String> capMap = Stream.of(sset).collect(
                Collectors.toMap(String::toUpperCase, Function.identity())
        );
        System.out.println(capMap);

    }
}
