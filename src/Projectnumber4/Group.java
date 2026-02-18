package Projectnumber4;

import java.util.ArrayList;

public class Group {
    String groupName;
    ArrayList<Student> students;

    public Group(String groupName) {
        this.groupName = groupName;
        students = new ArrayList<>();

    }
    @Override
    public String toString()
    {
        return "Group{" +
                "name='" + groupName + '\'' +
                '}';
    }
}
