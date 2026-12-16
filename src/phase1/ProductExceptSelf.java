package phase1;

public class ProductExceptSelf {
    public static int[] productExceptSelf(int[] nums){
        int n = nums.length;
    int[] answer = new int[n];

    for (int i = 0; i < n; i++) {           // for each position i
        int product = 1;
        for (int j = 0; j < n; j++) {       
            if (j != i) {
                product *= nums[j];
            }
        }
        answer[i] = product;
    }
    return answer;
    }
}
