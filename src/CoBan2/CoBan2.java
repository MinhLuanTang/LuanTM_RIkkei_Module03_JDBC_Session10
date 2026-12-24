package CoBan2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public void display() {
        System.out.println("Ten sach: " + title + " | Tac gia: " + author + " | Nam XB: " + year);
    }
}

public class CoBan2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Book> books = new HashMap<>();
        int choice = 0;

        while (choice != 4) {
            System.out.println("===== QUAN LY SACH (HASHMAP) =====");
            System.out.println("1. Them sach");
            System.out.println("2. Tim kiem sach theo ten");
            System.out.println("3. Hien thi danh sach sach");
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
                    addBook(scanner, books);
                    break;
                case 2:
                    searchBookByTitle(scanner, books);
                    break;
                case 3:
                    displayBooks(books);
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

    private static void addBook(Scanner scanner, HashMap<String, Book> books) {
        String title;
        while (true) {
            System.out.print("Nhap ten sach: ");
            title = scanner.nextLine().trim();
            if (!title.isEmpty()) {
                break;
            }
            System.out.println("Loi: Ten sach khong duoc de trong.");
        }

        String key = title.toLowerCase();
        if (books.containsKey(key)) {
            System.out.println("Loi: Sach nay da ton tai trong danh sach.");
            return;
        }

        String author;
        while (true) {
            System.out.print("Nhap tac gia: ");
            author = scanner.nextLine().trim();
            if (!author.isEmpty()) {
                break;
            }
            System.out.println("Loi: Tac gia khong duoc de trong.");
        }

        int year = 0;
        while (true) {
            System.out.print("Nhap nam xuat ban: ");
            try {
                year = Integer.parseInt(scanner.nextLine().trim());
                if (year > 0 && year <= 2026) {
                    break;
                }
                System.out.println("Loi: Nam xuat ban khong hop le.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Nam xuat ban phai la so nguyen.");
            }
        }

        books.put(key, new Book(title, author, year));
        System.out.println("Da them sach thanh cong.");
    }

    private static void searchBookByTitle(Scanner scanner, HashMap<String, Book> books) {
        System.out.print("Nhap ten sach can tim: ");
        String keyword = scanner.nextLine().trim().toLowerCase();

        int count = 0;
        System.out.println("--- Ket qua tim kiem ---");
        for (Map.Entry<String, Book> entry : books.entrySet()) {
            Book book = entry.getValue();
            if (book.getTitle().toLowerCase().contains(keyword)) {
                book.display();
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Khong tim thay sach nao phu hop.");
        } else {
            System.out.println("Tong so sach tim thay: " + count);
        }
    }

    private static void displayBooks(HashMap<String, Book> books) {
        if (books.isEmpty()) {
            System.out.println("Danh sach sach dang rong.");
            return;
        }
        System.out.println("--- Danh sach sach ---");
        int index = 1;
        for (Book book : books.values()) {
            System.out.print(index++ + ". ");
            book.display();
        }
    }
}