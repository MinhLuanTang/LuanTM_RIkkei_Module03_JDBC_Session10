package CoBan4;
import java.util.ArrayList;
import java.util.Scanner;

interface Manage<T> {
    void add(T item);
    void update(int index, T item);
    void delete(int index);
    void display();
}

class Student {
    private String name;
    private boolean present;

    public Student(String name, boolean present) {
        this.name = name;
        this.present = present;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    @Override
    public String toString() {
        String status = present ? "Co mat" : "Vang";
        return name + " (" + status + ")";
    }
}

class AttendanceManager implements Manage<Student> {
    private final ArrayList<Student> students = new ArrayList<>();

    @Override
    public void add(Student item) {
        students.add(item);
        System.out.println("Da them sinh vien vao danh sach diem danh.");
    }

    @Override
    public void update(int index, Student item) {
        if (index < 0 || index >= students.size()) {
            throw new IndexOutOfBoundsException("Vi tri khong hop le: " + index);
        }
        students.set(index, item);
        System.out.println("Da cap nhat thong tin diem danh.");
    }

    @Override
    public void delete(int index) {
        if (index < 0 || index >= students.size()) {
            throw new IndexOutOfBoundsException("Vi tri khong hop le: " + index);
        }
        students.remove(index);
        System.out.println("Da xoa sinh vien khoi danh sach.");
    }

    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sach diem danh dang rong.");
            return;
        }
        System.out.println("--- Danh sach diem danh ---");
        for (int i = 0; i < students.size(); i++) {
            System.out.println(i + ". " + students.get(i));
        }
    }

    public int size() {
        return students.size();
    }
}

public class CoBan4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AttendanceManager manager = new AttendanceManager();
        int choice = 0;

        while (choice != 5) {
            System.out.println("===== QUAN LY DIEM DANH =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Sua thong tin sinh vien");
            System.out.println("3. Xoa sinh vien");
            System.out.println("4. Hien thi danh sach sinh vien");
            System.out.println("5. Thoat");
            System.out.print("Lua chon cua ban: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen tu 1 den 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    Student newStudent = readStudent(scanner);
                    if (newStudent != null) {
                        manager.add(newStudent);
                    }
                    break;

                case 2:
                    if (manager.size() == 0) {
                        System.out.println("Danh sach rong, khong co gi de sua.");
                        break;
                    }
                    manager.display();
                    try {
                        System.out.print("Nhap chi so (index) can sua: ");
                        int index = Integer.parseInt(scanner.nextLine().trim());
                        Student updated = readStudent(scanner);
                        if (updated != null) {
                            manager.update(index, updated);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Loi: Chi so phai la so nguyen.");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;

                case 3:
                    if (manager.size() == 0) {
                        System.out.println("Danh sach rong, khong co gi de xoa.");
                        break;
                    }
                    manager.display();
                    try {
                        System.out.print("Nhap chi so (index) can xoa: ");
                        int index = Integer.parseInt(scanner.nextLine().trim());
                        manager.delete(index);
                    } catch (NumberFormatException e) {
                        System.out.println("Loi: Chi so phai la so nguyen.");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;

                case 4:
                    manager.display();
                    break;

                case 5:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le.");
                    break;
            }
        }

        scanner.close();
    }

    private static Student readStudent(Scanner scanner) {
        System.out.print("Nhap ten sinh vien: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Loi: Ten sinh vien khong duoc de trong.");
            return null;
        }

        System.out.print("Co mat khong? (1: Co mat, 0: Vang): ");
        String statusInput = scanner.nextLine().trim();
        if ("1".equals(statusInput)) {
            return new Student(name, true);
        }
        if ("0".equals(statusInput)) {
            return new Student(name, false);
        }
        System.out.println("Loi: Chi nhap 1 (Co mat) hoac 0 (Vang).");
        return null;
    }
}