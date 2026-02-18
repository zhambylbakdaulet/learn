package Projectnumber6;

public  interface UserService {

    UserManage addUser(User user);


    UserManage start(User user);


    User searchUser(User user);

    UserManage deleteUser(User user);

    User sortUser(User user);

    void getPermission(User user);

    void register(String name, int age, UserRole role);
}