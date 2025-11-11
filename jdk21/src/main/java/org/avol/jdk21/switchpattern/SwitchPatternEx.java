package org.avol.jdk21.switchpattern;

public class SwitchPatternEx {

    public static void main(String[] args) {

        System.out.println(STR."formatterPatternSwitch(4) : \{formatterPatternSwitch(4)}");;
        System.out.println(STR."formatterPatternSwitch(\"Lova\") : \{formatterPatternSwitch("Lova")}");
        System.out.println(STR."formatterPatternSwitch(5.6) : \{formatterPatternSwitch(5.6)}");
    }

    static String formatterPatternSwitch(Object obj) {
        return switch (obj) {
            case Integer i -> String.format("int %d", i);
            case Long l    -> String.format("long %d", l);
            case Double d  -> String.format("double %f", d);
            case String s  -> String.format("String %s", s);
            case null -> null;
            default        -> obj.toString();
        };
    }
}
