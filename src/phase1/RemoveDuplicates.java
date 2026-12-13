package phase1;

import java.util.Arrays;

public class RemoveDuplicates {
    public static int removeDuplicates(int[] nums){

        if(nums.length ==0) return 0;
        int i = 0;
        for(int j = 0;j<nums.length; j++){
            if(nums[i] != nums[j]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
    }

    public static void main(String[] args) {
        int[][] tests = {
            {1, 1, 2},
            {0, 0, 1, 1, 1, 2, 2, 3, 3, 4},
            {5},
            {}
        };

        for (int[] test : tests) {
            int k = removeDuplicates(test);
            System.out.println("k = " + k + ", unique = " + Arrays.toString(Arrays.copyOf(test, k)));
        }
    }
}
