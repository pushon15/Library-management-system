import java.util.ArrayList;
import java.util.Scanner;

// Book class
class Book {
    private int id;
    private String name;
    private String author;

    public Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }
}

// Main class
public class LibrarySystem {

    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Library System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Show All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            // ADD BOOK
            if (choice == 1) {
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                // Duplicate ID check
                boolean exists = false;
                for (Book b : books) {
                    if (b.getId() == id) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println(" Book ID already exists!");
                } else {
                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, name, author));
                    System.out.println(" Book Added Successfully!");
                }
            }

            // SHOW BOOKS
            else if (choice == 2) {
                if (books.isEmpty()) {
                    System.out.println(" No books available!");
                } else {
                    System.out.println("\n--- Book List ---");
                    for (Book b : books) {
                        System.out.println("ID: " + b.getId()
                                + ", Name: " + b.getName()
                                + ", Author: " + b.getAuthor());
                    }
                }
            }

            // SEARCH BOOK
            else if (choice == 3) {
                System.out.print("Enter Book ID to search: ");
                int searchId = sc.nextInt();

                boolean found = false;

                for (Book b : books) {
                    if (b.getId() == searchId) {
                        System.out.println(" Book Found!");
                        System.out.println("ID: " + b.getId());
                        System.out.println("Name: " + b.getName());
                        System.out.println("Author: " + b.getAuthor());
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println(" Book not found!");
                }
            }

            // EXIT
            else if (choice == 4) {
                System.out.println(" Exiting Library System...");
                break;
            }

            // INVALID INPUT
            else {
                System.out.println("❌ Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}