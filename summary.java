public static void Savingmethod (String name, double GoalAmount, double saving, double amountNeeded, date, double dailySavingTarget, double TodayMoney, double expenses){

  System.out.println("---SAVINGS SUMMARY---");

  System.out.print("Name: " + name);
  System.out.prinf("Main goal: RM %.2f\n", goal);
  System.out.prinf("Already saved: RM %.2f\n", saved);
  System.out.prinf("Still needed: RM %.2f\n", need);
  System.out.print("Goal date: " + date);
  System.out.printf("Regular daily saving target: RM %.2f\n", dailySave);

  System.out.print("Today's available money: RM %.2f\n", available);
  System.out.print("Today's expenses: RM %.2f\n", expenses);
  
  double aftExpenses = available - expenses;
  double aftDaily = moneyLeft - dailySave;
  
  System.out.print("Money left after expenses: RM %.2f\n", aftExpenses);
  System.out.print("Money left after expenses: RM %.2f\n", aftDaily);

}
