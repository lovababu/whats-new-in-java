package org.avol.jdk23;

public class Main {

    public static void main(String[] args) {
        String s =  "LOVA";
        int number = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            // Convert to binary string
            String binaryString = Integer.toBinaryString(ch);
            System.out.println(binaryString);
            // Pad with leading zeros to ensure 8 bits
            // "%8s" formats the string to a width of 8, right-aligned, padding with spaces
            // .replace(' ', '0') replaces the spaces with zeros
            String eightBitBinary = String.format("%8s", binaryString).replace(' ', '0');

            System.out.println("Binarycode: " + (ch) + " = " + (int)ch + " = " + eightBitBinary);
        }

        /*String heart = "❤";
        byte[] bytes = heart.getBytes(java.nio.charset.StandardCharsets.UTF_8);

        System.out.print("Binary representation of ❤: ");
        for (byte b : bytes) {
            System.out.print(String.format("%8s", Integer.toBinaryString(b & 0xFF)).replace(' ', '0') + " ");
        }*/

        String s0=  "00100000 01001100  01001111  01010110  01000001";
        String s1 = "1111111000001111  01010011  01010011  01000001";
    }
}
