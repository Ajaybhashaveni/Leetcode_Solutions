class Solution {
    public int maxProduct(int[] nums) {

        int k = 1;
        int max = nums[0];

        for (int i = 0; i < nums.length; i++) {

            k = k * nums[i];

            if (k > max) {
                max = k;
            }

            if (k == 0) {
                k = 1;
            }
        }

        k = 1;

        for (int i = nums.length - 1; i >= 0; i--) {

            k = k * nums[i];

            if (k > max) {
                max = k;
            }

            if (k == 0) {
                k = 1;
            }
        }

        return max;
    }
}