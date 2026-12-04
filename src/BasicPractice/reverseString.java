package BasicPractice;

import java.util.Arrays;

public class reverseString {


    public static void reverseString(char[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while(left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        char[] arr = {'h', 'e', 'l', 'l', 'o'};
        reverseString(arr);
        System.out.println(Arrays.toString(arr));
    }
}
