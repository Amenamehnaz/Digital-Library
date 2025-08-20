import java.util.*;

class Book {
    String title;
    boolean issued;

    Book(String title) {
        this.title = title;
        this.issued = false;
    }
}

class DigitalLibrary {
    List<Book> books = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public DigitalLibrary() {
        books.add(new Book("Java Basics"));
        books.add(new Book("Python for All"));
        books.add(new Book("Web Development"));
    }

    public void menu() {
        while (true) {
            System.out.println("\n1. View Books\n2. Search Book\n3. Issue Book\n4. Return Book\n5. Exit");
            System.out.print("Choose option: ");
            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1:
                    viewBooks();
                    break;
                case 2:
                    searchBook();
                    break;
                case 3:
                    issueBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public void viewBooks() {
        System.out.println("Available Books:");
        for (Book b : books) {
            System.out.println("- " + b.title + (b.issued ? " (Issued)" : ""));
        }
    }

    public void searchBook() {
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                System.out.println("Found: " + b.title + (b.issued ? " (Issued)" : ""));
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void issueBook() {
        System.out.print("Enter title to issue: ");
        String title = sc.nextLine();
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title) && !b.issued) {
                b.issued = true;
                System.out.println("Book issued.");
                return;
            }
        }
        System.out.println("Book not available or already issued.");
    }

    public void returnBook() {
        System.out.print("Enter title to return: ");
        String title = sc.nextLine();
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title) && b.issued) {
                b.issued = false;
                System.out.println("Book returned.");
                return;
            }
        }
        System.out.println("Invalid return request.");
    }
}

public class Task5_DigitalLibraryMain {
    public static void main(String[] args) {
        DigitalLibrary dl = new DigitalLibrary();
        dl.menu();
    }
}
