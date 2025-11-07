public interface LibraryOperations {
    void addBook(Book book);
    void removeBook(int bookId);
    Book searchBook(String title);
    void viewAllBooks();
}
