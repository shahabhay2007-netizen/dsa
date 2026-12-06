import java.util.*;

class Solution {
    public long minCost(int[] nums, int[] cost) {
        int n = nums.length;

        long[][] arr = new long[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = cost[i];
        }

        Arrays.sort(arr, (a, b) -> Long.compare(a[0], b[0]));

        long total = 0;

        for (int i = 0; i < n; i++) {
            total += arr[i][1];
        }

        long sum = 0;
        long target = arr[0][0];

        for (int i = 0; i < n; i++) {
            sum += arr[i][1];

            if (sum * 2 >= total) {
                target = arr[i][0];
                break;
            }
        }

        long tc = 0;

        for (int i = 0; i < n; i++) {
            tc += arr[i][1] * Math.abs(arr[i][0] - target);
        }

        return tc;
    }
}