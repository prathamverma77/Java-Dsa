package phase1;

import java.util.Arrays;

public class MergeSortedArray {
    public static void merge(int[] nums1, int m, int[] nums2, int n){
        int i = m-1;
        int j = n-1;
        int k = m+n -1;

        while(i>=0 && j>=0){
            if(nums1[i] > nums2[j]){
                nums1[k] = nums1[i];
                i--;
            } else{
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
        while (j>=0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 0, 0, 0};
        merge(a1, 3, new int[]{2, 5, 6}, 3);
        System.out.println(Arrays.toString(a1));

        int[] a2 = {4, 5, 6, 0, 0, 0};
        merge(a2, 3, new int[]{1, 2, 3}, 3);
        System.out.println(Arrays.toString(a2));

        int[] a3 = {0};
        merge(a3, 0, new int[]{1}, 1);
        System.out.println(Arrays.toString(a3));

        int[] a4 = {1};
        merge(a4, 1, new int[]{}, 0);
        System.out.println(Arrays.toString(a4));
    }
}
