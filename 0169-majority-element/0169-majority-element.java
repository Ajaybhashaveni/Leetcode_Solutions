// class Solution {
//     public int majorityElement(int[] nums) {
     
//     Arrays.sort(nums);

//     int max=Integer.MIN_VALUE;

//     int count=0;
//     int res=0;

//     if(nums.length==1)return nums[0];

//     for(int i=0;i<nums.length-1;i++){
//         if(nums[i]==nums[i+1]){
//             count++;
//             if(count>=max){
//                 max=count;
//                 res=nums[i];
//             }
           
//         }
//          else{
//             count=0;
//         }
        
//     }
//     return res;
//     }
// }


class Solution {
    public int majorityElement(int[] nums) {
    int max=0;

    HashMap<Integer,Integer>hs =new HashMap<>();

    for(int i=0;i<nums.length;i++){
            hs.put(nums[i],hs.getOrDefault(nums[i],0)+1);
            if(hs.get(nums[i])>nums.length/2){
                return nums[i];
            }
    }
        return -1;
    
    }
}

