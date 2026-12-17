package phase2;

public class MaxSumSubarraySizeK {
    public static int maxSumSubarray(int[] arr, int k) {
        int n = arr.length;
        int low = 0;
        int high = k - 1; // for k = 2, high = 1
        int sum = 0;

        // 1. Sum the first window
        for (int i = low; i <= high; i++) {
            sum = sum + arr[i];
        }

        int res = sum;

        // 2. Slide the window forward
        while (high < n - 1) { // stop if high is at the last index
            res = Math.max(res, sum);

            low++;
            high++;

            if (high < n) {
                sum = sum - arr[low - 1] + arr[high];
            }
        }

        // Check the final window (if the loop stopped before evaluating it)
        res = Math.max(res, sum);

        return res;
    }

    public static void main(String[] args) {
        System.out.println(maxSumSubarray(new int[]{2, 1, 5, 1, 3, 2}, 3));
        System.out.println(maxSumSubarray(new int[]{2, 3, 4, 1, 5}, 2));
        System.out.println(maxSumSubarray(new int[]{-4, -1, -2, -5}, 2));
        System.out.println(maxSumSubarray(new int[]{5, 10}, 2));
    }
}
