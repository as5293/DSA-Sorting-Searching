import java.util.*;

public class Problem5_AccountSearch {

    // 🔵 Linear Search (first & last occurrence)
    public static void linearSearch(String[] arr, String target) {
        int first = -1, last = -1, comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                if (first == -1) first = i;
                last = i;
            }
        }

        System.out.println("Linear Search:");
        System.out.println("First Index: " + first + ", Last Index: " + last);
        System.out.println("Comparisons: " + comparisons);
    }

    // 🟢 Binary Search (find one occurrence)
    public static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1, comparisons = 0;

        while (low <= high) {
            comparisons++;
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) {
                System.out.println("Binary Comparisons: " + comparisons);
                return mid;
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary Comparisons: " + comparisons);
        return -1;
    }

    // 🔶 Count occurrences (expand left & right)
    public static int countOccurrences(String[] arr, String target, int index) {
        if (index == -1) return 0;

        int count = 1;

        int left = index - 1;
        while (left >= 0 && arr[left].equals(target)) {
            count++;
            left--;
        }

        int right = index + 1;
        while (right < arr.length && arr[right].equals(target)) {
            count++;
            right++;
        }

        return count;
    }

    // 🚀 MAIN
    public static void main(String[] args) {

        String[] logs = {"accA", "accB", "accB", "accC"};

        // Linear Search
        linearSearch(logs, "accB");

        // Binary Search (array must be sorted)
        Arrays.sort(logs);

        int index = binarySearch(logs, "accB");
        int count = countOccurrences(logs, "accB", index);

        System.out.println("Binary Found Index: " + index);
        System.out.println("Count: " + count);
    }
}