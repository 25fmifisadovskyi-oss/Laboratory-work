// Drill1. Спроба доступу до нестатичного поля зі статичного методу
class ForbiddenAccess {

    String name = "Ігор";

    static void showName() {

        // System.out.println(name);

        /*
        Помилка:
        non-static variable name cannot be referenced from a static context

        Причина:
        статичний метод не може напряму звертатися
        до нестатичних полів.
        */
    }
}

// Drill2. Метод з varargs
class VarargsMath {

    int sum(int... numbers) {

        int total = 0;

        for (int number : numbers) {
            total += number;
        }

        return total;
    }
}

// Drill3. Порушення правила varargs
class VarargsRuleBreaker {

    /*
    void test(int... nums, String s) {
    }

    Помилка:
    varargs parameter must be the last parameter

    Причина:
    параметр varargs повинен бути останнім.
    */
}

// Drill4. Відсутність конструктора за замовчуванням
class MyClass {

    MyClass(String text) {
        System.out.println(text);
    }

    /*
    MyClass obj = new MyClass();

    Помилка:
    constructor MyClass cannot be applied to given types

    Причина:
    після створення власного конструктора
    конструктор без параметрів більше не створюється автоматично.
    */
}

// Drill5. Ланцюжок конструкторів через this()
class ConstructorChain {

    ConstructorChain() {
        this("Java");
        System.out.println("Перший конструктор");
    }

    ConstructorChain(String language) {
        System.out.println("Другий конструктор: " + language);
    }
}

// Drill6. Виклик статичних методів
class StaticCallPractice {

    void test() {

        double result = Math.sqrt(144);
        int number = Integer.parseInt("100");

        System.out.println("Math.sqrt(144) = " + result);
        System.out.println("Integer.parseInt(\"100\") = " + number);

        // Це методи класу (static methods)
    }
}

// Drill7. Final параметр
class FinalParameter {

    void change(final int x) {

        // x = 10;

        /*
        Помилка:
        final parameter x may not be assigned

        Причина:
        значення final-параметра не можна змінювати.
        */
    }
}

// Drill8. Ключове слово this
class IdentityCrisis {

    void showThis() {
        System.out.println("this = " + this);
    }
}

// Drill9. Main в іншому класі
class AnotherMain {

    /*
    public static void main(String[] args) {
        System.out.println("Програма працює.");
    }

    Висновок:
    Метод main може знаходитися в іншому класі.
    Головне — запускати саме цей клас.
    */
}

// Drill10. Використання this для усунення конфлікту імен
class ShadowingFix {

    String name;

    ShadowingFix(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Ім'я: " + this.name);
    }
}

public class Lab4Drills {

    public static void main(String[] args) {

        // Drill2
        VarargsMath vm = new VarargsMath();
        System.out.println("Сума = " + vm.sum(1, 2, 3, 4, 5));

        // Drill5
        ConstructorChain cc = new ConstructorChain();

        // Drill6
        StaticCallPractice scp = new StaticCallPractice();
        scp.test();

        // Drill8
        IdentityCrisis ic = new IdentityCrisis();
        ic.showThis();

        // Drill10
        ShadowingFix sf = new ShadowingFix("Ігор");
        sf.display();
    }
}

