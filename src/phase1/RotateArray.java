package phase1;

import java.util.Arrays;

public class RotateArray {

    public static void rotate(int[] a, int k) {
        int n = a.length;
        k = k % n; 

        while (k > 0) {
            int value = a[n - 1]; 

            for (int i = n - 1; i > 0; i--) { 
                a[i] = a[i - 1];
            }

            a[0] = value; 

            k--; 
        }
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4, 5, 6, 7};
        rotate(a1, 3);
        System.out.println(Arrays.toString(a1));

        int[] a2 = {-1, -100, 3, 99};
        rotate(a2, 2);
        System.out.println(Arrays.toString(a2));

        int[] a3 = {1, 2};
        rotate(a3, 5);
        System.out.println(Arrays.toString(a3));

        int[] a4 = {7};
        rotate(a4, 3);
        System.out.println(Arrays.toString(a4));
    }
}