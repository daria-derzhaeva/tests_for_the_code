package homework_tests;

import homework.LeapYear;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class LeapYearTest {
    /**
     * common years
     * leap years (2020, 2000, 1600)
     * years that are divisible by 100 but not by 400 (1900, 2100)
     */
    LeapYear leapYear = new LeapYear();

    @ParameterizedTest
    @CsvSource({
            "2019, false",
            "2021, false",
            "2020, true",
            "2000, true",
            "1600, true",
            "1900, false",
            "2100, false"
    })
    void testLeapYear(int year, boolean expected) {
        assertEquals(expected, leapYear.isLeapYear(year));
    }
}
