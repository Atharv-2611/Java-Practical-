import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Author: " + author;
    }
}

public class Exp10_LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        HashMap<Integer, Book> bookMap = new HashMap<>();

        int choice = 0;

        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        if (bookMap.containsKey(id)) {
                            System.out.println("Book ID already exists.");
                            break;
                        }

                        System.out.print("Enter title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter author: ");
                        String author = sc.nextLine();

                        Book newBook = new Book(id, title, author);
                        books.add(newBook);
                        bookMap.put(id, newBook);

                        System.out.println("Book added successfully.");
                        break;

                    case 2:
                        System.out.print("Enter book ID to delete: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        Book removed = bookMap.remove(id);
                        if (removed != null) {
                            books.remove(removed);
                            System.out.println("Book deleted successfully.");
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter book ID to search: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        if (bookMap.containsKey(id)) {
                            System.out.println("Found -> " + bookMap.get(id));
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter book ID to update: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        if (bookMap.containsKey(id)) {
                            Book book = bookMap.get(id);

                            System.out.print("Enter new title: ");
                            book.title = sc.nextLine();

                            System.out.print("Enter new author: ");
                            book.author = sc.nextLine();

                            System.out.println("Book updated successfully.");
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    case 5:
                        if (books.isEmpty()) {
                            System.out.println("Library is empty.");
                        } else {
                            System.out.println("--- Book Records ---");
                            for (Book book : books) {
                                System.out.println(book);
                            }
                        }
                        break;

                    case 6:
                        System.out.println("Exiting Library Management System.");
                        break;

                    default:
                        System.out.println("Invalid choice! Please select 1 to 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter valid integer values.");
                sc.nextLine();
            }
        } while (choice != 6);

        sc.close();
    }
}
