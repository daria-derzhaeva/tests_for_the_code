package homework_tests;

import homework.FindMax;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class FindMaxTest {
    /**
     * regular array [3, 5, 7, 2]
     * 1 element in the array
     * negative numbers
     * empty array
     */
    public FindMax finder = new FindMax();

    @Test
    void testRegularArray() {
        int[] numbers = {3, 5, 7, 2};
        int result = finder.findMax(numbers);
        assertEquals(7, result);
    }

    @Test
    void testOneElementArray() {
        int[] number = {1};
        int result = finder.findMax(number);
        assertEquals(1, result);
    }

    @Test
    void testNegativeArray() {
        int[] numbers = {-1, -2, -7};
        int result = finder.findMax(numbers);
        assertEquals(-1, result);
    }

    @Test
    void testEmptyArrayThrowsException() {
        int[] numbers = {};
        assertThrows(NoSuchElementException.class, () -> finder.findMax(numbers));
    }
}
