// class Solution {
//     public double findMedianSortedArrays(int[] nums1, int[] nums2) {

//         int median=0;
   
//           int len=nums1.length+nums2.length;
//         int arr[]=new int[len];

//         int j=0;
//         int i=0,k=0;
//        while (i < nums1.length && k < nums2.length) {
//             if (nums1[i] < nums2[k]) {
//                 arr[j] = nums1[i];
//                 i++;
//             } else {
//                 arr[j] = nums2[k];
//                 k++;
//             }
//             j++;
//        }
//         while (k < nums2.length) {
//             arr[j] = nums2[k];
//             k++;
//             j++;
//         }
//        if (len % 2 == 0) {
//             return (double) (arr[len / 2] + arr[(len / 2) - 1]) / 2;
//         } else {
//             return (double) arr[len / 2];
//         }
        
//     }
// }


class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0, high = m;

        while (low <= high) {

            int i = (low + high) / 2;
            int j = (m + n + 1) / 2 - i;

            int left1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int right1 = (i == m) ? Integer.MAX_VALUE : nums1[i];

            int left2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int right2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            if (left1 <= right2 && left2 <= right1) {

                if ((m + n) % 2 == 0) {
                    return (Math.max(left1, left2) +
                            (double) Math.min(right1, right2)) / 2;
                } else {
                    return Math.max(left1, left2);
                }

            } else if (left1 > right2) {
                high = i - 1;
            } else {
                low = i + 1;
            }
        }

        return 0.0;
    }
}