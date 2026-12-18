package phase2;

public class SearchInsertPosition {
    class Solution {
    public int searchInsert(int[] arr, int target) {
        // the two pointer initially 
        int start = 0;
        int end = arr.length-1;
        

        while(start<=end){
            int mid = (start + end)/2;

            if(arr[mid] == target){
                return mid;
            } else if(arr[mid]<target){
                start = mid + 1;
            } else{
                end = mid-1;
            }
        }
        return start;
    }
}

    public static void main(String[] args) {
        Solution sol = new SearchInsertPosition().new Solution();
        System.out.println(sol.searchInsert(new int[]{1, 3, 5, 6}, 5));
        System.out.println(sol.searchInsert(new int[]{1, 3, 5, 6}, 2));
        System.out.println(sol.searchInsert(new int[]{1, 3, 5, 6}, 7));
        System.out.println(sol.searchInsert(new int[]{1, 3, 5, 6}, 0));
    }
}
