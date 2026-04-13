import java.util.*;

public class Problem6_RiskBinaryLookup {

    // 🔵 Linear Search
    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                found = true;
                break;
            }
        }

        System.out.println("Linear Search Found: " + found);
        System.out.println("Comparisons: " + comparisons);
    }

    // 🟢 Binary Floor (largest <= target)
    public static int floor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int floor = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target)
                return arr[mid];

            if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return floor;
    }

    // 🟢 Binary Ceiling (smallest >= target)
    public static int ceiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int ceil = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target)
                return arr[mid];

            if (arr[mid] > target) {
                ceil = arr[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ceil;
    }

    // 🔶 Insertion Point (lower bound)
    public static int insertionPoint(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid;
        }
        return low;
    }

    // 🚀 MAIN
    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100};

        int target = 30;

        // Linear
        linearSearch(risks, target);

        // Binary floor & ceiling
        System.out.println("Floor: " + floor(risks, target));
        System.out.println("Ceiling: " + ceiling(risks, target));

        // Insertion point
        System.out.println("Insertion Index: " + insertionPoint(risks, target));
    }
}