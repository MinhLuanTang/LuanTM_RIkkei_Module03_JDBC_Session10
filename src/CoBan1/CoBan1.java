package CoBan1;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int age;
    private double gpa;

    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGpa() {
        return gpa;
    }

    public void display() {
        System.out.println("Ten: " + name + " | Tuoi: " + age + " | Diem TB: " + gpa);
    }
}

public class CoBan1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice = 0;

        while (choice != 3) {
            System.out.println("===== QUAN LY SINH VIEN =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Thoat");
            System.out.print("Lua chon cua ban: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen tu 1 den 3.");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent(scanner, students);
                    break;
                case 2:
                    displayStudents(students);
                    break;
                case 3:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
                    break;
            }
        }

        scanner.close();
    }

    private static void addStudent(Scanner scanner, ArrayList<Student> students) {
        String name;
        while (true) {
            System.out.print("Nhap ten sinh vien: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                break;
            }
            System.out.println("Loi: Ten khong duoc de trong.");
        }

        int age = 0;
        while (true) {
            System.out.print("Nhap tuoi: ");
            try {
                age = Integer.parseInt(scanner.nextLine().trim());
                if (age > 0) {
                    break;
                }
                System.out.println("Loi: Tuoi phai lon hon 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Tuoi phai la so nguyen.");
            }
        }

        double gpa = 0;
        while (true) {
            System.out.print("Nhap diem trung binh (0 - 10): ");
            try {
                gpa = Double.parseDouble(scanner.nextLine().trim());
                if (gpa >= 0 && gpa <= 10) {
                    break;
                }
                System.out.println("Loi: Diem trung binh phai trong khoang 0 den 10.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Diem trung binh phai la so.");
            }
        }

        students.add(new Student(name, age, gpa));
        System.out.println("Da them sinh vien thanh cong.");
    }

    private static void displayStudents(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("Danh sach sinh vien dang rong.");
            return;
        }
        System.out.println("--- Danh sach sinh vien ---");
        for (int i = 0; i < students.size(); i++) {
            System.out.print((i + 1) + ". ");
            students.get(i).display();
        }
    }
}