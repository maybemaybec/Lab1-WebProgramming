package lab1;

import java.util.List;
import java.util.Scanner;

public class Main {
    private Library library = new Library();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Введіть номер дії: ");
            switch (choice) {
                case 1:
                    addReader();
                    break;
                case 2:
                    listReaders();
                    break;
                case 3:
                    updateReader();
                    break;
                case 4:
                    removeReader();
                    break;
                case 5:
                    addBook();
                    break;
                case 6:
                    listBooks();
                    break;
                case 7:
                    updateBook();
                    break;
                case 8:
                    removeBook();
                    break;
                case 9:
                    takeBook();
                    break;
                case 10:
                    returnBook();
                    break;
                case 11:
                    showInfo();
                    break;
                case 0:
                    System.out.println("Завершення роботи.");
                    running = false;
                    break;
                default:
                    System.out.println("Невірний вибір, спробуйте ще раз.");
                    break;
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("Меню бібліотеки");
        System.out.println("1. Додати читача");
        System.out.println("2. Показати всіх читачів");
        System.out.println("3. Змінити дані читача");
        System.out.println("4. Видалити читача");
        System.out.println("5. Додати книгу");
        System.out.println("6. Показати всі книги");
        System.out.println("7. Змінити дані книги");
        System.out.println("8. Видалити книгу");
        System.out.println("9. Взяти книгу");
        System.out.println("10. Повернути книгу");
        System.out.println("11. Вивести актуальну інформацію");
        System.out.println("0. Вихід");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть ціле число.");
            }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private void addReader() {
        int id = readInt("Введіть id читача: ");
        String name = readLine("Введіть ім'я читача: ");
        Reader existing = library.getReader(id);
        if (existing != null) {
            System.out.println("Читач з таким id вже існує.");
            return;
        }
        Reader reader = new Reader(id, name);
        library.addReaderToLibrary(reader);
        System.out.println("Читача додано.");
    }

    private void listReaders() {
        List<Reader> readers = library.getReaders();
        if (readers.isEmpty()) {
            System.out.println("Читачів немає.");
            return;
        }
        System.out.println("Список читачів:");
        for (Reader r : readers) {
            System.out.println("id=" + r.getId() + ", ім'я=" + r.getName());
        }
    }

    private void updateReader() {
        int id = readInt("Введіть id читача для зміни: ");
        Reader existing = library.getReader(id);
        if (existing == null) {
            System.out.println("Читача з таким id не знайдено.");
            return;
        }
        String name = readLine("Введіть нове ім'я читача: ");
        Reader updated = new Reader(id, name);
        boolean ok = library.updateReader(updated);
        if (ok) {
            System.out.println("Дані читача змінено.");
        } else {
            System.out.println("Не вдалося змінити дані читача.");
        }
    }

    private void removeReader() {
        int id = readInt("Введіть id читача для видалення: ");
        boolean ok = library.removeReader(id);
        if (ok) {
            System.out.println("Читача видалено.");
        } else {
            System.out.println("Читача з таким id не знайдено.");
        }
    }

    private void addBook() {
        int id = readInt("Введіть id книги: ");
        String title = readLine("Введіть назву книги: ");
        String author = readLine("Введіть автора книги: ");
        Book existing = library.getBook(id);
        if (existing != null) {
            System.out.println("Книга з таким id вже існує.");
            return;
        }
        Book book = new Book(id, title, author);
        library.addBook(book);
        System.out.println("Книгу додано.");
    }

    private void listBooks() {
        List<Book> books = library.getBooks();
        if (books.isEmpty()) {
            System.out.println("Книг немає.");
            return;
        }
        System.out.println("Список книг:");
        for (Book b : books) {
            String status;
            if (b.isAvailable()) {
                status = "доступна";
            } else {
                status = "у читача id=" + b.getReaderId();
            }
            System.out.println("id=" + b.getId() + ", назва=" + b.getTitle() + ", автор=" + b.getAuthor() + ", стан=" + status);
        }
    }

    private void updateBook() {
        int id = readInt("Введіть id книги для зміни: ");
        Book existing = library.getBook(id);
        if (existing == null) {
            System.out.println("Книгу з таким id не знайдено.");
            return;
        }
        String title = readLine("Введіть нову назву книги: ");
        String author = readLine("Введіть нового автора книги: ");
        Book updated = new Book(id, title, author);
        boolean ok = library.updateBook(updated);
        if (ok) {
            System.out.println("Дані книги змінено.");
        } else {
            System.out.println("Не вдалося змінити дані книги.");
        }
    }

    private void removeBook() {
        int id = readInt("Введіть id книги для видалення: ");
        boolean ok = library.removeBook(id);
        if (ok) {
            System.out.println("Книгу видалено.");
        } else {
            System.out.println("Книгу з таким id не знайдено.");
        }
    }

    private void takeBook() {
        int readerId = readInt("Введіть id читача: ");
        int bookId = readInt("Введіть id книги: ");
        boolean ok = library.takeBook(readerId, bookId);
        if (ok) {
            System.out.println("Книгу видано читачу.");
        } else {
            System.out.println("Не вдалося видати книгу. Перевірте дані або обмеження.");
        }
    }

    private void returnBook() {
        int readerId = readInt("Введіть id читача: ");
        int bookId = readInt("Введіть id книги: ");
        boolean ok = library.returnBook(readerId, bookId);
        if (ok) {
            System.out.println("Книгу повернуто до бібліотеки.");
        } else {
            System.out.println("Не вдалося повернути книгу. Перевірте дані.");
        }
    }

    private void showInfo() {
        List<Book> books = library.getBooks();
        List<Reader> readers = library.getReaders();
        int totalBooks = books.size();
        int available = 0;
        for (Book b : books) {
            if (b.isAvailable()) {
                available++;
            }
        }
        int borrowed = totalBooks - available;
        System.out.println("Кількість читачів: " + readers.size());
        System.out.println("Кількість книг: " + totalBooks);
        System.out.println("Доступні книги: " + available);
        System.out.println("Видані книги: " + borrowed);
    }
}

