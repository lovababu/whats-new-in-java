package org.avol.jdk17;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {

        Pattern pattern = Pattern.compile("OMS-(.*)-(.*)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher("OMS-SLOAN-ADMIN");
        boolean matchFound = matcher.find();
        if(matchFound) {
            System.out.println("Match found");
        } else {
            System.out.println("Match not found");
        }
        System.out.println(matcher.group(1));
        System.out.println(matcher.group(2));
    }
}
