// Клас Book
class Book {

    // Незмінні поля книги
    final String isbn;
    final String title;

    // Конструктор
    Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }
}

// Клас Library
class Library {

    // Загальна кількість книг у всіх бібліотеках
    static int totalBooks = 0;

    // Масив книг бібліотеки
    Book[] collection = new Book[100];

    // Кількість книг у поточній бібліотеці
    int count = 0;

    // Додавання декількох книг через varargs
    void addBooks(Book... newBooks) {

        for (Book book : newBooks) {
            collection[count] = book;
            count++;

            totalBooks++;
        }
    }

    // Виведення книг бібліотеки
    void displayBooks() {

        for (int i = 0; i < count; i++) {
            System.out.println(
                    collection[i].title +
                            " (" + collection[i].isbn + ")"
            );
        }
    }
}

// Controller Class
public class LibrarySystem {

    public static void main(String[] args) {

        // Створення двох бібліотек
        Library library1 = new Library();
        Library library2 = new Library();

        // Створення книг
        Book book1 = new Book("111", "Java Basics");
        Book book2 = new Book("222", "OOP in Java");
        Book book3 = new Book("333", "Data Structures");
        Book book4 = new Book("444", "Algorithms");

        // Додавання книг до першої бібліотеки
        library1.addBooks(book1, book2);

        // Додавання книг до другої бібліотеки
        library2.addBooks(book3, book4);

        // Виведення книг першої бібліотеки
        System.out.println("Бібліотека 1:");
        library1.displayBooks();

        // Виведення книг другої бібліотеки
        System.out.println("\nБібліотека 2:");
        library2.displayBooks();

        // Виведення загальної кількості книг
        System.out.println(
                "\nЗагальна кількість книг: "
                        + Library.totalBooks
        );
    }
}
