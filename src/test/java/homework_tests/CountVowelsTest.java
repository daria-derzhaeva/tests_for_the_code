package homework_tests;

import homework.CountVowels;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CountVowelsTest {
    /**
     * different lines ("hello", "java", "AEIOU", "")
     * null
     * lines without vowels
     */
    CountVowels counter = new CountVowels();

    @ParameterizedTest
    @CsvSource({
            "hello, 2",
            "java, 2",
            "AEIOU, 5",
            "'', 0",
            "bnpk, 0",
            "r458!a, 1"
    })
    void testCountVowels(String input, int expected) {
        assertEquals(expected, counter.countVowels(input));
    }

    @Test
    void testNullInput() {
        assertThrows(IllegalArgumentException.class, () -> counter.countVowels(null));
    }


}
