import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Member extends User implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Book> issuedBooks;

    public Member(int id, String name) {
        super(id, name);
        this.issuedBooks = new ArrayList<>();
    }

    public List<Book> getIssuedBooks() { return issuedBooks; }

    @Override
    public void viewMenu() {
        System.out.println("\nMember Menu");
        System.out.println("1. View Available Books");
        System.out.println("2. Issue Book");
        System.out.println("3. Return Book");
        System.out.println("4. View My Books");
        System.out.println("5. Exit");
    }

    @Override
    public String toString() {
        return userId + " - " + name;
    }
}
