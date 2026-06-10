
// Task 1. University Counter
class Student {

    String name;
    int id;

    // Лічильник усіх студентів
    static int studentCount = 0;

    Student(String name) {
        this.name = name;

        studentCount++;
        this.id = studentCount;
    }
}

// Task 2. Bank Account
class BankAccount {

    double balance;
    final String accountNumber;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Поповнення рахунку
    void deposit(double amount) {

        if (amount < 0) {
            return;
        }

        balance += amount;
    }

    // Зняття коштів
    void withdraw(double amount) {

        if (amount > balance) {
            System.out.println("Insufficient funds");
            return;
        }

        balance -= amount;
    }
}

// Task 3. Memory Lab
class PassByValueTest {

    // Спроба поміняти місцями два числа
    void swap(int a, int b) {

        int temp = a;
        a = b;
        b = temp;
    }

    // Зміна поля об'єкта
    void changeName(Student s) {
        s.name = "Changed";
    }

    // Спроба замінити об'єкт
    void replaceStudent(Student s) {
        s = new Student("New Person");
    }
}

public class ComplexTasks {

    public static void main(String[] args) {

        // =========================
        // Task 1. University Counter
        // =========================

        Student lastStudent = null;

        for (int i = 1; i <= 5; i++) {
            lastStudent = new Student("Student " + i);
        }

        System.out.println("ID останнього студента: "
                + lastStudent.id);

        // =========================
        // Task 2. Bank Account
        // =========================

        BankAccount account =
                new BankAccount("UA123456", 1000);

        account.deposit(500);
        account.withdraw(300);
        account.withdraw(2000);

        System.out.println("Баланс: "
                + account.balance);

        /*
        account.accountNumber = "UA999999";

        Помилка:
        cannot assign a value to final variable accountNumber

        Причина:
        final-поле не можна змінювати після створення об'єкта.
        */

        // =========================
        // Task 3. Memory Lab
        // =========================

        PassByValueTest test =
                new PassByValueTest();

        int x = 10;
        int y = 20;

        System.out.println("До swap:");
        System.out.println("x = " + x + ", y = " + y);

        test.swap(x, y);

        System.out.println("Після swap:");
        System.out.println("x = " + x + ", y = " + y);

        Student student =
                new Student("Original");

        System.out.println("\nДо changeName:");
        System.out.println(student.name);

        test.changeName(student);

        System.out.println("Після changeName:");
        System.out.println(student.name);

        System.out.println("\nДо replaceStudent:");
        System.out.println(student.name);

        test.replaceStudent(student);

        System.out.println("Після replaceStudent:");
        System.out.println(student.name);

        /*
        Висновок:

        Метод changeName() спрацював,
        тому що він змінив поле існуючого об'єкта.

        Метод replaceStudent() не змінив
        початковий об'єкт, тому що в Java
        посилання передаються за значенням.

        Метод swap() не спрацював,
        тому що примітивні типи також
        передаються за значенням.
        */
    }
}

