package phase1;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        //brute force 
        // for(int i = 0; i<nums.length; i++){
        //     for(int j = 0; j<i; j++){
        //         if(nums[i] + nums[j]==target){
        //             return new int[] {i,j};
        //         }
        //     }
        // }
        // return new int[]{-1,-1};

        //hashmap
        Map<Integer, Integer> seen = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            int complement = target - nums[i];
             if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }

            seen.put(nums[i], i);

        }
        return new int[]{-1,-1};
    }
}