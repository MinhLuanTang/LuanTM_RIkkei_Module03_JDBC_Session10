package CoBan3;

import java.util.LinkedList;
import java.util.Scanner;

class User {
    private String name;
    private String email;
    private String phone;

    public User(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void display() {
        System.out.println("Ten: " + name + " | Email: " + email + " | SDT: " + phone);
    }
}

public class CoBan3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<User> users = new LinkedList<>();
        int choice = 0;

        while (choice != 4) {
            System.out.println("===== QUAN LY NGUOI DUNG (LINKEDLIST) =====");
            System.out.println("1. Them nguoi dung");
            System.out.println("2. Xoa nguoi dung theo email");
            System.out.println("3. Hien thi danh sach nguoi dung");
            System.out.println("4. Thoat");
            System.out.print("Lua chon cua ban: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen tu 1 den 4.");
                continue;
            }

            switch (choice) {
                case 1:
                    addUser(scanner, users);
                    break;
                case 2:
                    deleteUserByEmail(scanner, users);
                    break;
                case 3:
                    displayUsers(users);
                    break;
                case 4:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
                    break;
            }
        }

        scanner.close();
    }

    private static void addUser(Scanner scanner, LinkedList<User> users) {
        try {
            System.out.print("Nhap ten nguoi dung: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Ten khong duoc de trong.");
            }

            System.out.print("Nhap email: ");
            String email = scanner.nextLine().trim();
            if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                throw new IllegalArgumentException("Email khong hop le.");
            }

            System.out.print("Nhap so dien thoai: ");
            String phone = scanner.nextLine().trim();
            if (!phone.matches("\\d{9,11}")) {
                throw new IllegalArgumentException("So dien thoai phai gom 9 den 11 chu so.");
            }

            for (User u : users) {
                if (u.getEmail().equalsIgnoreCase(email)) {
                    throw new IllegalArgumentException("Email da ton tai trong danh sach.");
                }
            }

            users.add(new User(name, email, phone));
            System.out.println("Da them nguoi dung thanh cong.");
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void deleteUserByEmail(Scanner scanner, LinkedList<User> users) {
        try {
            System.out.print("Nhap email can xoa: ");
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                throw new IllegalArgumentException("Email khong duoc de trong.");
            }

            boolean removed = users.removeIf(u -> u.getEmail().equalsIgnoreCase(email));
            if (removed) {
                System.out.println("Da xoa nguoi dung co email: " + email);
            } else {
                System.out.println("Khong tim thay nguoi dung co email: " + email);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void displayUsers(LinkedList<User> users) {
        if (users.isEmpty()) {
            System.out.println("Danh sach nguoi dung dang rong.");
            return;
        }
        System.out.println("--- Danh sach nguoi dung ---");
        int index = 1;
        for (User user : users) {
            System.out.print(index++ + ". ");
            user.display();
        }
    }
}