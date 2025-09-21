package homework_tests;

import homework.ParityChecker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParityCheckerTest {
    /**
     * Tests:
     * happy path:
     * even numbers
     * odd numbers
     * zero value
     * negative numbers (even negative and odd negative)
     */
    @Test
    public void TestEvenNumber() {
        ParityChecker checker = new ParityChecker();
        boolean expectedResult = true;
        int number = 2;
        boolean actualResult = checker.isEven(number);
        assertEquals(expectedResult, actualResult, "We expected " + expectedResult + " but happened " + actualResult);
    }

    @Test
    public void TestOddNumber() {
        ParityChecker checker = new ParityChecker();
        boolean expectedResult = false;
        int number = 1;
        boolean actualResult = checker.isEven(number);
        assertEquals(expectedResult, actualResult, "We expected " + expectedResult + " but happened " + actualResult);
    }

    @Test
    public void TestZeroValue() {
        ParityChecker checker = new ParityChecker();
        boolean expectedResult = true;
        int number = 0;
        boolean actualResult = checker.isEven(number);
        assertEquals(expectedResult, actualResult, "We expected " + expectedResult + " but happened " + actualResult);
    }

    @Test
    public void TestNegativeEvenNumber() {
        ParityChecker checker = new ParityChecker();
        boolean expectedResult = true;
        int number = -2;
        boolean actualResult = checker.isEven(number);
        assertEquals(expectedResult, actualResult, "We expected " + expectedResult + " but happened " + actualResult);
    }

    @Test
    public void TestNegativeOddNumber() {
        ParityChecker checker = new ParityChecker();
        boolean expectedResult = false;
        int number = -1;
        boolean actualResult = checker.isEven(number);
        assertEquals(expectedResult, actualResult, "We expected " + expectedResult + " but happened " + actualResult);
    }

}
