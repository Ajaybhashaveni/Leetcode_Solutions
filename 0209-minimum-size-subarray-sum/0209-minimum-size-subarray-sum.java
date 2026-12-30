class Solution {
    public int minSubArrayLen(int target, int[] nums) {
     
     int left=0;
     int right=0;
     int min=Integer.MAX_VALUE;
     int length=0;
     int sum=0;

     while(right<nums.length){
        sum=sum+nums[right];

        while(sum>=target){
           length=right-left+1;
           min=Math.min(min,length);
           sum=sum-nums[left];
           left++;
        }
        right++;
     }
     
     if(min==Integer.MAX_VALUE){
        min=0;
     }
     return min;
    }
}