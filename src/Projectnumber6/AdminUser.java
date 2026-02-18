package Projectnumber6;

import javax.management.relation.Role;
import java.util.List;

public class AdminUser extends User {
    public AdminUser(String name, int age) {
        super(name, age, String.valueOf(UserRole.ADMIN));
    }

    @Override
    public List<String> getPermissions() {
        return List.of("DELETE", "WRITE", "READ");
    }
}



