package homework_tests;

import homework.ValidEmail;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ValidEmailTest {
    /**
     * Valid emails ("test@example.com", "testmail@gmail.com")
     * Invalid emails ("no-at-symbol", "djkf.com")
     * null
     */
    ValidEmail validator = new ValidEmail();

    @ParameterizedTest
    @ValueSource(strings = {
            "test@example.com",
            "testmail@gmail.com"
    })
    void testValidEmails(String email) {
        assertTrue(validator.isValidEmail(email), "Expected valid email " + email);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "no-at-symbol",
            "djkf.com"
    })
    void testInvalidEmails(String email) {
        assertFalse(validator.isValidEmail(email), "Expected invalid email " + email);
    }

    @Test
    void nullEmail() {
        assertFalse(validator.isValidEmail(null), "Null email");
    }
}
