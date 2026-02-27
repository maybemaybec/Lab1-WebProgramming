package lab1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {
    @Test
    public void addReaderAndGetReader() {
        Library library = new Library();
        Reader reader = new Reader(1, "Ivan");
        library.addReaderToLibrary(reader);
        Reader found = library.getReader(1);
        assertNotNull(found);
        assertEquals("Ivan", found.getName());
    }

    @Test
    public void removeReaderAlsoFreesBooks() {
        Library library = new Library();
        Reader reader = new Reader(1, "Ivan");
        library.addReaderToLibrary(reader);
        Book book = new Book(10, "Book", "Author");
        book.setReaderId(1);
        library.addBook(book);
        boolean removed = library.removeReader(1);
        assertTrue(removed);
        assertNull(library.getReader(1));
        Book updatedBook = library.getBook(10);
        assertNotNull(updatedBook);
        assertNull(updatedBook.getReaderId());
    }

    @Test
    public void addBookAndGetBook() {
        Library library = new Library();
        Book book = new Book(10, "Title", "Author");
        library.addBook(book);
        Book found = library.getBook(10);
        assertNotNull(found);
        assertEquals("Title", found.getTitle());
    }

    @Test
    public void takeBookSuccess() {
        Library library = new Library();
        Reader reader = new Reader(1, "Ivan");
        library.addReaderToLibrary(reader);
        Book book = new Book(10, "Title", "Author");
        library.addBook(book);
        boolean ok = library.takeBook(1, 10);
        assertTrue(ok);
        Book updated = library.getBook(10);
        assertEquals(1, updated.getReaderId());
    }

    @Test
    public void takeBookFailBookAlreadyTaken() {
        Library library = new Library();
        Reader first = new Reader(1, "Ivan");
        Reader second = new Reader(2, "Petro");
        library.addReaderToLibrary(first);
        library.addReaderToLibrary(second);
        Book book = new Book(10, "Title", "Author");
        library.addBook(book);
        assertTrue(library.takeBook(1, 10));
        boolean ok = library.takeBook(2, 10);
        assertFalse(ok);
        Book updated = library.getBook(10);
        assertEquals(1, updated.getReaderId());
    }

    @Test
    public void takeBookFailLimitReached() {
        Library library = new Library();
        Reader reader = new Reader(1, "Ivan");
        library.addReaderToLibrary(reader);
        for (int i = 0; i < Reader.MAX_BOOKS; i++) {
            Book book = new Book(100 + i, "Title" + i, "Author");
            library.addBook(book);
            assertTrue(library.takeBook(1, 100 + i));
        }
        Book extra = new Book(200, "Extra", "Author");
        library.addBook(extra);
        boolean ok = library.takeBook(1, 200);
        assertFalse(ok);
        Book updated = library.getBook(200);
        assertTrue(updated.isAvailable());
    }

    @Test
    public void returnBookSuccess() {
        Library library = new Library();
        Reader reader = new Reader(1, "Ivan");
        library.addReaderToLibrary(reader);
        Book book = new Book(10, "Title", "Author");
        library.addBook(book);
        assertTrue(library.takeBook(1, 10));
        boolean ok = library.returnBook(1, 10);
        assertTrue(ok);
        Book updated = library.getBook(10);
        assertTrue(updated.isAvailable());
    }

    @Test
    public void returnBookFailWrongReader() {
        Library library = new Library();
        Reader first = new Reader(1, "Ivan");
        Reader second = new Reader(2, "Petro");
        library.addReaderToLibrary(first);
        library.addReaderToLibrary(second);
        Book book = new Book(10, "Title", "Author");
        library.addBook(book);
        assertTrue(library.takeBook(1, 10));
        boolean ok = library.returnBook(2, 10);
        assertFalse(ok);
        Book updated = library.getBook(10);
        assertEquals(1, updated.getReaderId());
    }

    @Test
    public void getCurrentInfoCounts() {
        Library library = new Library();
        Reader reader = new Reader(1, "Ivan");
        library.addReaderToLibrary(reader);
        Book first = new Book(10, "One", "A");
        Book second = new Book(11, "Two", "B");
        library.addBook(first);
        library.addBook(second);
        assertTrue(library.takeBook(1, 10));
        String info = library.getCurrentInfo();
        assertEquals("readers=1;books=2;available=1;borrowed=1", info);
    }
}

