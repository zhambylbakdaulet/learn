package Projectnumber6;

import java.util.ArrayList;
import java.util.List;

public abstract class InMemoryUserStorage  implements UserStorage {
    private List<User> database = new ArrayList<>();
    public void add (User user) {
        database.add(user);

    }

}
