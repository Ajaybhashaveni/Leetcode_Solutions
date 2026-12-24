class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
     
     
    int n=nums.length;

    long sum=0;
    long maxsum=0;

    HashSet<Integer>hs =new HashSet<>();


    int left=0;

    for(int right=0;right<n;right++){
        while(hs.contains(nums[right])){
            hs.remove(nums[left]);
            sum-=nums[left];
            left++;
        }
        hs.add(nums[right]);
        sum+=nums[right];

        if(right-left+1==k){
            maxsum=Math.max(sum,maxsum);

           hs.remove(nums[left]);
            sum-=nums[left];
            left++;
        }
    }

    return maxsum;
    }
}