package module2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

class Student implements CreatableFromString {
    public final String firstName;
    public final String lastName;
    private final ArrayList<Book> books;

    Student(String firstName, String lastName, List<Book> books) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.books = new ArrayList<>(books != null ? books : List.of());
    }

    public static Student fromString(String input) {
        if (Objects.requireNonNull(input).trim().isEmpty()) {
            throw new IllegalArgumentException("Строка не может быть пустой");
        }
        var parts = input.split(" ");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Неверный формат строки. Ожидается: имя фамилия");
        }
        var firstName = parts[0].trim();
        var lastName = parts[1].trim();
        if (firstName.isEmpty() || lastName.isEmpty()) {
            throw new IllegalArgumentException("Имя и/или фамилия не могут быть пустыми");
        }
        return new Student(firstName, lastName, null);
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addBooks(List<Book> books) {
        this.books.addAll(Objects.requireNonNull(books));
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    @Override
    public String toString() {
        return String.format(firstName + " " + lastName + " (" + books.size() + "книг)");
    }
}
