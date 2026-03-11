import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import Bai06.*;

public class UserServiceTest_06 {

    private UserService service = new UserService();

    @Test
    void shouldUpdateProfileWhenEmailAndBirthDateValid() {

        User existing = new User("old@gmail.com",
                LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("new@gmail.com",
                        LocalDate.of(1999,1,1));

        List<User> users = new ArrayList<>();

        User result = service.updateProfile(existing,
                newProfile,
                users);

        assertNotNull(result);
    }

    @Test
    void shouldRejectUpdateWhenBirthDateInFuture() {

        User existing = new User("user@gmail.com",
                LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("new@gmail.com",
                        LocalDate.now().plusDays(1));

        List<User> users = new ArrayList<>();

        User result = service.updateProfile(existing,
                newProfile,
                users);

        assertNull(result);
    }

    @Test
    void shouldRejectUpdateWhenEmailDuplicated() {

        User existing = new User("old@gmail.com",
                LocalDate.of(2000,1,1));

        User other =
                new User("duplicate@gmail.com",
                        LocalDate.of(1998,1,1));

        List<User> users = new ArrayList<>();
        users.add(other);

        UserProfile newProfile =
                new UserProfile("duplicate@gmail.com",
                        LocalDate.of(1999,1,1));

        User result = service.updateProfile(existing,
                newProfile,
                users);

        assertNull(result);
    }

    @Test
    void shouldAllowUpdateWhenEmailSameAsCurrent() {

        User existing =
                new User("same@gmail.com",
                        LocalDate.of(2000,1,1));

        List<User> users = new ArrayList<>();
        users.add(existing);

        UserProfile newProfile =
                new UserProfile("same@gmail.com",
                        LocalDate.of(1999,1,1));

        User result = service.updateProfile(existing,
                newProfile,
                users);

        assertNotNull(result);
    }

    @Test
    void shouldUpdateWhenUserListEmpty() {

        User existing =
                new User("old@gmail.com",
                        LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("new@gmail.com",
                        LocalDate.of(1999,1,1));

        List<User> users = new ArrayList<>();

        User result = service.updateProfile(existing,
                newProfile,
                users);

        assertNotNull(result);
    }

    @Test
    void shouldRejectWhenEmailDuplicatedAndBirthDateFuture() {

        User existing =
                new User("old@gmail.com",
                        LocalDate.of(2000,1,1));

        User other =
                new User("duplicate@gmail.com",
                        LocalDate.of(1998,1,1));

        List<User> users = new ArrayList<>();
        users.add(other);

        UserProfile newProfile =
                new UserProfile("duplicate@gmail.com",
                        LocalDate.now().plusDays(1));

        User result = service.updateProfile(existing,
                newProfile,
                users);

        assertNull(result);
    }
}