package homework_tests;

import homework.FindSecondMax;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class FindSecondMaxTest {
    /**
     * regular array
     * array with same numbers
     * one element in the array
     * negative numbers in the array
     */
    FindSecondMax findSecond = new FindSecondMax();

    @Test
    void testRegularArray() {
        int[] numbers = {1, 2, 3, 4, 5};
        int secondMax = 4;
        int actual = findSecond.findSecondMax(numbers);
        assertEquals(secondMax, actual, "We expected " + secondMax + " but happened " + actual);
    }

    @Test
    void testSameNumbersArray() {
        int[] numbers = {1, 1, 1, 1};
        assertThrows(NoSuchElementException.class, () -> findSecond.findSecondMax(numbers), "Array with same numbers");
    }

    @Test
    void testOneElementArray() {
        int[] numbers = {1};
        assertThrows(IllegalArgumentException.class, () -> findSecond.findSecondMax(numbers), "One element in the array");
    }

    @Test
    void testNegativeNumbersArray() {
        int[] numbers = {-1, -2, -3, -4};
        int secondMax = -2;
        int actual = findSecond.findSecondMax(numbers);
        assertEquals(secondMax, actual, "We expected " + secondMax + " but happened " + actual);
    }
}
