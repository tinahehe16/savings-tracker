public static void Savingmethod (String name, double GoalAmount, double saving, double amountNeeded, LocalDate goalDate, double dailySavingTarget, double TodayMoney, double expenses){

  System.out.println("---SAVINGS SUMMARY---");

  System.out.print("Name: " + name);
  System.out.prinf("Main goal: RM%,.2f\n", GoalAmount);
  System.out.prinf("Already saved: RM%,.2f\n", saving);
  System.out.prinf("Still needed: RM%,.2f\n", amountNeeded);
  System.out.print("Goal date: " + goalDate);
  System.out.printf("Regular daily saving target: RM%,.2f\n", dailySavingTarget);

  System.out.printf("Today's available money: RM %.2f\n", TodayMoney);
  System.out.printf("Today's expenses: RM%,.2f\n", expenses);
  
  double aftExpenses = TodayMoney - expenses;
  double aftDaily = aftExpenses - dailySavingTarget;
  
  System.out.printf("Money left after expenses: RM%,.2f\n", aftExpenses);
  System.out.printf("Money left after expenses: RM%,.2f\n", aftDaily);

}
