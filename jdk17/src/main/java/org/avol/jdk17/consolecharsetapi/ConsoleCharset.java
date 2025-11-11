package org.avol.jdk17.consolecharsetapi;

import java.io.Console;
import java.nio.charset.Charset;

/**
 * Run this program from console using java command.
 * Running from IDE may cause NPE.

 * System.console() is new method to return Console Charset.
 */
public class ConsoleCharset {

    public static void main(String[] args) {
        Console console = System.console();
        System.out.println("Console Charset: " + console.charset());  // Returns IBM437
        System.out.println("Default Charset: " + Charset.defaultCharset()); // Returns windows-1252
        char[] s = console.readPassword();
    }
}
