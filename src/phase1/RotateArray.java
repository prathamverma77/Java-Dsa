package phase1;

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
}