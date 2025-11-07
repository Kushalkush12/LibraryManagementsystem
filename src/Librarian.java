public class Librarian extends User {
    public Librarian(int id, String name) {
        super(id, name);
    }

    @Override
    public void viewMenu() {
        System.out.println("\nLibrarian Menu");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. View All Books");
        System.out.println("4. Search Book");
        System.out.println("5. Exit");
    }
}
