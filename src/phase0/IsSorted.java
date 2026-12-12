package phase0;

public class IsSorted {

    public static boolean isSorted(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return true;                       // empty or single element is sorted
        }

        for (int i = 0; i < arr.length - 1; i++) {   // ← fixed bound
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isSorted(new int[]{1, 2, 3, 4, 5})); // true
        System.out.println(isSorted(new int[]{1, 2, 2, 5}));    // true  (non-decreasing)
        System.out.println(isSorted(new int[]{1, 3, 2, 4}));    // false
        System.out.println(isSorted(new int[]{1, 2, 3, 2}));    // false ← the case you missed
        System.out.println(isSorted(new int[]{5}));             // true
        System.out.println(isSorted(new int[]{}));              // true
    }
}