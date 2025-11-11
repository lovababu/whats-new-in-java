package org.avol.jdk21.collections;

import java.util.ArrayList;

public class SequencedCollectionEx {

    public static void main(String[] args) {
        var numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);

        numbers.reversed(); // List<E> extends SequencedCollection<E>, visit doc to know new methods.
        numbers.addFirst(0);
        numbers.addLast(4);
        System.out.println(numbers.getFirst());
        System.out.println(numbers.getLast());
    }
}
