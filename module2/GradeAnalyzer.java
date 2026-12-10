import java.io.*; 
import java.util.ArrayList;
 
public class GradeAnalyzer {
 
    public static int countA = 0;
    public static int countB = 0;
    public static int countC = 0;
    public static int countD = 0;
    public static int countF = 0;
    public static int invalidTotal = 0;

    public static ArrayList<Integer> readScores(String filename) {
    
        ArrayList<Integer> scores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if(trimmed.isEmpty()) {
                    System.out.println("Blank Line");
                    invalidTotal++;
                    continue;
                }
                try {
                    int score = Integer.parseInt(trimmed);
                    if (score >= 0 && score <= 100) {
                        scores.add(score);
                    }
                    else {
                        System.out.println("Bad score: " + line);
                        invalidTotal++;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Bad format:" + line);
                    invalidTotal++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading scores: " + e.getMessage());
        }
        return scores;
    }
 
    public static double calculateAverage(ArrayList<Integer> scores) {
        
        if (scores.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        return (double) sum / scores.size();
    } 
 
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            writer.println("=== Grade Analysis Report ===");
            writer.println("Total scores processed: " + scores.size());
            writer.println("Invalid lines skipped: " + invalidTotal);
            writer.println("");
            writer.println("Average: " + avg);
            writer.println("High: " + high);
            writer.println("Low: " + low);
            writer.println("");
            writer.println("Grade Distribution:");
            writer.println(String.format("  A (90-100):   %d", countA));
            writer.println(String.format("  B (80-89):    %d", countB));
            writer.println(String.format("  C (70-79):    %d", countC));
            writer.println(String.format("  D (60-69):    %d", countD));
            writer.println(String.format("  F (below 60):     %d", countF));

            System.out.println("=== Grade Analysis Report ===");
            System.out.println("Total scores processed: " + scores.size());
            System.out.println("Invalid lines skipped: " + invalidTotal);
            System.out.println("");
            System.out.println("Average: " + avg);
            System.out.println("High: " + high);
            System.out.println("Low: " + low);
            System.out.println("");
            System.out.println("Grade Distribution:");
            System.out.println(String.format("  A (90-100):   %d", countA));
            System.out.println(String.format("  B (80-89):    %d", countB));
            System.out.println(String.format("  C (70-79):    %d", countC));
            System.out.println(String.format("  D (60-69):    %d", countD));
            System.out.println(String.format("  F (below 60):     %d", countF));



        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }
        public static void main(String[] args) {  
            // Step 1: read scores from file
        ArrayList<Integer> scores = readScores("scores.txt");

        // Step 2: calculate statistics
        if(scores.isEmpty()) {
            System.out.println("No Scores.");
            return;
        }
        
        double avg = calculateAverage(scores);
        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;

        if(!scores.isEmpty()) {
            for(int score : scores) {
                if(score > high) high = score;
                if(score < low) low = score;
            }
        }
        else {
            high = 0;
            low = 0;
        }
        
        // Counts
        for(int score : scores) {
            if(score >= 90) countA++;
            else if(score >= 80) countB++;
            else if(score >= 70) countC++;
            else if(score >= 60) countD++;
            else countF++;
        }

        // Step 3: write and print report
        writeReport(scores, avg, high, low, "report.txt");
    } 
 
} 