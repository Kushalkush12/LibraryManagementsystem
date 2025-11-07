import java.io.Serializable;
import java.time.LocalDate;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private int memberId;
    private int bookId;
    private String type; // "Issued" or "Returned"
    private LocalDate date;

    public Transaction(int memberId, int bookId, String type) {
        this.memberId = memberId;
        this.bookId = bookId;
        this.type = type;
        this.date = LocalDate.now();
    }

    @Override
    public String toString() {
        return date + " | Member: " + memberId + " | Book: " + bookId + " | " + type;
    }
}
