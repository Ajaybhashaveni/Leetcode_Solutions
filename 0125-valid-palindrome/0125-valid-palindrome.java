class Solution {
    public boolean isPalindrome(String s) {

       String p="";
       int i=0;
       s=s.toLowerCase();
       while(i<s.length()){
           if(Character.isLetterOrDigit(s.charAt(i))){
            p=p+s.charAt(i);
           }
           i++;
       }

       int left=0;
       int right=p.length()-1;

       while(left<right){
        if(p.charAt(left)!=p.charAt(right)){
            return false;
        }
        left++;
        right--;
       }

       return true;
}
}