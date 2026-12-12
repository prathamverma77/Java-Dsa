package phase0;

import java.util.Arrays;

public class MoveZeroes {
    public static void moveZeroes(int[] nums){
        int pos = 0;
        for(int i=0; i<nums.length; i++) {
            if(nums[i]!=0) {
                nums[pos] = nums[i];
                pos++;
            }
        }
        while(pos < nums.length){
            nums[pos] = 0;
            pos++;
        }
    }

    public static void main(String[] args) {
        int[][] tests = {
            {0, 1, 0, 3, 12},
            {0, -2, 0, 5},
            {1, 2, 3},
            {0},
            {}
        };

        for (int[] test : tests) {
            moveZeroes(test);
            System.out.println(Arrays.toString(test));
        }
    }
}