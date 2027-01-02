import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.io.FileWriter;

public class  Report {
    public static void report (String name, double GoalAmount, double saving, double amountNeeded, LocalDate goalDate, double dailySavingTarget, double TodayMoney, double expenses, double AfterExpenses, double AfterDaily) {

        try {
            PrintWriter writer = new PrintWriter(new FileWriter("Report.txt"));

            //report summary
            writer.println("=====================================");
            writer.println("           SAVINGS REPORT            ");
            writer.println("=====================================");
            writer.println("Name: " + name);
            writer.printf("Main goal: RM %.2f\n", GoalAmount);
            writer.printf("Already saved: RM %.2f\n", saving);
            writer.printf("Still needed: RM %.2f\n", amountNeeded);
            writer.println("Goal date: " + goalDate);
            writer.printf("Regular daily saving target: RM %.2f\n", dailySavingTarget);

            writer.printf("Today's available money: RM %.2f\n", TodayMoney);
            writer.printf("Today's expenses: RM %.2f\n", expenses);
            
            writer.printf("Money left after expenses: RM %.2f\n", AfterExpenses);
            writer.printf("Money left after expenses and regular saving: RM %.2f\n", AfterDaily);
            writer.println();
            
            writer.println("=====================================");
            writer.println("         END OF SAVINGS REPORT       ");
            writer.println("=====================================");

        } catch (IOException e) {
            System.out.println("An error occurred while generating the report: " + e.getMessage());
        }

    }

}
