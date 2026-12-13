package phase0;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums){
        Set<Integer> seen = new HashSet<>();

        for(int i = 0; i<nums.length; i++) {
            if(!seen.add(nums[i])) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] tests = {
            {1, 2, 3, 1},
            {1, 2, 3, 4},
            {-2, 0, -2},
            {5},
            {}
        };

        for (int[] test : tests) {
            System.out.println(containsDuplicate(test));
        }
    }
}
