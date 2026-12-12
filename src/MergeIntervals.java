import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeIntervals {

    public static void main(String[] args) {
        int[][] intervals = {
                {1, 3}, {5, 7}, {9, 10}
        };
        System.out.println(Arrays.deepToString(merge(intervals)));
    }
    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparing(a -> a[0]));
        List<int[]> results = new ArrayList<>();

        for (int i = 0; i < intervals.length - 1; i++) {
            int[] current = intervals[i];
            int[] next = intervals[i + 1];
            if (current[1] >= next[0]) {
                next[0] = current[0];
                next[1] = Math.max(current[1], next[1]);
            } else  {
                results.add(current);
            }
        }
        results.add(intervals[intervals.length - 1]);

        return results.toArray(new int[0][]);
    }
}
