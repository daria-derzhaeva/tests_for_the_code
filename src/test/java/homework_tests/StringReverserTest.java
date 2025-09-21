package homework_tests;

import homework.StringReverser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class StringReverserTest {
    /**
     * usual lines
     * empty line
     * null
     */
    StringReverser reverser = new StringReverser();

    @ParameterizedTest
    @CsvSource({
            "mother, rehtom",
            "ball, llab",
            "'', ''"
    })
    void testCheckReverses(String input, String expected) {
        assertEquals(expected, reverser.reverse(input));
    }

    @Test
    void testNull() {
        assertNull(reverser.reverse(null));
    }
}
