void main() {
    int todaysPages = 0;
    int totalPages = 0;
    int totalDays = 0;
    int totalDailyChallenges = 0;
    int totalBonusChallenges = 0;
    String media = "";

    while (todaysPages >= 0) {
        todaysPages = Integer.parseInt(IO.readln("Enter the number of pages read: "));
        
        if (todaysPages >= 0) {
            if (todaysPages > 0) {
                 media = IO.readln("What format did you read? PRINT, AUDIO, READCLUB");
            }
            totalPages += todaysPages;
            totalDays++;
            IO.println("Day " + totalDays + ":");
            IO.println("Total number of pages read: " + totalPages);
            IO.println("Average pages per day: " + (totalPages / totalDays));
            if(todaysPages >= 20) {
                totalDailyChallenges++;
                IO.println("Daily Challenge Met!");
            }
            IO.println("Number of days daily challenges is met: " + totalDailyChallenges);
            if (todaysPages >= 70 || (media.equals("READCLUB") && todaysPages >= 30)) {
                totalBonusChallenges++;
                IO.println("Bonus Challenge Met!");
            }
            IO.println("Number of days you met the bonus challenge: " + totalBonusChallenges);
            media = "";
        }
    }
    IO.println("Thanks for participating!");

}
