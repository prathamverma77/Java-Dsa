package phase3;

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
}