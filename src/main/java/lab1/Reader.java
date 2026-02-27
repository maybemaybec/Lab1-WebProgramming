package lab1;

import java.util.Objects;

public class Reader {
    private int id;
    private String name;

    public static final int MAX_BOOKS = 5;

    public Reader() {
    }

    public Reader(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMaxBooks() {
        return MAX_BOOKS;
    }

    public boolean canBorrowMore(int currentCount) {
        return currentCount < getMaxBooks();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reader reader = (Reader) o;
        return id == reader.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
