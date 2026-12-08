package BasicPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class mergeIntervals {

    public int[][] merge(int[][] intervals) {
        // 1. Sort by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> res = new ArrayList<>();
        int start = intervals[0][0];
        int end = intervals[0][1];

        // 2. Sweep and merge
        for (int i = 1; i < intervals.length; i++) {
            int s = intervals[i][0];
            int e = intervals[i][1];

            if (end >= s) {              // overlap → extend
                end = Math.max(end, e);
                continue;
            }
            // no overlap → flush current, start new
            res.add(new int[]{start, end});
            start = s;
            end = e;
        }

        // 3. Push the last interval
        res.add(new int[]{start, end});

        // 4. Convert List<int[]> → int[][]
        return res.toArray(new int[res.size()][]);
    }

    public static void main(String[] args) {
        mergeIntervals solver = new mergeIntervals();

        int[][] a = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] b = {{1, 4}, {4, 5}};
        int[][] c = {{4, 7}, {1, 4}};

        System.out.println(Arrays.deepToString(solver.merge(a))); // [[1, 6], [8, 10], [15, 18]]
        System.out.println(Arrays.deepToString(solver.merge(b))); // [[1, 5]]
        System.out.println(Arrays.deepToString(solver.merge(c))); // [[1, 7]]
    }
}