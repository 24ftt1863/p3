import java.util.Scanner;
public class Savings {
    public static void main(String[] args) {
        final int DAYS_PER_MONTH = 30;

        Scanner input = new Scanner(System.in);

        System.out.print("What is your target amount? ");
        double targetAmount = input.nextDouble();
        System.out.print("How many month(s) to reach your goal? ");
        int months = input.nextInt();
        int totalDays = months * DAYS_PER_MONTH;
        double perDay = targetAmount / totalDays;

        System.out.printf("The amount you need to save per day is $%.2f\n", perDay);

    }
}
