public class SyntaxDrills {
    public static void main(String[] args) {

        System.out.println("\n=== Завдання 1: Перевірка ідентифікаторів ===");
        int age = 18;
        int studentCount = 25;
        int _number = 100;

        // Неправильні ідентифікатори:
        // int 2age = 18; // починається з цифри
        // int student-count = 25; // містить дефіс
        // int class = 100; // зарезервоване слово Java


        System.out.println("\n=== Завдання 2: Чутливість до регістру ===");
        int score = 10;
        int Score = 20;
        int SCORE = 30;

        System.out.println("score = " + score);
        System.out.println("Score = " + Score);
        System.out.println("SCORE = " + SCORE);


        System.out.println("\n=== Завдання 3: Константа ===");
        final int MAX_VALUE = 100;
        System.out.println("MAX_VALUE = " + MAX_VALUE);

        // MAX_VALUE = 200; // Помилка: не можна змінювати final змінну


        System.out.println("\n=== Завдання 4: Суфікс float ===");
        // float f = 10.5; // Помилка, число 10.5 за замовчуванням має тип double
        float f = 10.5f;

        System.out.println("Значення float = " + f);


        System.out.println("\n=== Завдання 5: String та char ===");
        char c = 'A';
        String s = "A";

        System.out.println("char = " + c);
        System.out.println("String = " + s);

        // c = "A"; // Помилка
        // s = 'A'; // Помилка


        System.out.println("\n=== Завдання 6: Цілочисельне ділення ===");
        int a = 10;
        int b = 3;

        double result = a / b;
        System.out.println("Результат ділення = " + result);
        // Виведе 3.0, тому що ділення виконується між int


        System.out.println("\n=== Завдання 7: Неявне розширення типу ===");
        byte smallNumber = 50;
        long bigNumber = smallNumber;

        System.out.println("Значення long = " + bigNumber);


        System.out.println("\n=== Завдання 8: Явне звуження типу ===");
        double d = 9.99;
        int narrowed = (int) d;

        System.out.println("Після перетворення = " + narrowed);


        System.out.println("\n=== Завдання 9: Оператор % ===");
        int number = 157;
        int remainder = number % 2;

        System.out.println("157 % 2 = " + remainder);


        System.out.println("\n=== Завдання 10: Форматування тексту ===");
        System.out.println("1\t2\t3\n4\t5\t6\n7\t8\t9");


        System.out.println("\n=== Завдання 11: Межі масиву ===");
        int[] arr = new int[3];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;

        // arr[3] = 40; // Помилка ArrayIndexOutOfBoundsException


        System.out.println("\n=== Завдання 12: Скорочене створення масиву ===");
        int[] favoriteNumbers = {7, 14, 21, 28, 35};

        System.out.println("Перший елемент = " + favoriteNumbers[0]);
        System.out.println("Останній елемент = "
                + favoriteNumbers[favoriteNumbers.length - 1]);

    }
}