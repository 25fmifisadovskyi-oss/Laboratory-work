// Завдання 1. Порожній клас
class VoidContainer {
}

// Завдання 3. Поле String без ініціалізації
class StringHolder {
    String text;
}

// Завдання 4. Локальна змінна та поле класу
class VariableTest {
    int x = 10;

    void showX() {
        int x = 20;
        System.out.println("Локальна змінна x = " + x);
    }
}

// Завдання 5. Статична змінна
class Counter {
    static int count = 0;

    void increment() {
        count++;
    }
}

// Завдання 6. Константа final
class Circle {
    final double PI = 3.14;

    void test() {
        // PI = 3.14159;
        // Помилка: cannot assign a value to final variable PI
    }
}

// Завдання 7. Клас Student
class Student {
    String name;
}

// Завдання 8. Значення за замовчуванням
class PrimitiveDefaults {
    int number;
    boolean flag;
    double value;
}

// Завдання 9. Метод square()
class MathHelper {
    int square(int n) {
        return n * n;
    }
}

// Завдання 10. Багаторядковий рядок
class User {
    String name = "Ігор";
    String phone = "+380991234567";
    String email = "ihor@example.com";

    void printBusinessCard() {
        System.out.println(
                "Business Card\n" +
                        "Name:\t" + name + "\n" +
                        "Phone:\t" + phone + "\n" +
                        "Email:\t" + email
        );
    }
}

public class OOPDrills {

    public static void main(String[] args) {

        // Завдання 1
        VoidContainer vc = new VoidContainer();
        System.out.println("Об'єкт VoidContainer створено.");

        // Завдання 2
        /*
        class public {}
        class true {}

        Помилка компіляції:
        <identifier> expected

        Причина:
        public і true є зарезервованими словами Java.
        */

        // Завдання 3
        StringHolder sh = new StringHolder();
        System.out.println("Значення String: " + sh.text);

        // Завдання 4
        VariableTest vt = new VariableTest();
        vt.showX();

        // Завдання 5
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        c1.increment();
        c2.increment();
        c3.increment();

        System.out.println("count = " + c1.count);

        // Завдання 6
        Circle circle = new Circle();
        circle.test();

        // Завдання 7
        /*
        Student s;
        System.out.println(s.name);

        Помилка:
        variable s might not have been initialized
        */

        // Завдання 8
        PrimitiveDefaults pd = new PrimitiveDefaults();

        System.out.println("int = " + pd.number);
        System.out.println("boolean = " + pd.flag);
        System.out.println("double = " + pd.value);

        // Завдання 9
        MathHelper mh = new MathHelper();
        System.out.println("square(5) = " + mh.square(5));

        // Завдання 10
        User user = new User();
        user.printBusinessCard();
    }
}
