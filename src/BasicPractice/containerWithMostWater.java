package BasicPractice;

public class containerWithMostWater {

    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int area = (right - left) * Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {
        containerWithMostWater solver = new containerWithMostWater();

        int[] a = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int[] b = {1, 1};

        System.out.println(solver.maxArea(a)); // 49
        System.out.println(solver.maxArea(b)); // 1
    }
}