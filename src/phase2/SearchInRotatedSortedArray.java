package phase2;

public class SearchInRotatedSortedArray {
    public static int search(int[] nums, int target){
    int start = 0;
    int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Which half is sorted?
            if (nums[start] <= nums[mid]) {
                // LEFT half is sorted
                if (nums[start] <= target && target < nums[mid]) {
                    end = mid - 1;      // target is in left half
                } else {
                    start = mid + 1;    // target must be in right half
                }
            } else {
                // RIGHT half is sorted
                if (nums[mid] < target && target <= nums[end]) {
                    start = mid + 1;    // target is in right half
                } else {
                    end = mid - 1;      // target must be in left half
                }
            }
        }

        return -1;
}

    public static void main(String[] args) {
        System.out.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
        System.out.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
        System.out.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 5));
        System.out.println(search(new int[]{1}, 0));
    }
}
