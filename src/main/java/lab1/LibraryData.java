package lab1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LibraryData {
    public void exportToFile(Library library, File file) throws IOException {
        try (Writer writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writeLibrary(library, writer);
        }
    }

    public Library importFromFile(File file) throws IOException {
        try (Reader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            return readLibrary(reader);
        }
    }

    void writeLibrary(Library library, Writer writer) throws IOException {
        writer.write("READERS");
        writer.write("\n");
        for (lab1.Reader r : library.getReaders()) {
            writer.write(Integer.toString(r.getId()));
            writer.write(";");
            writer.write(r.getName() != null ? r.getName() : "");
            writer.write("\n");
        }
        writer.write("BOOKS");
        writer.write("\n");
        List<Book> sortedBooks = new ArrayList<>(library.getBooks());
        sortedBooks.sort(Comparator.comparing(Book::getTitle, Comparator.nullsFirst(String::compareToIgnoreCase)));
        for (Book b : sortedBooks) {
            writer.write(Integer.toString(b.getId()));
            writer.write(";");
            writer.write(b.getTitle() != null ? b.getTitle() : "");
            writer.write(";");
            writer.write(b.getAuthor() != null ? b.getAuthor() : "");
            writer.write(";");
            writer.write(b.getReaderId() != null ? Integer.toString(b.getReaderId()) : "");
            writer.write("\n");
        }
    }

    Library readLibrary(Reader reader) throws IOException {
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader);
        String line = bufferedReader.readLine();
        Library library = new Library();
        if (line == null || !"READERS".equals(line)) {
            return library;
        }
        while ((line = bufferedReader.readLine()) != null) {
            if ("BOOKS".equals(line)) {
                break;
            }
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(";", -1);
            if (parts.length < 2) {
                continue;
            }
            try {
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                lab1.Reader r = new lab1.Reader(id, name);
                library.addReader(r);
            } catch (NumberFormatException ignored) {
            }
        }
        if (line == null) {
            return library;
        }
        while ((line = bufferedReader.readLine()) != null) {
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(";", -1);
            if (parts.length < 3) {
                continue;
            }
            try {
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String author = parts[2];
                Book book = new Book(id, title, author);
                if (parts.length > 3 && !parts[3].isEmpty()) {
                    try {
                        int readerId = Integer.parseInt(parts[3]);
                        book.setReaderId(readerId);
                    } catch (NumberFormatException ignored) {
                    }
                }
                library.addBook(book);
            } catch (NumberFormatException ignored) {
            }
        }
        return library;
    }
}

