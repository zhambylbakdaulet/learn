package Projectnumber6;
import java.util.*;

public abstract class UserServiceImpl implements UserService {
    private List<User> users = new ArrayList<>();

    @Override
    public void register(String name, int age, UserRole role) {
        User user = switch (role) {
            case ADMIN -> new AdminUser(name, age);
            case STUDENT -> new StudentUser(name, age);
            case GUEST -> new GuestUser(name, age);
        };
        users.add(user);
    }

    public List<User> getAllUsers() { return new ArrayList<>(users); }

    public void deleteById(int id) {
        boolean removed = users.removeIf(u -> u.UserId == id);
        if (!removed) throw new UserNotFoundException("ID " + id + " not found.");
    }

    public void sortUsers() { Collections.sort(users); }
}