package Projectnumber6;

import java.util.ArrayList;
import java.util.Scanner;

public class UserManage {
    static Scanner input = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();
    static User currentUser;

    public static void main(String[] args) {
        UserManage ui = new UserManage();
        ui.menu();
    }

    public void menu() {
        while (true) {
            System.out.println("\n1. Добавить пользователя\n2. Удалить пользователя\n3. Найти пользователя\n4. Показать всех\n7. Выход");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> addUser();
                case 2 -> deleteUser();
                case 3 -> findUser();
                case 4 -> showUsers();
                case 7 -> { return; }
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void deleteUser() {
        System.out.print("Enter ID to delete: ");
        int id = input.nextInt();

        boolean removed = users.removeIf(u -> u.UserId == id);
        System.out.println(removed ? "Deleted!" : "User not found.");
    }

    public void addUser() {
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Age: ");
        int age = input.nextInt();
        input.nextLine();
        System.out.print("Role (ADMIN/STUDENT/GUEST): ");
        String roleStr = input.nextLine().toUpperCase();

        User newUser;
        if (roleStr.equals("ADMIN")) newUser = new AdminUser(name, age);
        else if (roleStr.equals("GUEST")) newUser = new GuestUser(name, age);
        else newUser = new StudentUser(name, age);

        users.add(newUser);
        System.out.println("Added with ID: " + newUser.UserId);
    }

    public void showUsers() {
        users.forEach(System.out::println);
    }

    public void findUser() {
        System.out.print("Name: ");
        String name = input.nextLine();
        users.stream()
                .filter(u -> u.name.equalsIgnoreCase(name))
                .findFirst()
                .ifPresentOrElse(System.out::println, () -> System.out.println("Not found"));
    }
}