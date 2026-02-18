package Projectnumber6;

import java.util.List;
import java.util.Objects;
import java.util.Random;

abstract class User implements Comparable<User> {
    public abstract List<String> getPermissions();

    String name;
    int age;
    int UserId;
    String role;


    public User(String name, int age, String role) {
        this.name = name;
        this.age = age;
        this.role = role;
        generateUserId();

    }

    public void generateUserId() {
        Random rand = new Random();

        this.UserId = rand.nextInt(900) + 100;
    }


    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", UserId=" + UserId +
                ", role='" + role + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return UserId == user.UserId &&
                age == user.age;
    }


    @Override
    public int hashCode() {
        return Objects.hash(name, age, UserId);
    }

    @Override
    public int compareTo(User o) {
        return Integer.compare(this.UserId, o.UserId);
    }


}




