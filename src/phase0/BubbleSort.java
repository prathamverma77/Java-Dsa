package phase0;

import java.util.Arrays;

public class BubbleSort {
    public static void bubbleSort(int arr[]){
        for (int i =0; i<arr.length - 1; i++) {
            for(int j = 0; j<arr.length-1-i;j++){
            if(arr[j]>arr[j+1]){
                int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
            }
        }
        }
    }

    public static void main(String[] args) {
        int[][] tests = {
            {5, 1, 4, 2, 8},
            {5, 4, 3, 2, 1},
            {1, 2, 2, 5},
            {-3, 0, -9, 4},
            {}
        };

        for (int[] test : tests) {
            bubbleSort(test);
            System.out.println(Arrays.toString(test));
        }
    }
}
