class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> hs = new HashSet<>();

        for(int num : nums) {
            hs.add(num);
        }

        int max = 0;

        for(int num : hs) {

            if(num == Integer.MIN_VALUE || !hs.contains(num - 1)) {

                int count = 1;
                int curr = num;

                while(curr != Integer.MAX_VALUE && hs.contains(curr + 1)) {
                    count++;
                    curr++;
                }

                max = Math.max(max, count);
            }
        }

        return max;
    }
}