package homework_tests;

import homework.CountWords;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class CountWordsTest {
    /**
     * line with several words
     * line with one word
     * empty line
     * null
     * line with several space
     */
    CountWords counter = new CountWords();

    @Test
    void testSeveralWords() {
        String severalWords = "hello world";
        int expectedResult = 2;
        int actualResult = counter.countWords(severalWords);
        assertEquals(expectedResult, actualResult, "We expected " + expectedResult + " but happened " + actualResult);
    }

    @Test
    void testOneWord() {
        String oneWord = "hello";
        int expectedResult = 1;
        int actualResult = counter.countWords(oneWord);
        assertEquals(expectedResult, actualResult, "We expected " + expectedResult + " but happened " + actualResult);
    }

    @Test
    void testEmptyLine() {
        assertEquals(0, counter.countWords(""), "Empty line");
    }

    @Test
    void testNull() {
        assertThrows(NullPointerException.class, () -> counter.countWords(null));
    }

    @Test
    void testSeveralSpaces() {
        String severalSpaces = "One   two   three";
        int expectedResult = 3;
        int actualResult = counter.countWords(severalSpaces);
        assertEquals(expectedResult, actualResult, "We expected " + expectedResult + " but happened " + actualResult);

    }
}
