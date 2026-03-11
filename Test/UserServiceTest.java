
import Bai02.UserService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    @Test
    void testAge18Valid() {
        UserService service = new UserService();
        int age = 18;
        boolean result = service.checkRegistrationAge(age);
        assertEquals(true, result);
    }

    @Test
    void testAge17Invalid() {
        UserService service = new UserService();
        int age = 17;
        boolean result = service.checkRegistrationAge(age);
        assertEquals(false, result);
    }

    @Test
    void testNegativeAgeThrowsException() {
        UserService service = new UserService();
        int age = -1;
        assertThrows(IllegalArgumentException.class, () -> {
            service.checkRegistrationAge(age);
        });
    }
}