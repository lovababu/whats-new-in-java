package org.avol.jdk19.collections;

import java.util.HashMap;
import java.util.stream.IntStream;

public class CollectionsEx {

    public static void main(String[] args) {

        var preAllocatedMap = HashMap.newHashMap(5);

        IntStream.range(0, 5).forEach(value -> {
            preAllocatedMap.put("k"+value, "v"+value);
        });

        System.out.println(preAllocatedMap.size());

        IntStream.range(5, 8).forEach(value -> {
            preAllocatedMap.put("k"+value, "v"+value);
        });

        System.out.println(preAllocatedMap.size());
        System.out.println(preAllocatedMap);
    }
}
