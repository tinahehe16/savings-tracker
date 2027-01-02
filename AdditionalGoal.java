import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;

public class AdditionalGoal {

    static String[] goalName = new String[10];
    static LocalDate[] goalDate = new LocalDate[10];
    static double[][] goalData = new double[10][4];

    static int goalCount = 0;

    public static void addSavingsGoal(Scanner input, LocalDate today) {

        if (goalCount == 10) {
            System.out.println("Maximum number of goals reached.");
            return;
        }

        System.out.println("\n--- ADD ANOTHER SAVINGS GOAL ---");

        try {

            System.out.print("Enter goal name: ");
            String name = input.nextLine();

            System.out.print("Enter goal amount: RM ");
            double amount = Double.parseDouble(input.nextLine());

            System.out.print("Enter goal date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(input.nextLine());

            System.out.print("How much have you already saved: RM ");
            double saved = Double.parseDouble(input.nextLine());

            long daysRemaining = ChronoUnit.DAYS.between(today, date);

            if (daysRemaining <= 0 || amount <= 0 || saved < 0) {
                System.out.println("Invalid goal information.");
                return;
            }

            double amountNeeded = Math.max(0, amount - saved);

            double dailyTarget = amountNeeded / daysRemaining;

            // Store additional goal information
            goalName[goalCount] = name;
            goalDate[goalCount] = date;

            goalData[goalCount][0] = amount;
            goalData[goalCount][1] = saved;
            goalData[goalCount][2] = amountNeeded;
            goalData[goalCount][3] = dailyTarget;

            goalCount++;

            // Display additional goal
            System.out.println("\nGoal: " + name);

            System.out.printf("Amount still needed: RM %.2f%n", amountNeeded);

            System.out.println("Days remaining: " + daysRemaining);

            System.out.printf("Suggested daily saving: RM %.2f%n", dailyTarget);

        } catch (DateTimeParseException e) {

            System.out.println("Invalid date format.");

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid amount.");

        }
    }
}
