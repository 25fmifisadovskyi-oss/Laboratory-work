// Task 1. Клас Product
class Product {

    // Поля об'єкта
    String name;
    double price;
    final int id;

    // Статична змінна для підрахунку створених товарів
    static int totalProductsCreated = 0;

    // Конструктор
    Product(String name, double price) {
        totalProductsCreated++;
        this.id = totalProductsCreated;
        this.name = name;
        this.price = price;
    }

    // Метод виведення інформації
    void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Назва: " + name);
        System.out.println("Ціна: " + price);
        System.out.println();
    }
}

// Task 2. Логіка програми
public class Main {

    public static void main(String[] args) {

        // Створення трьох товарів
        Product laptop = new Product("Laptop", 25000);
        Product mouse = new Product("Mouse", 500);
        Product keyboard = new Product("Keyboard", 1200);

        // Виведення інформації про товари
        laptop.displayInfo();
        mouse.displayInfo();
        keyboard.displayInfo();

        // Виведення загальної кількості створених товарів
        System.out.println("Загальна кількість товарів: "
                + Product.totalProductsCreated);

        // Shadowing Challenge
        double price = 30000;

        // Змінюємо ціну об'єкта Laptop
        laptop.price = 28000;

        System.out.println("Локальна змінна price = " + price);
        System.out.println("Ціна ноутбука = " + laptop.price);
    }
}