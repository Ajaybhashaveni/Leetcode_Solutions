// class Solution {
//     public int[] maxSlidingWindow(int[] nums, int k) {

//         int max=Integer.MIN_VALUE;

//         int res[]=new int[nums.length-k+1];

//         for(int i=0;i<k;i++){
//             max=Math.max(max,nums[i]);
//         }
//         res[0]=max;

//         int index=1;
        
//         int right=k;
//         int left=1;

//         while(right<nums.length){
            
            
//             if(max<=nums[right]){
//                 max=nums[right];
//             }

//             else if(nums[left-1]==max){
//                 max=Integer.MIN_VALUE;
//                 for(int i=left;i<=right;i++){
//                  max=Math.max(max,nums[i]);
//                 }
//             }
//              res[index]=max;
//              index++;
//              right++;
//              left++;
//         }

//         return res;
        
//     }
// }


import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> dq = new ArrayDeque<>();
        int[] res = new int[nums.length - k + 1];

        int index = 0;

        for (int right = 0; right < nums.length; right++) {

            // Remove indices outside the window
            while (!dq.isEmpty() && dq.peekFirst() <= right - k) {
                dq.pollFirst();
            }

            // Remove smaller elements from the back
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[right]) {
                dq.pollLast();
            }

            // Add current index
            dq.offerLast(right);

            // Store maximum when window size reaches k
            if (right >= k - 1) {
                res[index++] = nums[dq.peekFirst()];
            }
        }

        return res;
    }
}