package org.avol.jdk21.emoji;

public class EmojiEx extends Exception {

    public static void main(String[] args) {
        String context = "You can eat water too! ";
        context += new String(Character.toChars(0x1F349));  //0x263A for smiley
        System.out.println(context);

        //https://www.fileformat.info/info/unicode/char/263a/index.htm for searching emojis.

        System.out.println(Character.isEmoji(0x1F349));
    }
}
