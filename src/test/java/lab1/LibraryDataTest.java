package lab1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class LibraryDataTest {
    @Test
    public void exportAndImportRoundTrip() throws IOException {
        Library library = new Library();
        lab1.Reader reader = new lab1.Reader(1, "Ivan");
        library.addReaderToLibrary(reader);
        Book first = new Book(10, "Z book", "A");
        Book second = new Book(11, "A book", "B");
        second.setReaderId(1);
        library.addBook(first);
        library.addBook(second);
        LibraryData data = new LibraryData();
        StringWriter stringWriter = new StringWriter();
        data.writeLibrary(library, stringWriter);
        String content = stringWriter.toString();
        java.io.Reader stringReader = new StringReader(content);
        Library imported = data.readLibrary(stringReader);
        assertEquals(library.getReaders().size(), imported.getReaders().size());
        assertEquals(library.getBooks().size(), imported.getBooks().size());
    }

    @Test
    public void exportUsesSortedBooksWithMockLibrary() throws IOException {
        Library library = mock(Library.class);
        Book first = new Book(10, "Z book", "A");
        Book second = new Book(11, "A book", "B");
        List<lab1.Reader> readers = Collections.emptyList();
        List<Book> books = Arrays.asList(first, second);
        when(library.getReaders()).thenReturn(readers);
        when(library.getBooks()).thenReturn(books);
        LibraryData data = new LibraryData();
        StringWriter writer = new StringWriter();
        data.writeLibrary(library, writer);
        String result = writer.toString();
        int indexReaders = result.indexOf("READERS");
        int indexBooks = result.indexOf("BOOKS");
        int indexA = result.indexOf("A book");
        int indexZ = result.indexOf("Z book");
        assertTrue(indexReaders >= 0);
        assertTrue(indexBooks > indexReaders);
        assertTrue(indexA > indexBooks);
        assertTrue(indexZ > indexA);
    }
}

