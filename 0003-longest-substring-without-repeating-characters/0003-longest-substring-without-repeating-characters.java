// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//       int count =0;
//     int max=0;
//       HashSet<Character>hs=new HashSet<>();
//       for(int i=0;i<s.length();i++){
//         if(!hs.contains(s.charAt(i))){
//             count++;
//             hs.add(s.charAt(i));
//         }
//         else{
//             max = Math.max(max, count);
//            hs.clear();
//            count=1;
//            hs.add(s.charAt(i));
//         }
//       }
//          max = Math.max(max, count);
//       return max;
//     }
// }


class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> hs = new HashSet<>();

        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {

            while (hs.contains(s.charAt(right))) {
                hs.remove(s.charAt(left));
                left++;
            }

            hs.add(s.charAt(right));

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}