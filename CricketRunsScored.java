
package prog1btestq2;


public class CricketRunsScored extends Prog1bTestQ2{
    //declaration
     public interface ICricket {
    String getBatsman();
    String getStadium();
    int getRunsScored();
}

//implement inmterface
abstract class Cricket implements ICricket {
    private String batsman;
    private String stadium;
    private int runsScored;

    // Constructor
    public Cricket(String batsman, String stadium, int runsScored) {
        this.batsman = batsman;
        this.stadium = stadium;
        this.runsScored = runsScored;
    }

    // Implement getters
    @Override
    public String getBatsman() {
        return batsman;
    }

    @Override
    public String getStadium() {
        return stadium;
    }

    @Override
    public int getRunsScored() {
        return runsScored;
    }
}

class CricketRunsScored extends Cricket {
    // Constructor
    public CricketRunsScored(String batsman, String stadium, int runsScored) {
        super(batsman, stadium, runsScored);
    }

    // Print report method
    public void printReport() {
        System.out.println("\nBATSMAN RUNS SCORED REPORT");
        System.out.println("**************************");
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
    }
}

    
    
    
    
    
    