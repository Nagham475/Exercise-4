package models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "borrow")
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "borrow_id")
    private int borrowId;

    @Column(name = "student_id")
    private int studentId;

    @Column(name = "book_id")
    private int bookId;

    @Column(name = "borrow_date")
    private String borrowDate;

    @Column(name = "return_date")
    private String returnDate;

    @Column(name = "status")
    private boolean status;

    // ─── Constructors ───────────────────────────────────────────

    public Borrow() {}

    /** Used when adding a new borrow (no id yet, no return date, status = false) */
    public Borrow(int studentId, int bookId, String borrowDate) {
        this.studentId  = studentId;
        this.bookId     = bookId;
        this.borrowDate = borrowDate;
    }

    /** Full constructor – used when loading from DB */
    public Borrow(int borrowId, int studentId, int bookId,
                  String borrowDate, String returnDate, boolean status) {
        this.borrowId   = borrowId;
        this.studentId  = studentId;
        this.bookId     = bookId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status     = status;
    }

    // ─── Getters & Setters ──────────────────────────────────────

    public int getBorrowId()                      { return borrowId; }
    public void setBorrowId(int borrowId)         { this.borrowId = borrowId; }

    public int getStudentId()                     { return studentId; }
    public void setStudentId(int studentId)       { this.studentId = studentId; }

    public int getBookId()                        { return bookId; }
    public void setBookId(int bookId)             { this.bookId = bookId; }

    public String getBorrowDate()                 { return borrowDate; }
    public void setBorrowDate(String borrowDate)  { this.borrowDate = borrowDate; }

    public String getReturnDate()                 { return returnDate; }
    public void setReturnDate(String returnDate)  { this.returnDate = returnDate; }

    public boolean getStatus()                    { return status; }
    public void setStatus(boolean status)         { this.status = status; }

    // ─── toString ───────────────────────────────────────────────

    @Override
    public String toString() {
        return "borrowId="    + borrowId   +
               ", studentId=" + studentId  +
               ", bookId="    + bookId     +
               ", borrowDate="+ borrowDate +
               ", returnDate="+ returnDate +
               ", status="    + status     + "\n";
    }
}