package phase3;

import java.util.Arrays;
import java.util.Stack;

public class DailyTemperatures {
    public static int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];          // defaults to 0
        Stack<Integer> stack = new Stack<>(); // stores indices of unresolved days

        for (int i = 0; i < n; i++) {
            // Pop all previous days that are strictly cooler than today
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                answer[prevIndex] = i - prevIndex;
            }
            stack.push(i);                  // today waits for a future warmer day
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] t1 = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println(Arrays.toString(dailyTemperatures(t1))); // [1, 1, 4, 2, 1, 1, 0, 0]

        int[] t2 = {30, 40, 50, 60};
        System.out.println(Arrays.toString(dailyTemperatures(t2))); // [1, 1, 1, 0]

        int[] t3 = {50, 50, 40};
        System.out.println(Arrays.toString(dailyTemperatures(t3))); // [0, 0, 0]

        int[] t4 = {50, 50, 60};
        System.out.println(Arrays.toString(dailyTemperatures(t4))); // [2, 1, 0]

        int[] t5 = {30};
        System.out.println(Arrays.toString(dailyTemperatures(t5))); // [0]
    }
}