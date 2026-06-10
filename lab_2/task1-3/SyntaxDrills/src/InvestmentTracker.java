public class InvestmentTracker {

    // Початкова сума інвестиції
    double principal;

    // Річна процентна ставка
    double interestRate;

    // Кількість років
    int years;

    // Конструктор
    public InvestmentTracker(double principal,
                             double interestRate,
                             int years) {
        this.principal = principal;
        this.interestRate = interestRate;
        this.years = years;
    }

    // Метод обчислення загальної суми
    public double calculateTotal() {

        return principal *
                Math.pow(1 + interestRate, years);
    }

    // Метод виведення результатів
    public void displayResult() {

        System.out.println("=== Investment Report ===");
        System.out.println("Principal: $" + principal);
        System.out.println("Interest Rate: " + (interestRate * 100) + "%");
        System.out.println("Years: " + years);
        System.out.println("Total Amount: $" + calculateTotal());
    }

    // Точка входу в програму
    public static void main(String[] args) {

        // Інвестиція $1000 під 5% на 10 років
        InvestmentTracker investment =
                new InvestmentTracker(1000, 0.05, 10);

        investment.displayResult();
    }
}
