import Ex02.UserService;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.*;

public class UserServiceTest {
    @Test
    void TC01_age18_validRegistration(){
        AssertJUnit.assertEquals(true, new UserService().checkRegistrationAge(18));
    }

    @Test
    void TC02_age17_invalidRegistration(){
        assertEquals(false, new UserService().checkRegistrationAge(17));
    }

    @Test
    void TC03_negativeAge_throwsException(){
        assertThrows(IllegalArgumentException.class, ()-> new UserService().checkRegistrationAge(-1));
    }
}
