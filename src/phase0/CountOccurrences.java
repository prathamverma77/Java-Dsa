package phase0;

public class CountOccurrences {

    public static int countOccurrences(int[] arr, int target) {
        int occurrence = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                occurrence++;
            }
        }
        return occurrence;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 2, 5};
        int target = 2;

        System.out.println(countOccurrences(arr, target));
    }
}