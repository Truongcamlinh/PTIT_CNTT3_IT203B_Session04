import Bai01.UserValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserValidatorTest {

    @Test
    void testValidUsername() {
        UserValidator validator = new UserValidator();
        String username = "user123";
        boolean result = validator.isValidUsername(username);
        assertTrue(result);
    }

    @Test
    void testUsernameTooShort() {
        UserValidator validator = new UserValidator();
        String username = "abc";
        boolean result = validator.isValidUsername(username);
        assertFalse(result);
    }

    @Test
    void testUsernameContainsSpace() {
        UserValidator validator = new UserValidator();
        String username = "user name";
        boolean result = validator.isValidUsername(username);
        assertFalse(result);
    }
}