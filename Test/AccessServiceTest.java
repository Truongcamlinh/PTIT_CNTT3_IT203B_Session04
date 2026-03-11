import Ex05.AccessService;
import Ex05.Action;
import Ex05.Role;
import Ex05.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccessServiceTest {
    private AccessService service;
    private User admin;
    private User moderator;
    private User user;

    @BeforeEach
    void setUp(){
        service = new AccessService();

        admin = new User(Role.ADMIN);
        moderator = new User(Role.MODERATOR);
        user = new User(Role.USER);
    }

    @AfterEach
    void tearDown(){
        admin = null;
        moderator = null;
        user = null;
    }

    @Test
    void adminShouldDeleteUser(){
        assertTrue(service.canPerformAction(admin, Action.DELETE_USER));
    }

    @Test
    void adminShouldLockUser(){
        assertTrue(service.canPerformAction(admin, Action.LOCK_USER));
    }

    @Test
    void adminShouldViewProfile(){
        assertTrue(service.canPerformAction(admin, Action.VIEW_PROFILE));
    }

    // MODERATOR tests
    @Test
    void moderatorCannotDeleteUser(){
        assertFalse(service.canPerformAction(moderator, Action.DELETE_USER));
    }

    @Test
    void moderatorCanLockUser(){
        assertTrue(service.canPerformAction(moderator, Action.LOCK_USER));
    }

    @Test
    void moderatorCanViewProfile(){
        assertTrue(service.canPerformAction(moderator, Action.VIEW_PROFILE));
    }

    // USER tests
    @Test
    void userCannotDeleteUser(){
        assertFalse(service.canPerformAction(user, Action.DELETE_USER));
    }

    @Test
    void userCannotLockUser(){
        assertFalse(service.canPerformAction(user, Action.LOCK_USER));
    }

    @Test
    void userCanViewProfile(){
        assertTrue(service.canPerformAction(user, Action.VIEW_PROFILE));
    }
}
