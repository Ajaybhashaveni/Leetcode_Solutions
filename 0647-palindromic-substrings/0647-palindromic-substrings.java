// class Solution {
//     public int countSubstrings(String s) {
        
//         int count=0;

//         for(int i=0;i<s.length();i++){
//             String sub="";
//             for(int j=i;j<s.length();j++){
//                 sub=sub+s.charAt(j);
//                 if(Palindrome(sub,0,sub.length()-1)){
//                   count++;
//                 }
//             }
//         }
//         return count;

//     }

//     public boolean Palindrome(String sub,int left,int right){
//         while(left<right){
//             if(sub.charAt(left)!=sub.charAt(right)){
//               return false;
//             }
//               left++;
//                 right--;
//         }
//         return true;
//     }

// }


class Solution {
    public int countSubstrings(String s) {

        int count=0;

        for(int i=0;i<s.length();i++){
            count+=expand(s,i,i);
            count+=expand(s,i,i+1);
        }
        return count;

  
    }

    public int expand(String s, int left,int right){
        int count=0;
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            count++;
            left--;
            right++;
        }
     
 return count; 

    }
     

}