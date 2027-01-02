import java.time.LocalDate;
public class summary{

public static double Savingmethod (String name, double GoalAmount, double saving, double amountNeeded, LocalDate goalDate, double dailySavingTarget, double TodayMoney, double expenses, double AfterExpenses){

  System.out.println("Name: " + name);
  System.out.printf("Main goal: RM %.2f\n", GoalAmount);
  System.out.printf("Already saved: RM %.2f\n", saving);
  System.out.printf("Still needed: RM %.2f\n", amountNeeded);
  System.out.println("Goal date: " + goalDate);
  System.out.printf("Regular daily saving target: RM %.2f\n", dailySavingTarget);

  System.out.printf("Today's available money: RM %.2f\n", TodayMoney);
  System.out.printf("Today's expenses: RM %.2f\n", expenses);
  
  double AfterDaily = AfterExpenses - dailySavingTarget;
  
  System.out.printf("Money left after expenses: RM %.2f\n", AfterExpenses);
  System.out.printf("Money left after expenses and regular saving: RM %.2f\n", AfterDaily);
  System.out.println();

  return AfterDaily;
}
}
