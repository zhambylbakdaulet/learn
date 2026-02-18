package Projectnumber6;

import java.util.List;

public  class GuestUser extends User  {
    @Override
    public List<String> getPermissions() {
        return List.of("READ");
    }

    public GuestUser(String name, int age) {
        super(name, age, String.valueOf(UserRole.STUDENT));

    }

}



