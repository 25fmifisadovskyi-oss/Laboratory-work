public class ScopeDetective {

    // Змінна екземпляра класу
    int instanceVariable = 100;

    // Метод із параметром
    void investigateScope(int parameter) {

        System.out.println("Змінна екземпляра: " + instanceVariable);
        System.out.println("Параметр методу: " + parameter);

        // Цикл for зі змінною i
        for (int i = 0; i < 3; i++) {
            System.out.println("Всередині циклу i = " + i);
        }

        // Поза циклом, але всередині методу
        System.out.println("Після циклу параметр = " + parameter);

        /*
        System.out.println(i);

        Помилка компіляції:
        cannot find symbol

        Причина:
        змінна i існує лише в межах циклу for.
        */
    }

    // Інший метод класу
    void anotherMethod() {

        System.out.println(
                "В іншому методі змінна екземпляра = "
                        + instanceVariable);

        /*
        System.out.println(parameter);

        Помилка компіляції:
        cannot find symbol

        Причина:
        parameter доступний лише в методі investigateScope().
        */
    }

    public static void main(String[] args) {

        // Створення об'єкта класу
        ScopeDetective detective = new ScopeDetective();

        // Виклик методу з параметром
        detective.investigateScope(50);

        // Виклик іншого методу
        detective.anotherMethod();
    }
}

