class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public int atMost(int[] nums, int k) {

        int left = 0;
        int right = 0;
        int count = 0;

        HashMap<Integer, Integer> hs = new HashMap<>();

        while (right < nums.length) {

            // Expand the window
            hs.put(nums[right], hs.getOrDefault(nums[right], 0) + 1);

            // Shrink the window
            while (hs.size() > k) {

                hs.put(nums[left], hs.get(nums[left]) - 1);

                if (hs.get(nums[left]) == 0) {
                    hs.remove(nums[left]);
                }

                left++;
            }

            // Count all valid subarrays ending at right
            count += right - left + 1;

            right++;
        }

        return count;
    }
}