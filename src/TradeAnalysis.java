import java.util.*;

public class TradeAnalysis {

    public static void main(String[] args) {

        int[] volumes = {500, 100, 300};

        System.out.println("Before Sorting: " + Arrays.toString(volumes));

        // Simple Bubble (just for test run)
        for (int i = 0; i < volumes.length; i++) {
            for (int j = 0; j < volumes.length - i - 1; j++) {
                if (volumes[j] > volumes[j + 1]) {
                    int temp = volumes[j];
                    volumes[j] = volumes[j + 1];
                    volumes[j + 1] = temp;
                }
            }
        }

        System.out.println("After Sorting: " + Arrays.toString(volumes));
    }
}