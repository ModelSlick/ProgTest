
package prog1btestq2;


public class Prog1bTestQ2 {

    
    public static void main(String[] args)  
private String player;
    private String stadium;
    private int runs;
        
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter the cricketer name: ");
        String batsman = sc.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = sc.nextLine();

        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int runs = sc.nextInt();

       
        CricketRunsScored report = new CricketRunsScored(batsman, stadium, runs);

       
        report.printReport();

        sc.close();
    }

    public void setRuns(int player, int stadium, int score) {
        runs[player][stadium] = score;
    }

    //runs scored by each player at each stadium
    public void displayRuns() {
        System.out.println("Runs Scored by Each Player at Each Stadium");
        for (int i = 0; i < player; i++) {
            System.out.print("Player " + (i + 1) + ": ");
            for (int j = 0; j < stadium; j++) {
                System.out.print(runs[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Display total runs per player
    public void displayTotals() {
        System.out.println(" Total Runs per Player");
        for (int i = 0; i < player; i++) {
            int total = 0;
            for (int j = 0; j < stadium; j++) {
                total += runs[i][j];
            }
            System.out.println("Player " + (i + 1) + " scored total: " + total + " runs");
        }
    }



  
