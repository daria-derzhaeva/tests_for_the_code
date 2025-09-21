package homework_tests;

import homework.ValidPhoneNumber;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class ValidPhoneNumberTest {
    /**
     * Valid numbers ("+1 1234567890")
     * Invalid numbers ("12345", "invalid")
     * Null
     */
    ValidPhoneNumber validator = new ValidPhoneNumber();

    @ParameterizedTest
    @CsvSource({
            "+1 1234567890",
            "+3 9876543210"
    })
    void testValidPhoneNumbers(String phone) {
        assertTrue(validator.isValidPhoneNumber(phone), "Expected valid phone: " + phone);
    }

    @ParameterizedTest
    @CsvSource({
            "12345",
            "invalid",
            "*&*)_99"
    })
    void testInvalidPhoneNumbers(String phone) {
        assertFalse(validator.isValidPhoneNumber(phone), "Expected invalid phone: ");
    }

    @Test
    void testNullNumber() {
        assertThrows(NullPointerException.class, () -> validator.isValidPhoneNumber(null));
    }
}
