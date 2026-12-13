import java.util.Arrays;

class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int[][] nums = new int[intervals.length][2];

        int k = 0;

        for (int i = 0; i < intervals.length; i++) {

            if (k == 0) {
                nums[k][0] = intervals[i][0];
                nums[k][1] = intervals[i][1];
                k++;
            }

            else {

                if (nums[k-1][1] >= intervals[i][0]) {

                    nums[k-1][1] = Math.max(
                        nums[k-1][1],
                        intervals[i][1]
                    );

                }

                else {

                    nums[k][0] = intervals[i][0];
                    nums[k][1] = intervals[i][1];

                    k++;
                }
            }
        }

        return Arrays.copyOf(nums, k);
    }
}