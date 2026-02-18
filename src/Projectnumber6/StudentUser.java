package Projectnumber6;

import java.util.List;

public class StudentUser extends User  {
     @Override
     public List<String> getPermissions() {
         return List.of("READ");
     }

    public StudentUser(String name, int age) {
        super(name, age, String.valueOf(UserRole.STUDENT));
    }


}


