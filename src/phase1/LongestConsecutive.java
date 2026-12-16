package phase1;

public class LongestConsecutive {
    public static int longestConsecutive(int[] nums){
        if (nums.length == 0) return 0;

        int longest = 1;

        for (int i = 0; i < nums.length; i++) {
            int currentNum = nums[i];
            int currentStreak = 1;

            while (contains(nums, currentNum + 1)) {
                currentNum++;
                currentStreak++;
            }

            longest = Math.max(longest, currentStreak);
        }

        return longest;
    }

    private static boolean contains(int[] nums, int target) {
        for (int num : nums) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }
}