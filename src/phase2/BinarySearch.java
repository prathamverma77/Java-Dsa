package phase2;

public class BinarySearch{
    public static int binarySearch(int arr[], int target){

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
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(binarySearch(new int[]{-1, 0, 3, 5, 9, 12}, 9));
        System.out.println(binarySearch(new int[]{-1, 0, 3, 5, 9, 12}, 2));
        System.out.println(binarySearch(new int[]{5}, 5));
        System.out.println(binarySearch(new int[]{}, 1));
    }
}