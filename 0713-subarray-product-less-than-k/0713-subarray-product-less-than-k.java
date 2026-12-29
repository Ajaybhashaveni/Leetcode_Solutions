// class Solution {
//     public int numSubarrayProductLessThanK(int[] nums, int k) {
//         int count=0;
//         for(int i=0;i<nums.length;i++){
//             int product=1;
//             for(int j=i;j<nums.length;j++){
//                 product=product*nums[j];
//                 if(product<k){
//                     count++;
//                 }
//                 else{
//                     break;
//                 }
//             }
//         }

//         return count;
//     }
// }







//Optimal solution;

class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
       int count=0;
        if (k <= 1) {
            return 0;
        }
       int left=0;
       int right=0;

      int product=1;
       while(right<nums.length){
           product=product*nums[right];
          
           while(product>=k){
            
            product=product/nums[left];
            left++;
           
           }
           count=count+right-left+1;
           right++;
           
       }
       return count;
    }
}