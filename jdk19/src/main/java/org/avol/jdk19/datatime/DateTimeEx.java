package org.avol.jdk19.datatime;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeEx {

    public static void main(String[] args) {

        //ofLocalizedPattern() introduced in 19, read the documentation for more details.
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofLocalizedPattern("yMMM");
        System.out.println(dateTimeFormatter.format(LocalDateTime.now())); //outputs Apr 2024.
    }
}
