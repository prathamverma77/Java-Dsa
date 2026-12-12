package phase0;

public class SecondLargest {

    public static int secondLargest(int[] arr) {

        if (arr == null || arr.length < 2) {
            return -1;                    // no second largest possible
        }
        int firstMax = arr[0];
        int secondMax = Integer.MIN_VALUE;

        // Find the largest element
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > firstMax) {
                firstMax = arr[i];
            }
        }

        // Find the second largest distinct element
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > secondMax && arr[i] != firstMax) {
                secondMax = arr[i];
            }
        }

        return secondMax;
    }
     public static void main(String[] args) {
        int[] a = {1, 3, 2};
        int[] b = {-5, -2, -9};
        int[] c = {5, 5, 3};

        System.out.println(secondLargest(a)); // 2
        System.out.println(secondLargest(b)); // -5
        System.out.println(secondLargest(c)); // 3
    }
}