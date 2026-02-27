package lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books != null ? books : new ArrayList<>();
    }

    public List<Reader> getReaders() {
        return readers;
    }

    public void setReaders(List<Reader> readers) {
        this.readers = readers != null ? readers : new ArrayList<>();
    }

    public void addReader(Reader reader) {
        if (reader != null && getReader(reader.getId()) == null) {
            readers.add(reader);
        }
    }

    public void addReaderToLibrary(Reader reader) {
        addReader(reader);
    }

    public boolean removeReader(int id) {
        Reader r = getReader(id);
        if (r == null) return false;
        readers.remove(r);
        for (Book b : books) {
            if (Objects.equals(b.getReaderId(), id)) {
                b.setReaderId(null);
            }
        }
        return true;
    }

    public Reader getReader(int id) {
        for (Reader r : readers) {
            if (r.getId() == id) return r;
        }
        return null;
    }

    public boolean updateReader(Reader reader) {
        if (reader == null) return false;
        Reader r = getReader(reader.getId());
        if (r == null) return false;
        r.setName(reader.getName());
        return true;
    }

    public void addBook(Book book) {
        if (book != null && getBook(book.getId()) == null) {
            books.add(book);
        }
    }

    public boolean removeBook(int id) {
        Book b = getBook(id);
        if (b == null) return false;
        books.remove(b);
        return true;
    }

    public Book getBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    public boolean updateBook(Book book) {
        if (book == null) return false;
        Book b = getBook(book.getId());
        if (b == null) return false;
        b.setTitle(book.getTitle());
        b.setAuthor(book.getAuthor());
        return true;
    }

    public int countBooksBorrowedBy(int readerId) {
        int count = 0;
        for (Book b : books) {
            if (Objects.equals(b.getReaderId(), readerId)) count++;
        }
        return count;
    }

    public boolean takeBook(int readerId, int bookId) {
        Reader reader = getReader(readerId);
        Book book = getBook(bookId);
        if (reader == null || book == null) return false;
        if (!book.isAvailable()) return false;
        if (!reader.canBorrowMore(countBooksBorrowedBy(readerId))) return false;
        book.setReaderId(readerId);
        return true;
    }

    public boolean returnBook(int readerId, int bookId) {
        Book book = getBook(bookId);
        if (book == null) return false;
        if (!Objects.equals(book.getReaderId(), readerId)) return false;
        book.setReaderId(null);
        return true;
    }

    public String getCurrentInfo() {
        int totalBooks = books.size();
        int available = 0;
        for (Book b : books) {
            if (b.isAvailable()) available++;
        }
        return String.format("readers=%d;books=%d;available=%d;borrowed=%d",
            readers.size(), totalBooks, available, totalBooks - available);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Library library = (Library) o;
        return Objects.equals(books, library.books) && Objects.equals(readers, library.readers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(books, readers);
    }
}
