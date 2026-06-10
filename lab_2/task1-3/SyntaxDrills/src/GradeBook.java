public class GradeBook {

    // Змінні класу (зберігають дані про студента)
    String studentName;
    int assignmentScore;
    int examScore;
    double finalGrade;

    // Конструктор
    // Викликається автоматично при створенні об'єкта
    public GradeBook(String name, int aScore, int eScore) {
        studentName = name;
        assignmentScore = aScore;
        examScore = eScore;
    }

    // Метод для обчислення підсумкової оцінки
    // Завдання мають вагу 40%, екзамен 60%
    public void calculateResult() {
        finalGrade = ((double) assignmentScore * 0.4)
                + ((double) examScore * 0.6);
    }

    // Метод для виведення результатів
    public void displaySummary() {
        System.out.println("=== Звіт про успішність ===");
        System.out.println("Ім'я: " + studentName);
        System.out.println("Початкові бали: "
                + assignmentScore + " | " + examScore);
        System.out.println("Підсумкова зважена оцінка: "
                + finalGrade + "%");
    }

    // Метод main - точка входу в програму
    public static void main(String[] args) {

        // Створюємо об'єкт student класу GradeBook
        GradeBook student = new GradeBook("Alex", 85, 90);

        // Викликаємо метод обчислення оцінки
        student.calculateResult();

        // Виводимо інформацію про студента
        student.displaySummary();
    }
}