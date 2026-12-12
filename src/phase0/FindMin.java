package phase0;

public class FindMin {
    public static int findMin(int[] arr) {
        int temp = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < temp) {
                temp = arr[i];
            }
        }

        return temp;
    }

    public static void main(String[] args) {
        System.out.println(findMin(new int[]{8, 3, 12, -2, 6, -5, 9}));
    }
}