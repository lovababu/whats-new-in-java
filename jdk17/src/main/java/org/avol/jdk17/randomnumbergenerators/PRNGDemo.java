package org.avol.jdk17.randomnumbergenerators;

import java.util.random.RandomGenerator;

/**
 * PRNG: PseudoRandomNumberGenerators introduced in Jdk 17.
 * <a href="https://openjdk.org/jeps/356">JEP-356</a>
 */
public class PRNGDemo {

    public static void main(String[] args) {

        RandomGenerator g = RandomGenerator.of("L64X128MixRandom"); //refer spec for algorithms.
        System.out.println(g.nextInt());

        RandomGenerator g2 = RandomGenerator.of("L128X128MixRandom");
        System.out.println(g2.nextInt());

    }
}
