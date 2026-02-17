public class Main {
    public static void main(String[] args) {
        // Task 3: Monthly Credit Card Balance
        // Calculate interest on $5000 balance at 17% APR for two months

        double initialBalance = 5000.00;
        double annualInterestRate = 0.17;
        double monthlyInterestRate = annualInterestRate / 12;
        double interestMonth1;
        double balanceAfterMonth1;
        double interestMonth2;
        double balanceAfterMonth2;

        // Calculate month 1
        interestMonth1 = initialBalance * monthlyInterestRate;
        balanceAfterMonth1 = initialBalance + interestMonth1;

        // Calculate month 2
        interestMonth2 = balanceAfterMonth1 * monthlyInterestRate;
        balanceAfterMonth2 = balanceAfterMonth1 + interestMonth2;

        System.out.println("Credit Card Balance Calculation:");
        System.out.println("Initial Balance: $" + initialBalance);
        System.out.println("Annual Interest Rate: " + (annualInterestRate * 100) + "%");
        System.out.println();
        System.out.println("After Month 1:");
        System.out.println("  Interest Due: $" + interestMonth1);
        System.out.println("  New Balance: $" + balanceAfterMonth1);
        System.out.println();
        System.out.println("After Month 2:");
        System.out.println("  Interest Due: $" + interestMonth2);
        System.out.println("  New Balance: $" + balanceAfterMonth2);
    }
}