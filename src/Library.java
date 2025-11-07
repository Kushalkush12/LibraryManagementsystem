import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Library implements LibraryOperations, Serializable {
    private static final long serialVersionUID = 1L;

    private List<Book> books;
    private List<Transaction> transactions;

    // Relative paths from project root; ensure 'data/' exists
    private final String BOOK_FILE = "data/books.txt";
    private final String TRANS_FILE = "data/transactions.txt";

    public Library() {
        books = loadBooks();
        transactions = loadTransactions();

        // Optional: preload some books when file is empty (first run)
        if (books.isEmpty()) {
            books.add(new Book(1, "Java Basics", "James Gosling"));
            books.add(new Book(2, "Clean Code", "Robert C. Martin"));
            saveBooks();
        }
    }

    @Override
    public void addBook(Book book) {
        books.add(book);
        saveBooks();
        System.out.println("✅ Book added: " + book.getTitle());
    }

    @Override
    public void removeBook(int bookId) {
        books.removeIf(b -> b.getId() == bookId);
        saveBooks();
        System.out.println("❌ Book removed (if it existed).");
    }

    @Override
    public Book searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }

    @Override
    public void viewAllBooks() {
        System.out.println("\n📚 Library Books:");
        if (books.isEmpty()) {
            System.out.println("(No books found)");
            return;
        }
        for (Book b : books) System.out.println(b);
    }

    public List<Book> getBooks() { return books; }

    public void saveTransaction(Transaction t) {
        transactions.add(t);
        writeObject(TRANS_FILE, transactions);
    }

    // ---------- Persistence helpers ----------
    private void saveBooks() {
        writeObject(BOOK_FILE, books);
    }

    @SuppressWarnings("unchecked")
    private List<Book> loadBooks() {
        Object obj = readObject(BOOK_FILE);
        return obj == null ? new ArrayList<>() : (List<Book>) obj;
    }

    @SuppressWarnings("unchecked")
    private List<Transaction> loadTransactions() {
        Object obj = readObject(TRANS_FILE);
        return obj == null ? new ArrayList<>() : (List<Transaction>) obj;
    }

    private void writeObject(String path, Object data) {
        // Ensure parent folder exists
        File f = new File(path).getParentFile();
        if (f != null && !f.exists()) f.mkdirs();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(data);
        } catch (IOException e) {
            System.out.println("Error saving file '" + path + "': " + e.getMessage());
        }
    }

    private Object readObject(String path) {
        File file = new File(path);
        if (!file.exists()) return null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return ois.readObject();
        } catch (Exception e) {
            // If reading fails (e.g., corrupted), start fresh
            System.out.println("Warning: could not read '" + path + "'. Starting empty.");
            return null;
        }
    }
}
