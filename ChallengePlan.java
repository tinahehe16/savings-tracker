public class ChallengePlan {

    public static double updateChallengePlan(double amountNeeded, double daysRemaining,
                                             double dailySavingTarget, double afterExpenses) {
        if (daysRemaining <= 0) {
            System.out.println("\n--- CHALLENGE PLAN ---");
            System.out.println("Goal date has already passed or is today. No challenge period available.");
            return 0.0;
        }

        // Pendekkan baki hari sebanyak 1/4 (contoh: 59 * 0.75 = 44.25 -> 45 hari)
        int challengeDays = (int) Math.ceil(daysRemaining * 0.75);
        if (challengeDays < 1) {
            challengeDays = 1;
        }

        double challengeDailyTarget = amountNeeded / challengeDays;
        double diff = challengeDailyTarget - dailySavingTarget;
        double leftAfterChallenge = afterExpenses - challengeDailyTarget;

        System.out.println("\n--- CHALLENGE PLAN ---");
        System.out.println("The challenge shortens your remaining saving period by one quarter.");
        System.out.println("Challenge saving period: " + challengeDays + " days");
        System.out.printf("Challenge daily saving target: $%.2f%n", challengeDailyTarget);
        System.out.printf("That is $%.2f more per day than your regular target.%n", diff);
        System.out.printf("After today's expenses and challenge saving, you would have: $%.2f left.%n", leftAfterChallenge);

        return challengeDailyTarget;
    }
}