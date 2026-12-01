
class Solution {
    public int[] twoSum(int[] nums, int target) 
    {
        int[] result = new int[2];
        for(int i=0;i<nums.length;i++)
        {
            
            int b = target - nums[i];
            for(int j= 0;j<nums.length;j++)
            {
                if(i==j)continue;
                else if(nums[j] == b)
                {
                    result[0] = i;
                    result[1] = j;
                    break;
                }
            }
        }
        return result;
    }
}