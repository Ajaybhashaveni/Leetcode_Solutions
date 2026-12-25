class Solution {
    public int longestOnes(int[] nums, int k) {

        int z = k;

        int left = 0;
        int right = 0;
        int count = 0;
        int max = 0;
     
     while(right<nums.length){
        if(nums[right]==1){
            count++;
        }
        else{
            z--;
            count++;
        }

        while(z<0){
            if(nums[left]==0){
                z++;
            }
            left++;
            count--;

        }
        max=Math.max(count,max);
        right++;
     }
     return max;
    }
}