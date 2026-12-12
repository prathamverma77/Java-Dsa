package phase0;

public class FindMax {
    public static int findMax(int[] arr) {
        int temp = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > temp) {
                temp = arr[i];
            }
        }

        return temp;
    }

    public static void main(String[] args) {
        System.out.println(findMax(new int[]{4, 7, 2, 9, 3, 6}));
        System.out.println(findMax(new int[]{-9, -4, -15, -2, -7}));
    }
}