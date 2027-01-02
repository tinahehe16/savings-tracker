import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
     public static void main (String[] arg){
       /*Variable declaration*/
       Scanner input = new Scanner(System.in);
       LocalDate today = LocalDate.now();
       LocalDate goalDate = null;
       String name, yearInput;
       int option, year, month, day;
       double GoalAmount, saving, TodayMoney, expenses, AfterExpenses, amountNeeded, daysRemaining, dailySavingTarget;
       /*Welcoming speach*/
       System.out.println("=".repeat(25) + " WELCOME " + "=".repeat(25));
       System.out.println("=".repeat(17) + " SAVING GOAL MANAGEMENT " + "=".repeat(18));
       
       System.out.print("\nEnter your name handsome/pretty: ");
       name = input.nextLine();
       /*Getting their goal amount*/
       System.out.print("Enter your main saving goal amount: RM");
       GoalAmount = input.nextDouble();
       input.nextLine();
       
       System.out.println("\nDate of today: " + today);
       System.out.println("Enter your goal date: ");
       /*Get their goal date. do-while used to get an exact format*/
       do{
       do{
            System.out.print("Year(exp. 2037): ");
            yearInput = input.nextLine();
            if(!yearInput.matches("\\d{4}"))
                System.out.println("Oops! Year is 4 digit only (T_T)");
            
       }while(!yearInput.matches("\\d{4}"));
       year = Integer.parseInt(yearInput);
       
       do{
           System.out.print("Month (1-12): ");
           month = input.nextInt();
           if(month<1 || month>12)
               System.out.println("Month is in range of 1 to 12 only (T_T)");
       }while(month<1 || month>12);
       
       do{
           System.out.print("Day (0-31): ");
           day = input.nextInt();
           if(day<1 || day>31)
               System.out.println("Day is in range of 1 to 30 only (T_T)");
       }while(day<1 || day>31);
       
       /*Exception handling*/
       try{
           goalDate = LocalDate.of(year, month, day);
       }
       catch (DateTimeException e){
           System.out.print("That date does not exit.");
           
       }
       }while(goalDate == null);
       
       System.out.print("\nHow much is your saving until today: RM");
       saving = input.nextDouble();
       System.out.print("Money you can use today (not include expense): RM");
       TodayMoney = input.nextDouble();
       System.out.print("Today expenses: RM");
       expenses = input.nextDouble();
       
       AfterExpenses = TodayMoney - expenses;
       amountNeeded = GoalAmount - saving;
       
       daysRemaining = ChronoUnit.DAYS.between(today,goalDate);
       
       dailySavingTarget =0; 
       if(daysRemaining > 0){
           dailySavingTarget = amountNeeded/daysRemaining;
       }
       
       System.out.printf("\nToday's money after expenses: RM %.2f\n", AfterExpenses);
       System.out.printf("Amount still needed for your goal: RM %.2f\n", amountNeeded);
       System.out.println("Days remaining: " + daysRemaining);
       System.out.printf("Regular daily saving target: RM %.2f\n", dailySavingTarget);
    
       do{
           System.out.println("\n1. View saving summary");
           System.out.println("2. Try more challenging saving plan");
           System.out.println("3. Add another savings goal");
           System.out.println("4. Save report");
           System.out.println("5. Exit");
           System.out.print("Choose an option: ");
           do{
               option = input.nextInt();
               if(option<1 || option>5)
                   System.out.println("1 to 5 only ~(T_T~)");
           }while(option<1 || option>5);

           switch(option){
               case 1: summary.Savingmethod(name, GoalAmount, saving, amountNeeded, goalDate, dailySavingTarget, TodayMoney, expenses, AfterExpenses); 
                break; }
               case 2: challengeDailyTarget = ChallengePlan.updateChallengePlan(amountNeeded, daysRemaining, dailySavingTarget, AfterExpenses);
                break;
               case 3:
                    input.nextLine();
                    AdditionalGoal.addSavingsGoal(input, today);
                    break;
               case 4:
                double AfterDaily = summary.Savingmethod(name, GoalAmount, saving, amountNeeded, goalDate, dailySavingTarget, TodayMoney, expenses, AfterExpenses);
                Report.report(name, GoalAmount, saving, amountNeeded, goalDate, dailySavingTarget, TodayMoney, expenses, AfterExpenses, AfterDaily);
                break;
           } */
            
       }while(option != 5);
    
    System.out.println("Thank you, " + name + "! Keep saving regularly and check your progress again tomorrow. Maybe soon you can buy a sports car or perhaps buy a home in Jeddah.( this one we can generate many random quotes here)");
    }
}
