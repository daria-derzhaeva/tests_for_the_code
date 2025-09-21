package homework_tests;

import homework.Factorial;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FactorialTest {
    /**
     * 0! = 1
     * small numbers (1!, 5!, 7!)
     * negative numbers
     */
    Factorial factorial = new Factorial();

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "5, 120",
            "7, 5040"
    })
    void testFactorialValidNumbers(int input, int expected) {
        assertEquals(expected, factorial.factorial(input));
    }

    @Test
    void testFactorialNegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> factorial.factorial(-3));
    }
}
