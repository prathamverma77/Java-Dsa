package phase0;

public class SumAndAverage {
    public static void calculateSumAndAverage(int[] arr) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        double avg = (double) sum / arr.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);
    }

    public static void main(String[] args) {
        calculateSumAndAverage(new int[]{4, 7, 2, 9, 5});
    }
}