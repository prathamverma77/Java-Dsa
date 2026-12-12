package phase0;

public class LinearSearch {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println(linearSearch(new int[]{8, 4, 12, 7, 3, 9}, 7));
        System.out.println(linearSearch(new int[]{8, 4, 12, 7, 3, 9}, 5));
        System.out.println(linearSearch(new int[]{8, 7, 12, 7, 3, 9}, 7));
    }
}