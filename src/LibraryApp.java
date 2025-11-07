import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        System.out.println("Welcome to the Library Management System!");
        System.out.print("Enter user type (1 = Librarian, 2 = Member): ");

        int choice = safeInt(sc);

        if (choice == 1) {
            Librarian lib = new Librarian(101, "Admin");
            librarianLoop(sc, library, lib);
        } else {
            Member m = new Member(201, "Kushal");
            memberLoop(sc, library, m);
        }
    }

    // ---------- Menus ----------
    private static void librarianLoop(Scanner sc, Library library, Librarian lib) {
        while (true) {
            lib.viewMenu();
            System.out.print("Choose: ");
            int ch = safeInt(sc);
            sc.nextLine(); // clear line

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter title: ");
                    String t = sc.nextLine();
                    System.out.print("Enter author: ");
                    String a = sc.nextLine();
                    int newId = nextBookId(library.getBooks());
                    library.addBook(new Book(newId, t, a));
                }
                case 2 -> {
                    System.out.print("Enter book ID to remove: ");
                    int id = safeInt(sc);
                    library.removeBook(id);
                }
                case 3 -> library.viewAllBooks();
                case 4 -> {
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    Book b = library.searchBook(title);
                    System.out.println(b != null ? b : "Not found.");
                }
                case 5 -> exitApp();
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void memberLoop(Scanner sc, Library library, Member m) {
        while (true) {
            m.viewMenu();
            System.out.print("Choose: ");
            int ch = safeInt(sc);

            switch (ch) {
                case 1 -> library.viewAllBooks();
                case 2 -> {
                    System.out.print("Enter book ID to issue: ");
                    int id = safeInt(sc);
                    if (idValid(id, library.getBooks())) {
                        Book b = findById(library.getBooks(), id);
                        if (!b.isIssued()) {
                            b.setIssued(true);
                            m.getIssuedBooks().add(b);
                            library.saveTransaction(new Transaction(m.userId, b.getId(), "Issued"));
                            System.out.println("✅ Issued: " + b.getTitle());
                        } else {
                            System.out.println("❌ Already issued!");
                        }
                    } else {
                        System.out.println("Invalid ID.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter book ID to return: ");
                    int id = safeInt(sc);
                    if (idValid(id, library.getBooks())) {
                        Book b = findById(library.getBooks(), id);
                        if (b.isIssued() && m.getIssuedBooks().contains(b)) {
                            b.setIssued(false);
                            m.getIssuedBooks().remove(b);
                            library.saveTransaction(new Transaction(m.userId, b.getId(), "Returned"));
                            System.out.println("✅ Returned: " + b.getTitle());
                        } else {
                            System.out.println("❌ Not issued to you!");
                        }
                    } else {
                        System.out.println("Invalid ID.");
                    }
                }
                case 4 -> System.out.println("Your Books: " + m.getIssuedBooks());
                case 5 -> exitApp();
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    // ---------- Helpers ----------
    private static int nextBookId(List<Book> books) {
        int max = 0;
        for (Book b : books) if (b.getId() > max) max = b.getId();
        return max + 1;
    }

    private static Book findById(List<Book> books, int id) {
        for (Book b : books) if (b.getId() == id) return b;
        return null;
    }

    private static boolean idValid(int id, List<Book> books) {
        return findById(books, id) != null;
    }

    private static int safeInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static void exitApp() {
        System.out.println("Goodbye!");
        System.exit(0);
    }
}
