package models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Book entity – maps to the "books" table.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private int bookId;

    @Column(name = "title")
    private String title;

    // ─── Constructors ───────────────────────────────────────────

    public Book() {}

    public Book(String title) {
        this.title = title;
    }

    public Book(int bookId, String title) {
        this.bookId = bookId;
        this.title  = title;
    }

    // ─── Getters & Setters ──────────────────────────────────────

    public int getBookId()                   { return bookId; }
    public void setBookId(int bookId)        { this.bookId = bookId; }

    public String getTitle()                 { return title; }
    public void setTitle(String title)       { this.title = title; }

    // ─── toString ───────────────────────────────────────────────

    @Override
    public String toString() {
        return "bookId=" + bookId + ", title=" + title + "\n";
    }
}