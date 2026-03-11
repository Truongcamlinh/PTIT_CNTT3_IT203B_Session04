package Ex05;

public class AccessService {
    public boolean canPerformAction(User user, Action action) {
        Role role = user.getRole();

        switch (role) {
            case ADMIN:
                return true;
            case MODERATOR:
                return action != Action.DELETE_USER;
            case USER:
                return action == Action.VIEW_PROFILE;
            default:
                return false;
        }
    }
}
