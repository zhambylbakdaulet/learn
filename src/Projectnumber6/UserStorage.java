package Projectnumber6;

public interface UserStorage {
    void addUser(User user);

    void delete(int id);

    User findById(int id);

}
