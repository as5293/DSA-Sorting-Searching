import java.util.*;

public class RiskScoreRanking {

    public static void main(String[] args) {

        System.out.println("Problem 2 Running ✅");

        ArrayList<Integer> riskScores = new ArrayList<>();

        riskScores.add(50);
        riskScores.add(80);
        riskScores.add(30);

        System.out.println("Before Sorting: " + riskScores);

        // Bubble Sort
        for (int i = 0; i < riskScores.size(); i++) {
            for (int j = 0; j < riskScores.size() - i - 1; j++) {
                if (riskScores.get(j) > riskScores.get(j + 1)) {
                    int temp = riskScores.get(j);
                    riskScores.set(j, riskScores.get(j + 1));
                    riskScores.set(j + 1, temp);
                }
            }
        }

        System.out.println("After Bubble Sort: " + riskScores);
    }
}