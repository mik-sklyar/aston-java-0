package module2;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import static java.lang.System.out;

class _AppModule2 {
    static final String FILEPATH = "src/main/resources/students.txt";

    private static List<Student> loadStudentsFromFile(String filename) {
        final String BOOK_PREFIX = "-";
        final int MINIMUM_BOOKS_COUNT = 5;

        List<Student> students = new ArrayList<>();

        try (var scanner = new Scanner(new File(filename))) {
            List<Book> books = null;
            String studentLine = null;

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();

                if (line.isEmpty() || !scanner.hasNextLine()) {
                    if (studentLine == null) {
                        continue;
                    }
                    if (books == null || books.size() < MINIMUM_BOOKS_COUNT) {
                        throw new Exception("Книг слишком мало для " + studentLine);
                    }
                    var student = Student.fromString(studentLine);
                    student.addBooks(books);
                    students.add(student);

                    studentLine = null;
                    books = null;
                }

                if (line.startsWith(BOOK_PREFIX)) {
                    var book = Book.fromString(line.substring(1));
                    if (books == null) books = new ArrayList<>();
                    books.add(book);
                } else {
                    studentLine = line;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }

    public static void main(String[] args) {
        try {
            List<Student> students = loadStudentsFromFile(FILEPATH);
            students.forEach(out::println); // список студентов
            out.println();

            students.stream().map(Student::getBooks) // книги каждого студента
                    .flatMap(List::stream).distinct() // уникальные книги одним списком
                    .sorted(Comparator.comparingInt(Book::getPages)) // сортировка по страницам
                    .filter(book -> book.getYear() > 2000) // новее 2000г
                    .limit(3) // первые 3 книги
                    .map(Book::getYear) // только годы
                    .findFirst() // взяли первое
                    .ifPresentOrElse(
                            value -> out.println("Первая книга в оставшемся списке датируется " + value + " годом"),
                            () -> out.println("Навертели-накрутили так, шта ни одной книги не осталось")
                    );

        } catch (Exception e) {
            out.println(e.getLocalizedMessage());
        }
    }
}
