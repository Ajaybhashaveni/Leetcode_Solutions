class Solution {
    public int pivotIndex(int[] nums) {
        
        int n=nums.length;
        int prefix[]=new int[nums.length];

        int sum=0;

        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
            prefix[i]=sum;
        }
  
         if (sum - prefix[0] == 0) return 0;
        
        
        for(int i=1;i<n;i++){
          
           int leftsum=prefix[i-1];
         int rightsum=sum-prefix[i];

            if(leftsum==rightsum){
                return i;
            }
        }
        return -1;
    }
}