package module2;

import java.util.Objects;

public class Book {
    // Поля класса
    final private String title;
    final private String author;
    final private int year;
    final private int pages;

    public Book(String title, String author, int year, int pages) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.pages = pages;
    }

    public static Book fromString(String input) {

        if (Objects.requireNonNull(input).trim().isEmpty()) {
            throw new IllegalArgumentException("Строка не может быть пустой");
        }
        var parts = input.split(",");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Неверный формат строки. Ожидается: название, автор, год");
        }

        var title = parts[0].trim();
        var author = parts[1].trim();
        int year = Integer.parseInt(parts[2].trim());
        int pages = Integer.parseInt(parts[3].trim());

        return new Book(title, author, year, pages);
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return String.format("«%s» (%s, %d)", title, author, year);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Book other = (Book) obj;
        return title.equals(other.title) &&
                author.equals(other.author) &&
                year == other.year &&
                pages == other.pages;
    }
}
