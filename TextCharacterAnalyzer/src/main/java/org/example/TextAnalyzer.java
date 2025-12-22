package org.example;

import java.util.Scanner;

public class TextAnalyzer {
    public static void main(String[] args) {

        Scanner write = new Scanner(System.in);

        System.out.println("Type some text to here:");
        String text = write.next();

        CharacterCounter charsCounter = new CharacterCounter();

        System.out.println(charsCounter.countCharsFrom(text));
    }
}