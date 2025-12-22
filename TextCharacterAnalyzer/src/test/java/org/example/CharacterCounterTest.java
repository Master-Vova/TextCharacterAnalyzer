package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CharacterCounterTest {

    @Test
    void singleWordTest() {
        String expected = """
                Hello
                "h" - 1
                "e" - 1
                "l" - 2
                "o" - 1
                """;
        CharacterCounter charsCounter = new CharacterCounter();
        assertEquals (expected, charsCounter.countCharsFrom("Hello"));
    }

    @Test
    void sixWordTextTest() {
        String expected = """
                Most overnight successes took a long time
                "m" - 2
                "o" - 5
                "s" - 5
                "t" - 4
                " " - 6
                "v" - 1
                "e" - 4
                "r" - 1
                "n" - 2
                "i" - 2
                "g" - 2
                "h" - 1
                "u" - 1
                "c" - 2
                "k" - 1
                "a" - 1
                "l" - 1
                """;
        String testingText = "Most overnight successes took a long time";
        CharacterCounter charsCounter = new CharacterCounter();
        assertEquals (expected, charsCounter.countCharsFrom(testingText));
    }

    @Test
    void emptySpaceTest() {
        String expected = "    ";
        CharacterCounter charsCounter = new CharacterCounter();
        assertEquals (expected, charsCounter.countCharsFrom("    "));
    }
    @Test
    void nullTest() {
        String expected = "Null is sent to the formatter which isn't allowed";
        CharacterCounter charsCounter = new CharacterCounter();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                charsCounter.countCharsFrom(null));
        assertEquals(expected, exception.getMessage());
    }
}