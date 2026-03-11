import Ex03.UserProcessor;
import Practive.User;
import Practive.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.testng.annotations.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.assertEquals;

public class UserProcessorTest {
    private UserProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new UserProcessor();
    }

    @Test
    void shouldReturnValidEmail_whenEmailIsCorrect() {
        String email = processor.processEmail("user@gmail.com");
        assertEquals("user@gmail.com", email);
    }

    @Test
    void shouldThrowException_whenEmailMissingAtSymbol() {
        assertThrows(
                IllegalAccessError.class,
                () -> processor.processEmail("usergmail.com")
        );
    }

    @Test
    void shouldThrowException_whenEmailMissingDomain() {
        assertThrows(
                IllegalAccessError.class,
                () -> processor.processEmail("user@")
        );
    }

    @Test
    void shouldConvertEmailToLowercase(){
        assertEquals("example@gmail.com", processor.processEmail(("Example@Gmail.com")));
    }

    static class UserServiceTest {
        private UserService userService;

        @BeforeEach
        void setUp(){
            userService = new UserService();
        }

        @org.junit.jupiter.api.Test
        void shouldAddUserSuccessfully(){
            User user = new User(1,"alice","alice@gmail.com");
            userService.addUser(user);
            Assertions.assertEquals(1, userService.getUsers().size());
        }

        @org.junit.jupiter.api.Test
        void shouldThrowExceptionWhenUsernameIsNull(){
            User user = new User(1,null,"alice@gmail.com");
            Assertions.assertThrows(
                    IllegalArgumentException.class,
                    () -> userService.addUser(user)
            );
        }

        @org.junit.jupiter.api.Test
        void shouldReturnNullWhenUserNotFound(){
            User result = userService.findUserById(100);
            assertNull(result);
        }

        @org.junit.jupiter.api.Test
        void shouldReturnTrueWhenEmailIsValid(){
            boolean result = userService.isValidEmail("test@gmail.com");
            assertTrue(result);
        }
    }
}
